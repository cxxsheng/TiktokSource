package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.minigameplaybutton;

import X.C19626811jr;
import X.C19643411mX;
import X.C19664911q0;
import X.C637502Ty;
import X.C968390bCM;
import X.C969630bEM;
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
public final class NewMiniGameComponent extends GameDetailComponent<C969630bEM> {
    public NewMiniGameComponent() {
        super("launch_button_v4");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        JSONObject jSONObjectOptJSONObject6 = null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject7 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject7 != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject7);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        C968390bCM c968390bCM = (C968390bCM) C637502Ty.LJII(C968390bCM.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (c968390bCM == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject8 = jSONObject.optJSONObject("style");
        if (jSONObjectOptJSONObject8 != null) {
            jSONObjectOptJSONObject = jSONObjectOptJSONObject8.optJSONObject("support");
        } else {
            jSONObjectOptJSONObject = null;
        }
        JSONObject jSONObjectOptJSONObject9 = jSONObject.optJSONObject("style");
        if (jSONObjectOptJSONObject9 != null) {
            jSONObjectOptJSONObject2 = jSONObjectOptJSONObject9.optJSONObject("unsupport");
        } else {
            jSONObjectOptJSONObject2 = null;
        }
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject10 != null && (jSONObjectOptJSONObject5 = jSONObjectOptJSONObject10.optJSONObject("button_configs")) != null) {
            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject5.optJSONObject("support");
        } else {
            jSONObjectOptJSONObject3 = null;
        }
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject11 != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject11.optJSONObject("button_configs")) != null) {
            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject4.optJSONObject("unsupport");
        }
        return new C969630bEM(strLIZIZ, c968390bCM, new UniversalBtnConfig(jSONObjectOptJSONObject3, jSONObjectOptJSONObject), new UniversalBtnConfig(jSONObjectOptJSONObject6, jSONObjectOptJSONObject2));
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C969630bEM> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C969630bEM>, Unit> function1) {
        boolean z = this.LJII instanceof C19626811jr;
        return new NewMiniGameWidget(new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 131));
    }
}
