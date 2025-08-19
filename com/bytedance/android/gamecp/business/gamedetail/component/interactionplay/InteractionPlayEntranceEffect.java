package com.bytedance.android.gamecp.business.gamedetail.component.interactionplay;

import X.C0X5B;
import X.C12BW;
import X.C1484260ocP;
import X.C1759120vlj;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19674411rX;
import X.C19676211rp;
import X.C19676411rr;
import X.InterfaceC19618211iT;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InteractionPlayEntranceEffect extends WidgetEffect implements C12BW {
    public final /* synthetic */ C0X5B d;
    public final Context e;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.d.autoDispose(disposable);
    }

    @Override // com.bytedance.ies.sve_core.WidgetEffect
    public final void LIZJ() {
        this.d.LIZ();
    }

    @Override // X.InterfaceC19675411rh
    public final void LIZ(InterfaceC19618211iT action) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19676411rr) {
            String str = ((C19676411rr) action).LIZ;
            if (HostProxy.getHostService().getUserService().isLogin()) {
                HostProxy.getHostService().getHostAction().smartRouterJump(this.e, str);
                return;
            }
            Disposable disposableSubscribe = HostProxy.getHostService().getUserService().user().LIZIZ(this.e, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(this, str, 1), 41), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(7), 41));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            return;
        }
        if (!(action instanceof C19676211rp)) {
            return;
        }
        try {
            ((Function1) useState(new C19674411rX("interaction_play_entrance_state")).getSecond()).invoke(new C1759120vlj(Boolean.FALSE));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.int85.int86", "rec1act", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive InteractionLayerDismiss ->>> error = ");
        sb.append(thM1869exceptionOrNullimpl);
        C1484260ocP.LIZIZ("InteractionPlayEntranceEffect", StringBuilderCache.release(sb), false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionPlayEntranceEffect(Context context, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = context;
    }
}
