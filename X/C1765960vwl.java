package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TENativeLibsLoader;
import com.ss.android.vesdk.runtime.VESafelyLibsLoader;
import java.util.List;

/* renamed from: X.0vwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1765960vwl implements InterfaceC1765970vwm {
    @Override // X.InterfaceC1765970vwm
    public final boolean LIZ(List<String> list) {
        C1765550vw6.LIZ(4, "Load library start...");
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (String str : list) {
            System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Start loadLibrary ");
            sb.append(str);
            C1765550vw6.LIZ(3, StringBuilderCache.release(sb));
            if (!VESafelyLibsLoader.loadLibrary(str, TENativeLibsLoader.sContext)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadLibrary ");
                sb2.append(str);
                sb2.append(" failed");
                C1765550vw6.LIZ(4, StringBuilderCache.release(sb2));
                return false;
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Load ");
            sb3.append(str);
            sb3.append(" cost ");
            sb3.append(jCurrentTimeMillis2 - jCurrentTimeMillis);
            sb3.append("ms");
            C1765550vw6.LIZ(4, StringBuilderCache.release(sb3));
            jCurrentTimeMillis = jCurrentTimeMillis2;
        }
        return true;
    }
}
