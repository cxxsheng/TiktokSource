package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiBehaviorStateHandlerImpl;
import com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EuR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383760EuR extends KiwiFruitViewModel {
    public final ArrayList<AbstractC383770EuS> a;
    public final KiwiBehaviorStateHandlerImpl b;
    public final C1217020hfN c;

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel
    public final C0ZJF getKiwiAutoPlayHandler() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel
    public final InterfaceC383790EuU getKiwiBehaviorStateHandler() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel
    public final int getCurrentBehaviorStatus() {
        return this.b.LIZJ.getValue().intValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel
    public final int getKiwiModeRangeHeight() {
        return this.b.LIZLLL.getValue().intValue();
    }

    public C383760EuR() {
        ArrayList<AbstractC383770EuS> arrayList = new ArrayList<>();
        this.a = arrayList;
        KiwiBehaviorStateHandlerImpl kiwiBehaviorStateHandlerImpl = new KiwiBehaviorStateHandlerImpl();
        kiwiBehaviorStateHandlerImpl.LIZ = new C383780EuT(this);
        arrayList.add(kiwiBehaviorStateHandlerImpl);
        this.b = kiwiBehaviorStateHandlerImpl;
        C1217020hfN c1217020hfN = new C1217020hfN();
        c1217020hfN.LIZ = new C383780EuT(this);
        arrayList.add(c1217020hfN);
        this.c = c1217020hfN;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator<AbstractC383770EuS> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                it.next().getClass();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.vie1.kiw3", "ocle2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel
    public final void closeKiwiMode(boolean z) {
        super.closeKiwiMode(z);
        Iterator<AbstractC383770EuS> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIIIIZZ();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.vie1.kiw3", "clokiwmod1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel.KiwiFruitViewModel
    public final void startKiwiMode(C1212290hXk data, boolean z, InterfaceC1217010hfM interfaceC1217010hfM) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.startKiwiMode(data, z, interfaceC1217010hfM);
        Iterator<AbstractC383770EuS> it = this.a.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIIJ(data, interfaceC1217010hfM);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.kiw1.vie1.kiw3", "stkiwmod1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
