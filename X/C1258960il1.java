package X;

import android.app.Application;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.CrashType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0il1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258960il1 implements InterfaceC1266760ixb, InterfaceC1258970il2 {
    public static volatile boolean LIZIZ;
    public static Application LIZLLL;
    public static C0HQ3 LJ;
    public static final C1258960il1 LIZ = new C1258960il1();
    public static final List<InterfaceC1243380iLt> LIZJ = new ArrayList();
    public static final ExecutorService LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);

    @Override // X.InterfaceC1266760ixb
    public final void LIZ(long j, CrashType crashType) {
        if (j == 0) {
            System.currentTimeMillis();
        }
        if (LIZLLL == null) {
            return;
        }
        try {
            Application application = LIZLLL;
            Intrinsics.checkNotNull(application);
            File fileLIZ = C689302fo.LIZ(j, application);
            if (fileLIZ == null) {
                return;
            }
            Iterator it = ((ArrayList) LIZJ).iterator();
            while (it.hasNext()) {
                ((InterfaceC1243380iLt) it.next()).LIZ(CrashType.ANR, fileLIZ);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.anr1.swe", "ocra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
