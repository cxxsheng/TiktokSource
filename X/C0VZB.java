package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0VZB, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZB {
    public final String LIZ;
    public final Set<String> LIZIZ;
    public volatile boolean LIZJ;
    public final Object LIZLLL;
    public boolean LJ;
    public Context LJFF;
    public long LJI;
    public InterfaceC803960VYx LJII;
    public InterfaceC801350VOw LJIIIIZZ;

    public final Set<String> LIZJ() {
        if (!this.LIZJ) {
            synchronized (this.LIZLLL) {
                if (!this.LIZJ) {
                    LIZ();
                }
                this.LIZJ = true;
            }
        }
        return this.LIZIZ;
    }

    public final void LIZLLL() {
        SharedPreferences sharedPreferences;
        if (this.LJFF == null) {
            this.LJFF = TTAccountInit.LIZIZ();
        }
        Context context = this.LJFF;
        if (context != null && (sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "com_ss_android_token_sp_host", 0)) != null) {
            ((CopyOnWriteArraySet) this.LIZIZ).remove(null);
            if (!((CopyOnWriteArraySet) this.LIZIZ).isEmpty()) {
                sharedPreferences.edit().putStringSet("share_cookie_host_list", this.LIZIZ).apply();
            }
        }
    }

    public C0VZB() {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.LIZIZ = copyOnWriteArraySet;
        this.LIZLLL = new Object();
        this.LJ = false;
        this.LJI = 600000L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(TTAccountInit.getConfig().host());
        String strRelease = StringBuilderCache.release(sb);
        this.LIZ = strRelease;
        String strLIZIZ = C440020H7d.LIZIZ(strRelease);
        if (strLIZIZ != null) {
            copyOnWriteArraySet.add(strLIZIZ);
        }
    }

    public final void LIZ() {
        SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        Set<String> stringSet;
        if (this.LJFF == null) {
            this.LJFF = TTAccountInit.LIZIZ();
        }
        Context context = this.LJFF;
        if (context != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "com_ss_android_token_sp_host", 0);
        } else {
            sharedPreferences = null;
        }
        if (sharedPreferences != null && (stringSet = sharedPreferences.getStringSet("share_cookie_host_list", null)) != null) {
            ((CopyOnWriteArraySet) this.LIZIZ).addAll(stringSet);
        }
        if (this.LJFF == null) {
            this.LJFF = TTAccountInit.LIZIZ();
        }
        Context context2 = this.LJFF;
        if (context2 != null && (sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context2, "ss_app_config", 0)) != null) {
            String string = sharedPreferences2.getString("share_cookie_host_list", "");
            HashSet hashSet = new HashSet();
            if (!TextUtils.isEmpty(string)) {
                String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit.length > 0) {
                    for (String strSubstring : strArrSplit) {
                        if (!TextUtils.isEmpty(strSubstring)) {
                            if (strSubstring.length() > 1 && strSubstring.startsWith(".")) {
                                strSubstring = strSubstring.substring(1);
                            }
                            hashSet.add(strSubstring);
                        }
                    }
                }
            }
            ((CopyOnWriteArraySet) this.LIZIZ).addAll(hashSet);
        }
        LIZLLL();
    }

    public final void LIZIZ(Collection<String> collection) {
        if (collection != null && collection.size() > 0) {
            this.LJ = true;
            ((CopyOnWriteArraySet) this.LIZIZ).addAll(collection);
            synchronized (this.LIZLLL) {
                if (this.LIZJ) {
                    LIZLLL();
                }
            }
        }
    }

    public C0VZB(Context context, String str) {
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.LIZIZ = copyOnWriteArraySet;
        this.LIZLLL = new Object();
        this.LJ = false;
        this.LJI = 600000L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        this.LIZ = strRelease;
        String strLIZIZ = C440020H7d.LIZIZ(strRelease);
        if (strLIZIZ != null) {
            copyOnWriteArraySet.add(strLIZIZ);
        }
        this.LJFF = context;
    }
}
