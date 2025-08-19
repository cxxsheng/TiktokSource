package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1486800ogV;
import X.C1646450sq0;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C671060QDt;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopBuffContainerViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowBuffCardData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVIBuffContainerView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopBuffContainerViewState, GiftAction> {
    public C17MI LJIIL;
    public final Lazy LJIILIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41ba;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) value);
        C17MI c17mi = this.LJIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(58);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIBuffContainerView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 148));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        C17MI c17miBD;
        GiftTopBuffContainerViewState state = (GiftTopBuffContainerViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopBuffContainerViewState, ShowBuffCardData> showCard = state.getShowCard();
        Object objLIZ = c21111217ch.LIZJ.LIZ(showCard);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showCard);
            ShowBuffCardData showBuffCardData = (ShowBuffCardData) objLIZ;
            if (C1646450sq0.LJII().LIZJ() && showBuffCardData.getCanShow() && this.LJIIL == null) {
                if (C671060QDt.LIZ().LIZIZ()) {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(this.LJII, Uri.parse(C1646450sq0.LJII().LIZ()), null);
                } else {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, Uri.parse(C1646450sq0.LJII().LIZ()), null);
                }
                this.LJIIL = c17miBD;
                if (c17miBD != null) {
                    Object value = this.LJIILIIL.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    ((ViewGroup) value).addView(c17miBD.Md());
                    C17NE<?> c17neM8 = c17miBD.m8();
                    if (c17neM8 != null) {
                        c17neM8.load(null, showBuffCardData.getParams());
                    }
                }
            }
        }
    }
}
