package X;

import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.jsbridge.LynxModule;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0pkI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527590pkI implements InterfaceC1527610pkK, Disposable {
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

    @Override // X.InterfaceC1527610pkK
    public final List<InterfaceC1527650pkO> LLJJIII() {
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", "======createOrGetLynxModule=========", null, null);
        List<InterfaceC1527470pk6> listLLJJIII = this.b.LLJJIII();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLJJIII, 10));
        for (final InterfaceC1527470pk6 interfaceC1527470pk6 : listLLJJIII) {
            arrayList.add(new InterfaceC1527650pkO(interfaceC1527470pk6) { // from class: X.0pk9
                public final String LIZ;
                public final Class<? extends LynxModule> LIZIZ;
                public final Object LIZJ;

                @Override // X.InterfaceC1527650pkO
                public final Class<? extends LynxModule> LIZ() {
                    return this.LIZIZ;
                }

                @Override // X.InterfaceC1527650pkO
                public final String getName() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC1527650pkO
                public final Object getParams() {
                    return this.LIZJ;
                }

                {
                    this.LIZ = interfaceC1527470pk6.getName();
                    this.LIZIZ = interfaceC1527470pk6.LIZ();
                    this.LIZJ = interfaceC1527470pk6.getParams();
                }
            });
        }
        return arrayList;
    }

    public C1527590pkI(InterfaceC1527620pkL interfaceC1527620pkL) {
        this.b = interfaceC1527620pkL;
        this.a = interfaceC1527620pkL;
    }

    @Override // X.InterfaceC1527610pkK
    public final void or(AnnieXLynxView annieXLynxView) {
        Object objCreateFailure;
        HybridLogger.INSTANCE.getClass();
        HybridLogger.LIZIZ("AnnieXLatchService", "======attachToHybridComponent=========", null, null);
        try {
            this.b.VC0(annieXLynxView);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.livehybrid.mid9.lit.im.abi.lat.AnnieXLatchServiceImpl$wrap$2", "attachToLynxView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachToHybridComponent exception: ");
            sb.append(thM1869exceptionOrNullimpl);
            hybridLogger.e("AnnieXLatchService", StringBuilderCache.release(sb), null, null);
        }
    }
}
