package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betasignupbutton;

import X.C11U6;
import X.C19626811jr;
import X.C19638411lj;
import X.C19643411mX;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NewBetaSignUpComponent extends GameDetailComponent<C19638411lj> {
    public NewBetaSignUpComponent() {
        super("beta_apply_button_v4");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19638411lj> pureWidget, JSONObject jSONObject) {
        if (pureWidget != null) {
            pureWidget.a1(new NewBetaApplySignUpEffect(pureWidget.obtainStore()), AFLambdaS397S0000000_39.get$arr$(110));
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        boolean zOptBoolean;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        JSONObject jSONObjectOptJSONObject8;
        String strLIZIZ;
        JSONObject jSONObjectOptJSONObject9 = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style");
        } else {
            jSONObjectOptJSONObject = null;
            jSONObjectOptJSONObject2 = null;
        }
        int iOptInt = 0;
        if (jSONObjectOptJSONObject != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_applied");
            strOptString = jSONObjectOptJSONObject.optString("apply_url");
            strOptString2 = jSONObjectOptJSONObject.optString("plan_id");
            strOptString3 = jSONObjectOptJSONObject.optString("success_toast");
            strOptString4 = jSONObjectOptJSONObject.optString("not_apply_success_toast");
        } else {
            zOptBoolean = false;
            strOptString = null;
            strOptString2 = null;
            strOptString3 = null;
            strOptString4 = null;
        }
        int iOptInt2 = 1;
        if (jSONObjectOptJSONObject != null) {
            iOptInt2 = jSONObjectOptJSONObject.optInt("beta_test_stage", 1);
        }
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("reserved_status", 0);
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString5 = jSONObjectOptJSONObject.optString("apply_success_schema");
        } else {
            strOptString5 = null;
        }
        long jOptLong = 0;
        if (jSONObjectOptJSONObject != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("support_platforms", 0L);
        }
        boolean zLJII = C11U6.LJII(Long.valueOf(jOptLong));
        if (jSONObjectOptJSONObject != null) {
            strOptString6 = jSONObjectOptJSONObject.optString("auto_action");
            jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("button_configs");
        } else {
            strOptString6 = null;
            jSONObjectOptJSONObject3 = null;
        }
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("apply");
        } else {
            jSONObjectOptJSONObject4 = null;
        }
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("apply");
        } else {
            jSONObjectOptJSONObject5 = null;
        }
        UniversalBtnConfig universalBtnConfig = new UniversalBtnConfig(jSONObjectOptJSONObject4, jSONObjectOptJSONObject5);
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject6 = jSONObjectOptJSONObject3.optJSONObject("notapply");
        } else {
            jSONObjectOptJSONObject6 = null;
        }
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject7 = jSONObjectOptJSONObject2.optJSONObject("notapply");
        } else {
            jSONObjectOptJSONObject7 = null;
        }
        UniversalBtnConfig universalBtnConfig2 = new UniversalBtnConfig(jSONObjectOptJSONObject6, jSONObjectOptJSONObject7);
        if (jSONObjectOptJSONObject3 != null) {
            jSONObjectOptJSONObject8 = jSONObjectOptJSONObject3.optJSONObject("unsupport");
        } else {
            jSONObjectOptJSONObject8 = null;
        }
        if (jSONObjectOptJSONObject2 != null) {
            jSONObjectOptJSONObject9 = jSONObjectOptJSONObject2.optJSONObject("unsupport");
        }
        UniversalBtnConfig universalBtnConfig3 = new UniversalBtnConfig(jSONObjectOptJSONObject8, jSONObjectOptJSONObject9);
        String str = "";
        if (jSONObject == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        }
        if (strOptString == null) {
            strOptString = "";
        }
        if (strOptString2 != null) {
            str = strOptString2;
        }
        return new C19638411lj(strLIZIZ, zOptBoolean, strOptString, str, jOptLong, zLJII, false, universalBtnConfig, universalBtnConfig2, universalBtnConfig3, strOptString3, strOptString4, iOptInt, strOptString5, strOptString6, iOptInt2);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19638411lj> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19638411lj>, Unit> function1) {
        C19626811jr c19626811jr;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        return new NewBetaSignUpWidget(c19626811jr, new ALambdaS512S0200000_39(this, (NewBetaSignUpComponent) function1, (Function1<? super PureWidget<C19638411lj>, Unit>) 43));
    }
}
