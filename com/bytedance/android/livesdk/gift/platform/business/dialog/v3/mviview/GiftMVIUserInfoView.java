package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.C0E5W;
import X.C17MI;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21201417rF;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftUserInfoViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectGiftHonorData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftMVIUserInfoView extends BaseGiftMVIViewChildNode<GiftPanelState, GiftUserInfoViewState, GiftAction> {
    public C17MI LJIIL;
    public final Lazy LJIILIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3c30;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        C21201417rF.LIZ.getClass();
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, ((Boolean) C21201417rF.LJJIIJ.getValue()).booleanValue(), new ALambdaS863S0100000_32(this, 140));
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
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(45);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVIUserInfoView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 5));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) throws JSONException {
        C17NE<?> c17neM8;
        C17NE<?> c17neM82;
        JsonObject jsonObject;
        GiftUserInfoViewState state = (GiftUserInfoViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftUserInfoViewState, PayGrade> payGrade = state.getPayGrade();
        Object objLIZ = c21111217ch.LIZJ.LIZ(payGrade);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(payGrade);
            PayGrade payGrade2 = (PayGrade) objLIZ;
            if (payGrade2.getScore() > 0 && this.LJIIL != null) {
                Pair[] pairArr = new Pair[1];
                JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, payGrade2);
                GsonMap gsonMapLJIIIIZZ = null;
                if ((jsonTree instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree) != null) {
                    gsonMapLJIIIIZZ = UtilsKt.LJIIIIZZ(jsonObject);
                }
                pairArr[0] = TuplesKt.to("payGrade", gsonMapLJIIIIZZ);
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                C17MI c17mi = this.LJIIL;
                if (c17mi != null && (c17neM82 = c17mi.m8()) != null) {
                    c17neM82.sendJsEvent("H5_updateUserHonor", mapMutableMapOf);
                }
            }
        }
        InterfaceC21118517ds<GiftUserInfoViewState, SelectGiftHonorData> giftSelectData = state.getGiftSelectData();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(giftSelectData);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftSelectData);
            SelectGiftHonorData selectGiftHonorData = (SelectGiftHonorData) objLIZ2;
            JSONObject jSONObject = new JSONObject();
            if (selectGiftHonorData.getShowScore() > 0) {
                jSONObject.put("diamond", selectGiftHonorData.getShowScore());
                C17MI c17mi2 = this.LJIIL;
                if (c17mi2 != null && (c17neM8 = c17mi2.m8()) != null) {
                    c17neM8.sendJsEvent("H5_onGiftSelected", jSONObject);
                }
            }
        }
    }
}
