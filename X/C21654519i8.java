package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.AppLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19i8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21654519i8 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static final ConcurrentLinkedQueue<InterfaceC21655319iG> LIZJ = new ConcurrentLinkedQueue<>();

    @JvmStatic
    public static final boolean LIZ(C21654219i5 c21654219i5, int i) {
        boolean z;
        if (!LIZ) {
            return false;
        }
        Iterator<InterfaceC21655319iG> it = LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC21655319iG next = it.next();
            if (next.LIZ(i)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ReporterIntercept:");
                next.description();
                sb.append("cold_start");
                sb.append("/type:");
                sb.append(i);
                C21655719iK.LIZLLL(StringBuilderCache.release(sb));
                return true;
            }
        }
        if (LIZIZ && C446401hj.LIZ.contains(Integer.valueOf(i)) && AppLog.getLogRecoverySwitch() && c21654219i5 != null) {
            C21654319i6 c21654319i6 = c21654219i5.LIZIZ;
            synchronized (c21654319i6) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it2 = ((HashMap) c21654319i6.LIZIZ).keySet().iterator();
                z = true;
                while (it2.hasNext()) {
                    C21654419i7 c21654419i7 = (C21654419i7) ((HashMap) c21654319i6.LIZIZ).get((String) it2.next());
                    if (c21654419i7 != null) {
                        if (jCurrentTimeMillis - c21654419i7.LJ < c21654319i6.LIZ[c21654419i7.LIZ][0]) {
                            if (C21657419ib.LIZ) {
                                if (c21654419i7.LIZJ < c21654319i6.LIZ[c21654419i7.LIZ][2]) {
                                }
                                z = false;
                            } else {
                                if (c21654419i7.LIZIZ < c21654319i6.LIZ[c21654419i7.LIZ][2]) {
                                }
                                z = false;
                            }
                        }
                        z = true;
                        break;
                    }
                }
            }
            if (!z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ReporterIntercept:frequency/type:");
                sb2.append(i);
                C21655719iK.LIZLLL(StringBuilderCache.release(sb2));
                return true;
            }
        }
        return false;
    }
}
