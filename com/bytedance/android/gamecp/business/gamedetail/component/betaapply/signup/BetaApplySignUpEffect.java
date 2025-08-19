package com.bytedance.android.gamecp.business.gamedetail.component.betaapply.signup;

import X.C0X5B;
import X.C12BW;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19621911j4;
import X.C826900WPd;
import X.InterfaceC19618211iT;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BetaApplySignUpEffect extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;
    public final CompositeDisposable e;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        if (!this.e.isDisposed()) {
            this.e.dispose();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetaApplySignUpEffect(Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = new CompositeDisposable();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19621911j4) {
            if (!((C19621911j4) action).LIZJ) {
                ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f113561), 0);
                return;
            }
            try {
                LJ(((C19621911j4) action).LIZ, new ALambdaS564S0200000_39(action, this, 16));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.bet.sig2.bet3", "rec1act", "java/lang/Exception", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("BetaApplySignUpEffect", e.toString());
            }
        }
    }

    public final void LJ(Context context, Function0<Unit> function0) {
        if (!HostProxy.getHostService().getUserService().isLogin()) {
            this.e.add(HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(function0, (Function0<Unit>) 96), 30), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(103), 30)));
        } else {
            function0.invoke();
        }
    }
}
