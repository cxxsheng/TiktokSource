package com.bytedance.android.gamecp.business.gamedetail.component.minigameplay;

import X.C19614011hn;
import X.C19614911hw;
import X.C19624311jS;
import X.C19626811jr;
import X.C19627011jt;
import X.C19627311jw;
import X.C19627411jx;
import X.C19629711kK;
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
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class MiniGamePlayLaunchButtonComponent extends GameDetailComponent<C19624311jS> {
    public MiniGamePlayLaunchButtonComponent() {
        super("mini_gameplay_launch_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        C19614011hn c19614011hn;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        C19614911hw c19614911hw = null;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            c19614011hn = (C19614011hn) C637502Ty.LJII(C19614011hn.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("style");
            if (jSONObjectOptJSONObject2 != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2);
            }
            c19614911hw = (C19614911hw) C637502Ty.LJII(C19614911hw.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        } else {
            c19614011hn = null;
        }
        return new C19624311jS(strLIZIZ, c19614011hn, c19614911hw);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19624311jS> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19624311jS>, Unit> function1) {
        C19626811jr c19626811jr;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        C19629711kK c19629711kK = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        InterfaceC19625111ja c19627311jw = new C19627311jw();
        boolean z = true;
        if (c19626811jr != null && c19626811jr.LJII()) {
            C19638211lh c19638211lhLIZJ = c19626811jr.LIZJ();
            c19627311jw = (c19638211lhLIZJ == null || !c19638211lhLIZJ.LJIIIIZZ()) ? new C19627411jx() : new C19627011jt();
        }
        if (c19664911q0 != null) {
            c19629711kK = c19664911q0.LJIIIZ;
        }
        if (c19626811jr == null || !c19626811jr.LJII()) {
            z = false;
        }
        return new MiniGamePlayLaunchButtonWidget(c19629711kK, c19627311jw, z, AFLambdaS397S0000000_39.get$arr$(118));
    }
}
