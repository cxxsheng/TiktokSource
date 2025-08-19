package com.bytedance.android.gamecp.business.gamedetail.component.intro;

import X.C19626811jr;
import X.C19643411mX;
import X.C19664911q0;
import X.C19668911qe;
import X.C19687111ta;
import X.C637502Ty;
import X.C962170b2K;
import X.InterfaceC19618611iX;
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
public final class GameIntroComponent extends GameDetailComponent<C19668911qe> {
    public GameIntroComponent() {
        super("game_detail");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        C19687111ta c19687111ta;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        C19626811jr c19626811jr = null;
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            c19687111ta = (C19687111ta) C637502Ty.LJII(C19687111ta.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } else {
            c19687111ta = null;
        }
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        }
        return new C19668911qe(strLIZIZ, c19687111ta, false, c19626811jr);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19668911qe> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19668911qe>, Unit> function1) {
        C962170b2K c962170b2K;
        if (c19664911q0 == null || (c962170b2K = c19664911q0.LJIIIIZZ) == null) {
            c962170b2K = new C962170b2K((Object) null);
        }
        return new GameDetailIntroItemWidget(c962170b2K, AFLambdaS397S0000000_39.get$arr$(114));
    }
}
