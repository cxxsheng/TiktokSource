package X;

import Y.ACallableS414S0100000_27;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0j1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269390j1q {
    public static volatile boolean LIZ;

    public static void LIZ(File file) {
        String str;
        C1269180j1V.LIZ = new C439240H4d();
        if (!file.exists()) {
            InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
            if (interfaceC1269410j1s != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Hprof file missing due to: [");
                C1269460j1x.LJII.getClass();
                String absolutePath = file.getAbsolutePath();
                if (((ArrayList) C1269460j1x.LJ).contains(absolutePath)) {
                    str = "Older than all other hprof files";
                } else if (((ArrayList) C1269460j1x.LJFF).contains(absolutePath)) {
                    str = "Hprof directory cleared";
                } else if (((ArrayList) C1269460j1x.LJI).contains(absolutePath)) {
                    str = "Leak manually removed";
                } else {
                    str = "Unknown";
                }
                sb.append(str);
                sb.append("] ");
                sb.append(file);
                interfaceC1269410j1s.d(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        Task.callInBackground(new ACallableS414S0100000_27(file, 38));
    }
}
