package com.bytedance.android.gamecp.business.gamedetail.component.betaapply.signup;

import X.C11U6;
import X.C19619511ig;
import X.C19626811jr;
import X.C19638211lh;
import X.C19638311li;
import X.C19643411mX;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class BetaApplySignUpButtonComponent extends GameDetailComponent<C19638311li> {
    public BetaApplySignUpButtonComponent() {
        super("beta_apply_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19638311li> pureWidget, JSONObject jSONObject) {
        if (pureWidget != null) {
            pureWidget.a1(new BetaApplySignUpEffect(pureWidget.obtainStore()), AFLambdaS397S0000000_39.get$arr$(102));
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        boolean zOptBoolean;
        String strOptString;
        String strOptString2;
        int iOptInt;
        String strLIZIZ;
        float f;
        C19619511ig c19619511ig = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style");
        } else {
            jSONObjectOptJSONObject = null;
            jSONObjectOptJSONObject2 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("is_applied");
            strOptString = jSONObjectOptJSONObject.optString("apply_url");
            strOptString2 = jSONObjectOptJSONObject.optString("plan_id");
        } else {
            zOptBoolean = false;
            strOptString = null;
            strOptString2 = null;
        }
        long jOptLong = 0;
        if (jSONObjectOptJSONObject != null) {
            jOptLong = jSONObjectOptJSONObject.optLong("support_platforms", 0L);
        }
        if (jSONObjectOptJSONObject2 != null) {
            iOptInt = jSONObjectOptJSONObject2.optInt("convert_btn_theme", 0);
        } else {
            iOptInt = 0;
        }
        boolean zLJII = C11U6.LJII(Long.valueOf(jOptLong));
        InterfaceC19618611iX interfaceC19618611iX = this.LJI;
        if (interfaceC19618611iX instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX;
        }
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
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return new C19638311li(strLIZIZ, zOptBoolean, strOptString, str, zLJII, iOptInt, false, Float.valueOf(f));
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19638311li> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19638311li>, Unit> function1) {
        C19626811jr c19626811jr;
        boolean z;
        C19638211lh c19638211lhLIZJ;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        boolean z2 = true;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && c19638211lhLIZJ.LJIIIIZZ()) {
            z = true;
        } else {
            z = false;
        }
        if (c19626811jr == null || !c19626811jr.LJII()) {
            z2 = false;
        }
        return new BetaApplyButtonItemWidget(z, z2, c19626811jr, new ALambdaS512S0200000_39(this, (BetaApplySignUpButtonComponent) function1, (Function1<? super PureWidget<C19638311li>, Unit>) 27));
    }
}
