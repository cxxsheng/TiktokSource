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
import X.InterfaceC1479650oUy;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopMarketingViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SendGiftSuccess;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftMVIMarketingTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopMarketingViewState, GiftAction> {
    public ViewGroup LJIIL;
    public C17MI LJIILIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41c2;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.j1f);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        C17MI c17mi = this.LJIILIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
        ViewGroup viewGroup = this.LJIIL;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.LJIILIIL = null;
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(74);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) throws JSONException {
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof SendGiftSuccess) {
            JSONObject jSONObject = new JSONObject();
            SendGiftSuccess sendGiftSuccess = (SendGiftSuccess) e;
            jSONObject.put("gift_id", sendGiftSuccess.getGiftId());
            jSONObject.put("send_count", sendGiftSuccess.getSendCount());
            C17MI c17mi = this.LJIILIIL;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                c17neM8.sendJsEvent("H5_sendGiftSucceed", jSONObject);
                return false;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIMarketingTopView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        C17MI c17miBD;
        C17NE<?> c17neM8;
        GiftTopMarketingViewState state = (GiftTopMarketingViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopMarketingViewState, Pair<Map<String, Object>, Boolean>> giftMarketingInfo = state.getGiftMarketingInfo();
        Object objLIZ = c21111217ch.LIZJ.LIZ(giftMarketingInfo);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftMarketingInfo);
            Pair pair = (Pair) objLIZ;
            Map<String, ? extends Object> map = (Map) pair.getFirst();
            boolean zBooleanValue = ((Boolean) pair.getSecond()).booleanValue();
            if (map.isEmpty()) {
                if (!zBooleanValue) {
                    C17MI c17mi = this.LJIILIIL;
                    if (c17mi != null) {
                        c17mi.dispose();
                    }
                    ViewGroup viewGroup = this.LJIIL;
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                    }
                    this.LJIILIIL = null;
                    return;
                }
                return;
            }
            if (this.LJIILIIL != null) {
                HashMap map2 = new HashMap();
                map2.put("eventName", "gift_marketing_data_update");
                map2.put("eventParams", map);
                C17MI c17mi2 = this.LJIILIIL;
                if (c17mi2 == null || (c17neM8 = c17mi2.m8()) == null) {
                    return;
                }
                c17neM8.sendJsEvent("H5_webcastNotification", map2);
                return;
            }
            if (C671060QDt.LIZ().LJII()) {
                c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(this.LJII, Uri.parse(C1646450sq0.LJIIJJI().LIZJ()), null);
            } else {
                c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, Uri.parse(C1646450sq0.LJIIJJI().LIZJ()), null);
            }
            this.LJIILIIL = c17miBD;
            if (c17miBD == null) {
                return;
            }
            ViewGroup viewGroup2 = this.LJIIL;
            if (viewGroup2 != null) {
                viewGroup2.addView(c17miBD.Md());
            }
            C17NE<?> c17neM82 = c17miBD.m8();
            if (c17neM82 == null) {
                return;
            }
            c17neM82.load(null, map);
        }
    }
}
