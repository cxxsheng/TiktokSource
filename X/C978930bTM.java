package X;

import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyC2DialogHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.container.impl.components.GrouponTabTradeScopeCheckInfo;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyPageLifecycleType;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.feeddialog.NearbyCommonDialogContainer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978930bTM extends AbstractC981210bX2 implements InterfaceC10854046f, InterfaceC981300bXB {
    public boolean i;
    public boolean j;
    public final TransmitHandler k;
    public final RunnableC978940bTN l;

    @Override // X.InterfaceC981300bXB
    public final boolean Gm() {
        return this.j;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onCreate() {
        this.i = false;
        this.j = false;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void onDestroy() {
        InterfaceC981130bWu interfaceC981130bWuLJ;
        QmiHandler.removeCallbacks2(this.k, this.l);
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null) {
            interfaceC981130bWuLJ.LJ(this);
        }
    }

    @Override // X.InterfaceC981300bXB
    public final void ND0(boolean z) {
        this.j = z;
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZIZ(C981220bX3 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZIZ(params);
        QmiHandler.removeCallbacks2(this.k, this.l);
        NearbyPageLifecycleType nearbyPageLifecycleType = params.LIZ;
        if (nearbyPageLifecycleType == NearbyPageLifecycleType.BOTTOM_TAB || nearbyPageLifecycleType == NearbyPageLifecycleType.TOP_TAB) {
            this.i = false;
            this.j = false;
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC989880bl1
    public final void LJI(View view) {
        InterfaceC981130bWu interfaceC981130bWuLJ;
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
        if (interfaceC981650bXkLIZ != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null) {
            interfaceC981130bWuLJ.LIZJ(this);
        }
    }

    @Override // X.InterfaceC10854046f
    public final void LIZLLL(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getAction() == 0) {
            QmiHandler.removeCallbacks2(this.k, this.l);
            this.i = true;
            this.j = true;
            this.k.postDelayed(this.l, GrouponTabTradeScopeCheckInfo.INSTANCE.get() * 1000);
        }
    }

    @Override // X.AbstractC981210bX2, X.InterfaceC988370bia
    public final void LIZJ(C981220bX3 params) {
        Boolean boolValueOf;
        NearbyC2DialogHelper nearbyC2DialogHelperLJIIIZ;
        NearbyHalfDialogManager nearbyHalfDialogManager;
        Intrinsics.checkNotNullParameter(params, "params");
        super.LIZJ(params);
        NearbyPageLifecycleType nearbyPageLifecycleType = params.LIZ;
        if (nearbyPageLifecycleType != NearbyPageLifecycleType.BOTTOM_TAB && nearbyPageLifecycleType != NearbyPageLifecycleType.TOP_TAB) {
            InterfaceC981650bXk interfaceC981650bXkLIZ = this.a.LIZ();
            Boolean boolValueOf2 = null;
            if (interfaceC981650bXkLIZ != null && (nearbyC2DialogHelperLJIIIZ = interfaceC981650bXkLIZ.LJIIIZ()) != null && (nearbyHalfDialogManager = nearbyC2DialogHelperLJIIIZ.LIZIZ) != null) {
                boolValueOf = Boolean.valueOf(nearbyHalfDialogManager.LJFF());
            } else {
                boolValueOf = null;
            }
            if (!C547560LSt.LIZLLL(boolValueOf, false)) {
                NearbyCommonDialogContainer nearbyCommonDialogContainerLIZIZ = this.a.LIZIZ();
                if (nearbyCommonDialogContainerLIZIZ != null) {
                    boolValueOf2 = Boolean.valueOf(nearbyCommonDialogContainerLIZIZ.isShown());
                }
                if (!C547560LSt.LIZLLL(boolValueOf2, false)) {
                    return;
                }
            }
            this.j = true;
            return;
        }
        this.i = false;
        this.j = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0bTN] */
    public C978930bTM(InterfaceC973680bKt nearbyC2Context, InterfaceC980940bWb pageAbility) {
        super(nearbyC2Context, pageAbility);
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        Intrinsics.checkNotNullParameter(pageAbility, "pageAbility");
        pageAbility.Ok(InterfaceC981300bXB.class, this);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NearbyC2GrouponTabTradeScopeCheckComponent_<init>_handler");
        this.k = transmitHandler;
        this.l = new Runnable() { // from class: X.0bTN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C978930bTM c978930bTM = this.a;
                if (!c978930bTM.i) {
                    return;
                }
                c978930bTM.i = false;
                c978930bTM.j = false;
            }
        };
    }
}
