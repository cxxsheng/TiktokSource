package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C0E5W;
import X.C1486800ogV;
import X.C1641610siC;
import X.C1646450sq0;
import X.C1646910sqk;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C2005707me;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21142717hm;
import X.C671060QDt;
import X.InterfaceC1479650oUy;
import X.InterfaceC1486810ogW;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import com.bytedance.android.live.profit.privilege.model.touch.GrowthTouchData$Position;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftLynxGrowthTouchState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SelectGiftHonorData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.updateLynxTopView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftMVILynxGrowthTouchView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftLynxGrowthTouchState, GiftAction> {
    public final DataCenter LJIIL;
    public ViewGroup LJIILIIL;
    public C17MI LJIILJJIL;
    public final CompositeDisposable LJIILL;
    public boolean LJIILLIIL;
    public final C1646910sqk LJIIZILJ;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d3c3b;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.j1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJIILIIL = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() throws JSONException {
        C17NE<?> c17neM8;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", false);
            C17MI c17mi = this.LJIILJJIL;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                c17neM8.sendJsEvent("H5_visibilityChange", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.mvi.top.gif41", "chalyvis1", "org/json/JSONException", ProfileManager.VERSION);
        }
        ViewGroup viewGroup = this.LJIILIIL;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewGroup = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        C17MI c17mi2 = this.LJIILJJIL;
        if (c17mi2 != null) {
            c17mi2.dispose();
        }
        this.LJIILL.clear();
    }

    public final Uri LJIJI() {
        IRoom iRoom;
        String string;
        String idString;
        String anchorId;
        C1641610siC c1641610siC = new C1641610siC(this.LJIIZILJ.LIZIZ());
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        DataCenter dataCenter = this.LJIIL;
        IBaseUserBase iBaseUserBase = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        } else {
            iRoom = null;
        }
        DataCenter dataCenter2 = this.LJIIL;
        if (dataCenter2 != null) {
            iBaseUserBase = (IBaseUserBase) dataCenter2.get("data_user_in_room", (String) null);
        }
        c1641610siCLIZLLL.LIZIZ("position", String.valueOf(GrowthTouchData$Position.PositionGiftPanelTop.getValue()));
        c1641610siCLIZLLL.LIZIZ("freq_duration", String.valueOf(this.LJIIZILJ.LIZ()));
        String str = "";
        if (iRoom == null || (string = Long.valueOf(iRoom.getId()).toString()) == null) {
            string = "";
        }
        c1641610siCLIZLLL.LIZIZ("room_id", string);
        if (iBaseUserBase == null || (idString = iBaseUserBase.getIdString()) == null) {
            idString = "";
        }
        c1641610siCLIZLLL.LIZIZ("user_id", idString);
        if (iRoom != null && (anchorId = iRoom.getAnchorId()) != null) {
            str = anchorId;
        }
        c1641610siCLIZLLL.LIZIZ("anchor_id", str);
        return c1641610siC.LIZJ();
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(73);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof updateLynxTopView) {
            JSONObject jSONObject = new JSONObject();
            C17MI c17mi = this.LJIILJJIL;
            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                c17neM8.sendJsEvent("H5_sendGiftSucceed", jSONObject);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void LJIJJ(Map<String, Object> map) {
        C17MI c17miBD;
        if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin() && this.LJIILJJIL != null) {
            return;
        }
        if (C671060QDt.LIZ().LJIIIZ()) {
            c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).IC0(this.LJII, LJIJI(), null);
        } else {
            c17miBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, LJIJI(), null);
        }
        this.LJIILJJIL = c17miBD;
        if (c17miBD != null) {
            ViewGroup viewGroup = this.LJIILIIL;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                viewGroup = null;
            }
            viewGroup.addView(c17miBD.Md());
            C17NE<?> c17neM8 = c17miBD.m8();
            if (c17neM8 != null) {
                c17neM8.load(null, map);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) throws JSONException {
        JsonObject jsonObject;
        C17NE<?> c17neM8;
        GiftLynxGrowthTouchState state = (GiftLynxGrowthTouchState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftLynxGrowthTouchState, SelectGiftHonorData> giftSelectData = state.getGiftSelectData();
        Object objLIZ = c21111217ch.LIZJ.LIZ(giftSelectData);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftSelectData);
            SelectGiftHonorData selectGiftHonorData = (SelectGiftHonorData) objLIZ;
            JSONObject jSONObject = new JSONObject();
            if (selectGiftHonorData.getShowScore() > 0) {
                jSONObject.put("diamond", selectGiftHonorData.getShowScore());
                C17MI c17mi = this.LJIILJJIL;
                if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                    c17neM8.sendJsEvent("H5_onGiftSelected", jSONObject);
                }
            }
        }
        InterfaceC21118517ds<GiftLynxGrowthTouchState, String> touchPositionsStr = state.getTouchPositionsStr();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(touchPositionsStr);
        GsonMap gsonMapLJIIIIZZ = null;
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(touchPositionsStr);
            String str = (String) objLIZ2;
            if (str.length() > 0) {
                Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("touch_positions_str", str));
                C17MI c17mi2 = this.LJIILJJIL;
                if (c17mi2 == null) {
                    C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, LJIJI(), null);
                    if (c21142717hmBD != null) {
                        this.LJIILJJIL = c21142717hmBD;
                        ViewGroup viewGroup = this.LJIILIIL;
                        if (viewGroup == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rootView");
                            viewGroup = null;
                        }
                        viewGroup.addView((View) c21142717hmBD.b);
                        C17NE<?> c17neM82 = c21142717hmBD.m8();
                        if (c17neM82 != null) {
                            c17neM82.load(null, mapMutableMapOf);
                        }
                    }
                } else {
                    C17NE<?> c17neM83 = c17mi2.m8();
                    if (c17neM83 != null) {
                        c17neM83.updateData(mapMutableMapOf);
                    }
                }
            }
        }
        InterfaceC21118517ds<GiftLynxGrowthTouchState, Map<String, Object>> userHonorMap = state.getUserHonorMap();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(userHonorMap);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(userHonorMap);
            Map map = (Map) objLIZ3;
            if (!map.isEmpty()) {
                C2005707me.LIZ(0L, this.LJIILLIIL, new ALambdaS558S0200000_33(this, (GiftMVILynxGrowthTouchView) map, (Map<String, Object>) 0), 3);
            }
        }
        InterfaceC21118517ds<GiftLynxGrowthTouchState, PayGrade> payGrade = state.getPayGrade();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(payGrade);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(payGrade);
            PayGrade payGrade2 = (PayGrade) objLIZ4;
            if (payGrade2.getScore() > 0 && this.LJIILJJIL != null) {
                Pair[] pairArr = new Pair[1];
                JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, payGrade2);
                if ((jsonTree instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree) != null) {
                    gsonMapLJIIIIZZ = UtilsKt.LJIIIIZZ(jsonObject);
                }
                pairArr[0] = TuplesKt.to("payGrade", gsonMapLJIIIIZZ);
                Map<String, Object> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr);
                C17MI c17mi3 = this.LJIILJJIL;
                if (c17mi3 == null) {
                    LJIJJ(mapMutableMapOf2);
                } else {
                    C17NE<?> c17neM84 = c17mi3.m8();
                    if (c17neM84 != null) {
                        c17neM84.sendJsEvent("H5_updateUserHonor", mapMutableMapOf2);
                    }
                }
            }
        }
        this.LJIILLIIL = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVILynxGrowthTouchView(Context context, ViewGroup containerView, DataCenter dataCenter) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIL = dataCenter;
        this.LJIILL = new CompositeDisposable();
        this.LJIILLIIL = true;
        this.LJIIZILJ = (C1646910sqk) C1646450sq0.LJIL.getValue(null, C1646450sq0.LIZ[21]);
    }
}
