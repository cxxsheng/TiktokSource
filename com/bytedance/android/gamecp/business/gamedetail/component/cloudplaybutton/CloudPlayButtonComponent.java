package com.bytedance.android.gamecp.business.gamedetail.component.cloudplaybutton;

import X.C19619511ig;
import X.C19626811jr;
import X.C19627011jt;
import X.C19627311jw;
import X.C19627411jx;
import X.C19629711kK;
import X.C19630711kU;
import X.C19630811kV;
import X.C19630911kW;
import X.C19638211lh;
import X.C19643411mX;
import X.C19664911q0;
import X.C637502Ty;
import X.InterfaceC19618611iX;
import X.InterfaceC19625111ja;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CloudPlayButtonComponent extends GameDetailComponent<C19630811kV> {
    public CloudPlayButtonComponent() {
        super("cloud_launch_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        C19630711kU c19630711kU;
        C19630911kW c19630911kW;
        C19626811jr c19626811jr;
        float f;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        C19619511ig c19619511ig = null;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            c19630711kU = (C19630711kU) C637502Ty.LJII(C19630711kU.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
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
        InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
        if (interfaceC19618611iX2 instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX2;
        }
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return new C19630811kV(strLIZIZ, c19630911kW, c19630711kU, c19626811jr, Float.valueOf(f));
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19630811kV> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19630811kV>, Unit> function1) {
        C19626811jr c19626811jr;
        C19629711kK c19629711kK;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        InterfaceC19625111ja c19627311jw = new C19627311jw();
        boolean z = false;
        if (c19626811jr != null && c19626811jr.LJII()) {
            C19638211lh c19638211lhLIZJ = c19626811jr.LIZJ();
            c19627311jw = (c19638211lhLIZJ == null || !c19638211lhLIZJ.LJIIIIZZ()) ? new C19627411jx() : new C19627011jt();
        }
        if (c19664911q0 == null || (c19629711kK = c19664911q0.LJIIIZ) == null) {
            c19629711kK = new C19629711kK(0);
        }
        if (c19626811jr != null && c19626811jr.LJII()) {
            z = true;
        }
        return new CloudPlayButtonWidget(c19629711kK, c19627311jw, z, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 98));
    }
}
