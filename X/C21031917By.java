package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.graphics.RectF;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17By, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031917By implements InterfaceC902090ZKi {
    public final Function0<FrameLayout> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public String LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public RectF LJIIIZ;
    public boolean LJIIJ;
    public Integer LJIIJJI;
    public final CompositeDisposable LJIIL;
    public Function0<Unit> LJIILIIL;
    public final C17DY LJIILJJIL;
    public RevenueDataScope LJIILL;

    public final InterfaceC20896516jA LIZJ() {
        RevenueDataScope revenueDataScope = this.LJIILL;
        if (revenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            return (InterfaceC20896516jA) ScopeManager.LJFF(revenueDataScope, InterfaceC20896516jA.class);
        }
        return null;
    }

    @Override // X.InterfaceC902090ZKi
    public final void detach() {
        this.LJIIL.clear();
        this.LJIILIIL = null;
        FrameLayout frameLayoutInvoke = this.LIZ.invoke();
        if (frameLayoutInvoke != null) {
            MultiFeedUtils.LIZIZ(frameLayoutInvoke);
        }
    }

    @Override // X.InterfaceC902090ZKi
    public final void LJJIII(LivePlayScope livePlayScope) {
        RevenueDataScope revenueDataScopeD4;
        if (livePlayScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1650830sx4 interfaceC1650830sx4 = (InterfaceC1650830sx4) ScopeManager.LJFF(livePlayScope, InterfaceC1650830sx4.class);
            if (interfaceC1650830sx4 != null && (revenueDataScopeD4 = interfaceC1650830sx4.d4()) != null) {
                this.LJIILL = revenueDataScopeD4;
            }
        }
    }

    public C21031917By(Function0 playerViewProducer) {
        Intrinsics.checkNotNullParameter(playerViewProducer, "playerViewProducer");
        this.LIZ = playerViewProducer;
        C21000716zy c21000716zy = C21000716zy.LIZ;
        this.LIZIZ = c21000716zy.LJIIIZ();
        this.LIZJ = c21000716zy.LJIIIIZZ();
        this.LJFF = "";
        this.LJI = "";
        this.LJIIL = new CompositeDisposable();
        this.LJIILJJIL = new C17DY();
    }

    @Override // X.InterfaceC902090ZKi
    public final void LIZ(Function0<Unit> checkOrientationFunc) {
        Observable observableLIZ;
        Disposable disposableSubscribe;
        Observable observableLIZ2;
        Disposable disposableSubscribe2;
        Observable observableLIZ3;
        Disposable disposableSubscribe3;
        Intrinsics.checkNotNullParameter(checkOrientationFunc, "checkOrientationFunc");
        this.LJIILIIL = checkOrientationFunc;
        InterfaceC20896516jA interfaceC20896516jALIZJ = LIZJ();
        if (interfaceC20896516jALIZJ != null) {
            NextLiveData<C17C9> nextLiveDataSQ = interfaceC20896516jALIZJ.sQ();
            if (nextLiveDataSQ != null && (observableLIZ3 = C1614380s0H.LIZ(nextLiveDataSQ)) != null && (disposableSubscribe3 = observableLIZ3.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 134), 302))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.LJIIL);
            }
            NextLiveData<C21031817Bx> nextLiveDataEh1 = interfaceC20896516jALIZJ.eh1();
            if (nextLiveDataEh1 != null && (observableLIZ2 = C1614380s0H.LIZ(nextLiveDataEh1)) != null && (disposableSubscribe2 = observableLIZ2.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 135), 303))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe2, this.LJIIL);
            }
            NextLiveData<C21031117Bq> nextLiveDataYe0 = interfaceC20896516jALIZJ.Ye0();
            if (nextLiveDataYe0 != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataYe0)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 136), 304))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJIIL);
            }
        }
        LIZIZ("init");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21031917By.LIZIZ(java.lang.String):void");
    }
}
