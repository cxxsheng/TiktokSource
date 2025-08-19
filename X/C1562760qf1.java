package X;

import android.net.Uri;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.resource.loader.CDNLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562760qf1 implements InterfaceC1562120qdz {
    public final /* synthetic */ CDNLoader LIZ;
    public final /* synthetic */ Function1 LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ Function1 LIZLLL;

    @Override // X.InterfaceC1562120qdz
    public final void LIZ(final C1562240qeB c1562240qeB) {
        Task.call(new Callable<Unit>() { // from class: X.0qef
            @Override // java.util.concurrent.Callable
            public final Unit call() throws Throwable {
                try {
                    C1562760qf1 c1562760qf1 = this.a;
                    Function1 function1 = c1562760qf1.LIZIZ;
                    Intrinsics.checkExpressionValueIsNotNull(Uri.parse(c1562760qf1.LIZJ), "Uri.parse(sourceUrl)");
                    C1563220qfl c1563220qfl = new C1563220qfl();
                    C1563250qfo c1563250qfo = new C1563250qfo(new File(c1562240qeB.LIZ));
                    c1563250qfo.LIZIZ = 0L;
                    c1563250qfo.LIZ = c1562240qeB.LIZIZ;
                    c1563220qfl.LIZ = c1563250qfo;
                    function1.invoke(c1563220qfl);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.loa.CDNLoader$downloadResourceFile$1$onSuccess$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    HybridEnvironment.LJI.getClass();
                    if (!C1562830qf8.LIZ().LIZ) {
                        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a.LIZ.LIZ);
                        sb.append(":resolve error ");
                        sb.append(th.getMessage());
                        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    } else {
                        throw new Throwable(th);
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC1562120qdz
    public final void onFailed(final String str) {
        Task.call(new Callable<Unit>() { // from class: X.0qeu
            @Override // java.util.concurrent.Callable
            public final Unit call() throws Throwable {
                try {
                    this.a.LIZLLL.invoke(new Throwable(str));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ly.hy.res2.loa.CDNLoader$downloadResourceFile$1$onFailed$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    HybridEnvironment.LJI.getClass();
                    if (!C1562830qf8.LIZ().LIZ) {
                        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.a.LIZ.LIZ);
                        sb.append(":reject error ");
                        sb.append(th.getMessage());
                        C595820NIj.LIZIZ(StringBuilderCache.release(sb), null, null, 6);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    } else {
                        throw new Throwable(th);
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public C1562760qf1(CDNLoader cDNLoader, Function1 function1, String str, Function1 function12) {
        this.LIZ = cDNLoader;
        this.LIZIZ = function1;
        this.LIZJ = str;
        this.LIZLLL = function12;
    }
}
