package X;

import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0iTK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247990iTK {
    public static final C1247990iTK LIZJ = new C1247990iTK();
    public static final AtomicInteger LIZ = new AtomicInteger(-1);
    public static boolean LIZIZ = true;

    public static void LIZ() {
        int iMyPid = Process.myPid();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("savePid: ");
        sb.append(iMyPid);
        C1247770iSy.LIZIZ("AutoStartDetector", StringBuilderCache.release(sb));
        LIZ.set(iMyPid);
        InterfaceC1247890iTA interfaceC1247890iTA = C1248000iTL.LIZ;
        if (interfaceC1247890iTA != null) {
            interfaceC1247890iTA.LIZIZ(iMyPid);
        }
    }
}
