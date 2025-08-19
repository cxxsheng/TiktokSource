package com.bytedance.android.gamecp.business.gamedetail.component.titlebar.minigame;

import X.C19626811jr;
import X.C19643411mX;
import X.C19664911q0;
import X.C637502Ty;
import X.C968390bCM;
import X.C968420bCP;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.TitleRightBtnComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TitleMiniGameButtonComponent extends TitleRightBtnComponent<C968420bCP> {
    public TitleMiniGameButtonComponent() {
        super("title_minigame_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        C968390bCM c968390bCM = (C968390bCM) C637502Ty.LJII(C968390bCM.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (c968390bCM == null) {
            return null;
        }
        return new C968420bCP(strLIZIZ, c968390bCM);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C968420bCP> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C968420bCP>, Unit> function1) {
        C19626811jr c19626811jr;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        boolean z = false;
        if (c19626811jr != null && c19626811jr.LJII()) {
            z = true;
        }
        return new TitleMiniGameButtonWidget(z, new ALambdaS923S0100000_39(this, 249));
    }
}
