package com.bytedance.android.gamecp.business.gamedetail.component.floating;

import X.C19626811jr;
import X.C19629711kK;
import X.C19643411mX;
import X.C19664911q0;
import X.C19665411q5;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class FloatingWindowComponent extends GameDetailComponent<C19665411q5> {
    public FloatingWindowComponent() {
        super("floating_window");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        C19626811jr c19626811jr;
        JSONObject jSONObjectOptJSONObject;
        String strLIZIZ;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        String strOptString2 = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (jSONObject != null) {
            jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            jSONObjectOptJSONObject = null;
            strLIZIZ = "";
        }
        if (jSONObject != null) {
            jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style");
        } else {
            jSONObjectOptJSONObject2 = null;
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("icon");
            strOptString2 = jSONObjectOptJSONObject.optString("text");
        } else {
            strOptString = null;
        }
        return new C19665411q5(strLIZIZ, c19626811jr, jSONObjectOptJSONObject2, strOptString2, strOptString);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19665411q5> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19665411q5>, Unit> function1) {
        C19629711kK c19629711kK;
        if (c19664911q0 == null || (c19629711kK = c19664911q0.LJIIIZ) == null) {
            c19629711kK = new C19629711kK(0);
        }
        return new FloatingWindowWidget(c19629711kK, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 134));
    }
}
