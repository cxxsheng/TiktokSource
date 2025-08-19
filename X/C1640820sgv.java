package X;

import Y.AObjectS151S0100000_13;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sgv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640820sgv implements C07VH {
    public final GiftScope a;
    public final InterfaceC1642330sjM b;
    public final CompositeDisposable c;
    public final MutableLiveData<Boolean> d;
    public final AObjectS151S0100000_13 e;

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
        if (C1640800sgt.LJII().LIZ()) {
            if (C1645680sol.LIZ()) {
                LiveData liveDataOi = ((InterfaceC1640850sgy) C658270Pl8.LIZ(InterfaceC1640850sgy.class)).oi(-1, "degrade_level");
                if (liveDataOi != null) {
                    liveDataOi.removeObserver(this.e);
                    return;
                }
                return;
            }
            ((InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class)).unregisterPerformanceStrategyTask(530);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new C1645520soV(this.a, this.b.getDataCenter())), this.c);
        if (C1640800sgt.LJII().LIZ()) {
            if (C1645680sol.LIZ()) {
                LiveData liveDataOi = ((InterfaceC1640850sgy) C658270Pl8.LIZ(InterfaceC1640850sgy.class)).oi(-1, "degrade_level");
                if (liveDataOi != null) {
                    liveDataOi.observeForever(this.e);
                    return;
                }
                return;
            }
            ((InterfaceC1640830sgw) C658270Pl8.LIZ(InterfaceC1640830sgw.class)).pS0(530, new AbstractC1616020s2v() { // from class: X.0s2y
                @Override // X.AbstractC1616020s2v
                public final void LIZIZ(Map basePerformanceInfo, C1616030s2w monitor) {
                    Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                    Intrinsics.checkNotNullParameter(monitor, "monitor");
                    this.LIZ.d.setValue(Boolean.FALSE);
                }

                @Override // X.AbstractC1616020s2v
                public final boolean LIZ(int i, Map basePerformanceInfo, C1616030s2w monitor) {
                    Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                    Intrinsics.checkNotNullParameter(monitor, "monitor");
                    this.LIZ.d.setValue(Boolean.TRUE);
                    return false;
                }
            });
        }
    }

    public C1640820sgv(InterfaceC1642330sjM roomDataService, GiftScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = scope;
        this.b = roomDataService;
        this.c = new CompositeDisposable();
        this.d = new MutableLiveData<>();
        this.e = new AObjectS151S0100000_13(this, 5);
    }
}
