package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.reservebutton;

import X.C19626811jr;
import X.C19629711kK;
import X.C19643411mX;
import X.C19647311nA;
import X.C19664911q0;
import X.C19681511sg;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.NewReserveWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NewReserveComponent extends GameDetailComponent<C19647311nA> {
    public UniversalBtnConfig LJIIJ;
    public UniversalBtnConfig LJIIJJI;
    public UniversalBtnConfig LJIIL;
    public UniversalBtnConfig LJIILIIL;
    public int LJIILJJIL;

    public NewReserveComponent() {
        super("reserve_button_v4");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19647311nA> pureWidget, JSONObject jSONObject) {
        String strOptString;
        int iOptInt;
        int iLongValue;
        C19626811jr c19626811jr;
        C19681511sg c19681511sgLJ;
        Long lLJI;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        if (pureWidget != null) {
            if (jSONObject == null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data")) == null || (strOptString = jSONObjectOptJSONObject2.optString("name")) == null) {
                strOptString = "";
            }
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("gift_num");
            } else {
                iOptInt = 0;
            }
            Context context = pureWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            InterfaceC19618611iX interfaceC19618611iX = this.LJII;
            if ((interfaceC19618611iX instanceof C19626811jr) && (c19626811jr = (C19626811jr) interfaceC19618611iX) != null && (c19681511sgLJ = c19626811jr.LJ()) != null && (lLJI = c19681511sgLJ.LJI()) != null) {
                iLongValue = (int) lLJI.longValue();
            } else {
                iLongValue = 0;
            }
            pureWidget.a1(new AudienceOrderEffect(strOptString, context, iOptInt, iLongValue, pureWidget.obtainStore()), AFLambdaS397S0000000_39.get$arr$(111));
        }
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        int iOptInt;
        boolean z2;
        long jOptLong;
        String strLIZIZ;
        String strOptString = null;
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        } else {
            jSONObjectOptJSONObject = null;
            jSONObjectOptJSONObject2 = null;
        }
        int iOptLong = 0;
        if (jSONObjectOptJSONObject != null) {
            iOptInt = jSONObjectOptJSONObject.optInt("reserve_theme", 0);
        } else {
            iOptInt = 0;
        }
        if (jSONObjectOptJSONObject2 != null) {
            if (jSONObjectOptJSONObject2.optLong("reserved_status") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            jOptLong = jSONObjectOptJSONObject2.optLong("support_platforms", 0L);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("button_configs");
            if (jSONObjectOptJSONObject3 != null && jSONObjectOptJSONObject != null) {
                this.LJIIJ = new UniversalBtnConfig(jSONObjectOptJSONObject3.optJSONObject("reserve"), jSONObjectOptJSONObject.optJSONObject("reserve"));
                this.LJIIJJI = new UniversalBtnConfig(jSONObjectOptJSONObject3.optJSONObject("unreserve"), jSONObjectOptJSONObject.optJSONObject("unreserve"));
                this.LJIIL = new UniversalBtnConfig(jSONObjectOptJSONObject3.optJSONObject("unsupport"), jSONObjectOptJSONObject.optJSONObject("unsupport"));
                this.LJIILIIL = new UniversalBtnConfig(jSONObjectOptJSONObject3.optJSONObject("game_online"), jSONObjectOptJSONObject.optJSONObject("game_online"));
            }
            strOptString = jSONObjectOptJSONObject2.optString("auto_action");
        } else {
            z2 = false;
            jOptLong = 0;
        }
        if (jSONObjectOptJSONObject2 != null) {
            iOptLong = (int) jSONObjectOptJSONObject2.optLong("interactive_style", 0L);
        }
        this.LJIILJJIL = iOptLong;
        if (jSONObjectOptJSONObject2 != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObjectOptJSONObject2);
        } else {
            strLIZIZ = "";
        }
        return new C19647311nA(strLIZIZ, z2, false, Long.valueOf(jOptLong), iOptInt, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, strOptString, this.LJIILJJIL);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19647311nA> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19647311nA>, Unit> function1) {
        C19629711kK c19629711kK;
        boolean z = this.LJII instanceof C19626811jr;
        if (c19664911q0 == null || (c19629711kK = c19664911q0.LJIIIZ) == null) {
            c19629711kK = new C19629711kK(0);
        }
        NewReserveWidget newReserveWidget = new NewReserveWidget(c19629711kK);
        newReserveWidget.l = new ALambdaS512S0200000_39((Function1) function1, (Function1<? super PureWidget<C19647311nA>, Unit>) this, (NewReserveComponent) 52);
        return newReserveWidget;
    }
}
