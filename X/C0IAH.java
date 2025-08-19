package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.utility.Logger;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* renamed from: X.0IAH, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IAH {
    public volatile boolean LIZ;
    public final ReentrantReadWriteLock LIZIZ;
    public final Condition LIZJ;
    public final Map<String, String> LIZLLL;
    public final SharedPreferences LJ;
    public final SharedPreferences.Editor LJFF;

    public final String LIZIZ(String str) {
        return this.LJ.getString(str, "");
    }

    public C0IAH(Context context) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.LIZIZ = reentrantReadWriteLock;
        this.LIZJ = reentrantReadWriteLock.writeLock().newCondition();
        this.LIZLLL = new HashMap();
        SharedPreferences sharedPreferencesLIZ = C0I8S.LIZ(context);
        this.LJ = sharedPreferencesLIZ;
        this.LJFF = sharedPreferencesLIZ.edit();
    }

    public final String LIZ(String str) {
        String str2 = (String) ((HashMap) this.LIZLLL).get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        this.LIZIZ.readLock().lock();
        try {
            String string = (String) ((HashMap) this.LIZLLL).get(str);
            String str3 = "";
            if (TextUtils.isEmpty(string)) {
                string = this.LJ.getString(str, "");
                if (!TextUtils.isEmpty(string)) {
                    ((HashMap) this.LIZLLL).put(str, string);
                    Logger.debug();
                }
            }
            if (string != null) {
                str3 = string;
            }
            return str3;
        } finally {
            this.LIZIZ.readLock().unlock();
        }
    }
}
