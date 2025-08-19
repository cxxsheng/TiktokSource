package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C1486800ogV;
import X.C1646420spx;
import X.C1646750sqU;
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
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopicState;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVITopicView extends BaseGiftMVIViewChildNode<GiftPanelState, GiftTopicState, GiftAction> {
    public final ViewGroup LJIIL;
    public C17MI LJIILIIL;

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
    }

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3827;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        C17MI c17mi = this.LJIILIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIIIZZ);
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(44);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVITopicView(Context currentContext, ViewGroup parentView) {
        super(currentContext, parentView);
        Intrinsics.checkNotNullParameter(currentContext, "currentContext");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LJIIL = parentView;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        C17MI c17miBD;
        GiftTopicState state = (GiftTopicState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopicState, Map<String, Object>> topicListInfo = state.getTopicListInfo();
        Object objLIZ = c21111217ch.LIZJ.LIZ(topicListInfo);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(topicListInfo);
            Map<String, ? extends Object> map = (Map) objLIZ;
            if ((!map.isEmpty()) && this.LJIILIIL == null) {
                String strLIZIZ = ((C1646750sqU) C1646420spx.LJJIZ.getValue(null, C1646420spx.LIZ[38])).LIZIZ();
                if (C671060QDt.LIZ().LJIIJ()) {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(this.LJII, Uri.parse(strLIZIZ), null);
                } else {
                    c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, Uri.parse(strLIZIZ), null);
                }
                this.LJIILIIL = c17miBD;
                if (c17miBD != null) {
                    this.LJIIIIZZ.addView(c17miBD.Md());
                    C17NE<?> c17neM8 = c17miBD.m8();
                    if (c17neM8 != null) {
                        c17neM8.load(null, map);
                    }
                }
            }
        }
    }
}
