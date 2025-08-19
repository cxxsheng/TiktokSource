package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.cloudgameplaybutton;

import X.C19626811jr;
import X.C19629711kK;
import X.C19630711kU;
import X.C19630911kW;
import X.C19631311ka;
import X.C19643411mX;
import X.C19664911q0;
import X.C637502Ty;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NewCloudPlayComponent extends GameDetailComponent<C19631311ka> {
    public NewCloudPlayComponent() {
        super("cloud_launch_button_v4");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        JSONObject jSONObjectOptJSONObject8;
        JSONObject jSONObjectOptJSONObject9;
        JSONObject jSONObjectOptJSONObject10;
        C19630711kU c19630711kU;
        C19630911kW c19630911kW;
        C19626811jr c19626811jr;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        JSONObject jSONObjectOptJSONObject11;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObject != null && (jSONObjectOptJSONObject11 = jSONObject.optJSONObject("data")) != null) {
            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject11.optJSONObject("button_configs");
        } else {
            jSONObjectOptJSONObject2 = null;
        }
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("now_play");
        } else {
            jSONObjectOptJSONObject3 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("now_play");
        } else {
            jSONObjectOptJSONObject4 = null;
        }
        UniversalBtnConfig universalBtnConfig = new UniversalBtnConfig(jSONObjectOptJSONObject3, jSONObjectOptJSONObject4);
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("same_play");
        } else {
            jSONObjectOptJSONObject5 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject.optJSONObject("same_play");
        } else {
            jSONObjectOptJSONObject6 = null;
        }
        UniversalBtnConfig universalBtnConfig2 = new UniversalBtnConfig(jSONObjectOptJSONObject5, jSONObjectOptJSONObject6);
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject2.optJSONObject("team_play");
        } else {
            jSONObjectOptJSONObject7 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject.optJSONObject("team_play");
        } else {
            jSONObjectOptJSONObject8 = null;
        }
        UniversalBtnConfig universalBtnConfig3 = new UniversalBtnConfig(jSONObjectOptJSONObject7, jSONObjectOptJSONObject8);
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject9 = jSONObjectOptJSONObject2.optJSONObject("interaction_play");
        } else {
            jSONObjectOptJSONObject9 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            jSONObjectOptJSONObject10 = jSONObjectOptJSONObject.optJSONObject("interaction_play");
        } else {
            jSONObjectOptJSONObject10 = null;
        }
        UniversalBtnConfig universalBtnConfig4 = new UniversalBtnConfig(jSONObjectOptJSONObject9, jSONObjectOptJSONObject10);
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject12 = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject12 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject12);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            c19630711kU = (C19630711kU) C637502Ty.LJII(C19630711kU.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObjectOptJSONObject13 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject13 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject13);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
            }
            c19630911kW = (C19630911kW) C637502Ty.LJII(C19630911kW.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        } else {
            c19630711kU = null;
            c19630911kW = null;
        }
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        return new C19631311ka(strLIZIZ, c19630911kW, c19630711kU, c19626811jr, universalBtnConfig, universalBtnConfig2, universalBtnConfig3, universalBtnConfig4);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19631311ka> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19631311ka>, Unit> function1) {
        C19629711kK c19629711kK;
        boolean z = this.LJII instanceof C19626811jr;
        if (c19664911q0 == null || (c19629711kK = c19664911q0.LJIIIZ) == null) {
            c19629711kK = new C19629711kK(0);
        }
        return new NewCloudPlayWidget(c19629711kK, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 118));
    }
}
