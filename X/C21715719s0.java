package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.regex.PatternSyntaxException;
import org.json.JSONArray;

/* renamed from: X.19s0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21715719s0 {
    public static volatile boolean LIZ;
    public static List<C21715819s1> LIZIZ = new ArrayList();
    public static final Lock LIZJ;
    public static final Lock LIZLLL;

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        LIZJ = reentrantReadWriteLock.readLock();
        LIZLLL = reentrantReadWriteLock.writeLock();
    }

    public static String LIZ(URI uri) {
        boolean z;
        try {
            LIZJ.lock();
            Iterator<C21715819s1> it = LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ttn.ut.CdnCacheVerifyUtils", "filterRule", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    }
                    if (it.next().LIZ(uri)) {
                        LIZJ.unlock();
                        z = true;
                        break;
                    }
                } else {
                    LIZJ.unlock();
                    z = false;
                    break;
                }
            }
            if (z) {
                return UUID.randomUUID().toString();
            }
            return null;
        } catch (Throwable th) {
            LIZJ.unlock();
            throw th;
        }
    }

    public static void LIZIZ(JSONArray jSONArray, int i) {
        if (i > 0) {
            ArrayList arrayList = new ArrayList();
            if (jSONArray != null) {
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    String strOptString = jSONArray.optString(i2);
                    if (!TextUtils.isEmpty(strOptString)) {
                        C21715819s1 c21715819s1 = new C21715819s1();
                        try {
                            c21715819s1.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strOptString);
                            arrayList.add(c21715819s1);
                        } catch (PatternSyntaxException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ttn.ut.CdnCacheVerifyUtils$Regex", "setPattern", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                try {
                    Lock lock = LIZLLL;
                    lock.lock();
                    LIZIZ = arrayList;
                    lock.unlock();
                } catch (Throwable th) {
                    LIZLLL.unlock();
                    throw th;
                }
            }
            LIZ = true;
            return;
        }
        LIZ = false;
    }
}
