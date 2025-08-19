package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiBehaviorStateHandlerImpl;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383720EuN extends KiwiFruitViewModel {
    public final ArrayList<AbstractC383730EuO> u;
    public final KiwiBehaviorStateHandlerImpl v;
    public final C1184140goL w;

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel
    public final int getCurrentBehaviorStatus() {
        return this.v.LIZJ.getValue().intValue();
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel
    public final int getKiwiModeRangeHeight() {
        return this.v.LIZLLL.getValue().intValue();
    }

    public C383720EuN() {
        ArrayList<AbstractC383730EuO> arrayList = new ArrayList<>();
        this.u = arrayList;
        KiwiBehaviorStateHandlerImpl kiwiBehaviorStateHandlerImpl = new KiwiBehaviorStateHandlerImpl();
        kiwiBehaviorStateHandlerImpl.LIZ = new C383740EuP(this);
        arrayList.add(kiwiBehaviorStateHandlerImpl);
        this.v = kiwiBehaviorStateHandlerImpl;
        C1184140goL c1184140goL = new C1184140goL();
        c1184140goL.LIZ = new C383740EuP(this);
        arrayList.add(c1184140goL);
        this.w = c1184140goL;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Iterator<AbstractC383730EuO> it = this.u.iterator();
        while (it.hasNext()) {
            try {
                it.next().getClass();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.kiw1.vie1.kiw3", "ocle2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel
    public final void closeKiwiMode(boolean z) {
        super.closeKiwiMode(z);
        Iterator<AbstractC383730EuO> it = this.u.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.kiw1.vie1.kiw3", "clokiwmod1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel
    public final void Zk1(C1212270hXi data, boolean z, InterfaceC1184130goK interfaceC1184130goK, C881690Ybc c881690Ybc) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.Zk1(data, z, interfaceC1184130goK, c881690Ybc);
        Iterator<AbstractC383730EuO> it = this.u.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZLLL(data, interfaceC1184130goK, c881690Ybc);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.kiw1.vie1.kiw3", "stkiwmod1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
