package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopCarouselViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowCarouselData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIOperationCarouselView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopCarouselViewState, GiftAction> {
    public final Lazy LJIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41ba;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Object value = this.LJIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) value);
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(75);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIOperationCarouselView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 8));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        GiftTopCarouselViewState state = (GiftTopCarouselViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopCarouselViewState, ShowCarouselData> showData = state.getShowData();
        if (c21111217ch.LIZJ.LIZ(showData) != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showData);
        }
    }
}
