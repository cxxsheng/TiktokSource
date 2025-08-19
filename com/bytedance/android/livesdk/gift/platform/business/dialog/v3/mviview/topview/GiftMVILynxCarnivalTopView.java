package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1486800ogV;
import X.C1646450sq0;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21142717hm;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftMVICarnivalViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVILynxCarnivalTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftMVICarnivalViewState, GiftAction> {
    public ViewGroup LJIIL;
    public C17MI LJIILIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41bc;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.j09);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIIL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        ViewGroup viewGroup = this.LJIIL;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        C17MI c17mi = this.LJIILIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(72);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVILynxCarnivalTopView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        GiftMVICarnivalViewState state = (GiftMVICarnivalViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftMVICarnivalViewState, Map<String, Object>> lynxParams = state.getLynxParams();
        Object objLIZ = c21111217ch.LIZJ.LIZ(lynxParams);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(lynxParams);
            Map<String, ? extends Object> map = (Map) objLIZ;
            if (!map.isEmpty() && C1646450sq0.LIZIZ().LIZ()) {
                C17MI c17mi = this.LJIILIIL;
                if (c17mi != null) {
                    C17NE<?> c17neM8 = c17mi.m8();
                    if (c17neM8 != null) {
                        c17neM8.sendJsEvent("event_gift_progress_update", map);
                        return;
                    }
                    return;
                }
                if (map.get("progress_data") == null) {
                    return;
                }
                C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, Uri.parse(C1646450sq0.LIZIZ().LIZIZ()), null);
                this.LJIILIIL = c21142717hmBD;
                if (c21142717hmBD == null) {
                    return;
                }
                ViewGroup viewGroup = this.LJIIL;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    viewGroup = null;
                }
                viewGroup.addView((View) c21142717hmBD.b);
                C17NE<?> c17neM82 = c21142717hmBD.m8();
                if (c17neM82 == null) {
                    return;
                }
                c17neM82.load(null, map);
            }
        }
    }
}
