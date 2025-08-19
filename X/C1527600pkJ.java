package X;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527600pkJ implements InterfaceC1527550pkE, Disposable {
    public final /* synthetic */ InterfaceC1527620pkL a;
    public final /* synthetic */ InterfaceC1527620pkL b;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    @Override // X.InterfaceC1527550pkE
    public final List<InterfaceC1527470pk6> LLJJIII() {
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("AnnieBusinessLatchService", "======createOrGetLynxModule=========", null, null);
        return this.b.LLJJIII();
    }

    public C1527600pkJ(InterfaceC1527620pkL interfaceC1527620pkL) {
        this.b = interfaceC1527620pkL;
        this.a = interfaceC1527620pkL;
    }

    @Override // X.InterfaceC1483710obW
    public final void iV(IHybridComponent iHybridComponent) {
        Object objCreateFailure;
        View hybridView = null;
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("AnnieBusinessLatchService", "======attachToHybridComponent=========", null, null);
        InterfaceC1527620pkL interfaceC1527620pkL = this.b;
        if (iHybridComponent != null) {
            try {
                hybridView = iHybridComponent.getHybridView();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.lat.AnnieBusinessLatchServiceImpl$wrap$2", "attachToHybridComponent", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Intrinsics.checkNotNull(hybridView, "null cannot be cast to non-null type com.lynx.tasm.LynxView");
        interfaceC1527620pkL.VC0((LynxView) hybridView);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachToHybridComponent exception: ");
            sb.append(thM1869exceptionOrNullimpl);
            hybridLogger.e("AnnieBusinessLatchService", StringBuilderCache.release(sb), null, null);
        }
    }
}
