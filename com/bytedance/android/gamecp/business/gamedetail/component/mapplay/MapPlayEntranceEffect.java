package com.bytedance.android.gamecp.business.gamedetail.component.mapplay;

import X.C0X5B;
import X.C12BW;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19679511sM;
import X.InterfaceC19618211iT;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class MapPlayEntranceEffect extends WidgetEffect implements C12BW {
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
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C19679511sM) {
            String str = ((C19679511sM) action).LIZ;
            if (HostProxy.getHostService().getUserService().isLogin()) {
                HostProxy.getHostService().getHostAction().smartRouterJump(this.e, str);
                return;
            }
            Disposable disposableSubscribe = HostProxy.getHostService().getUserService().user().LIZIZ(this.e, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS164S1100000_39(this, str, 4), 44), new AConsumerS126S0100000_39((Function1) AFLambdaS378S0000000_20.get$arr$(8), 44));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MapPlayEntranceEffect(Context context, Store store) {
        super(store);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(store, "store");
        this.d = new C0X5B();
        this.e = context;
    }
}
