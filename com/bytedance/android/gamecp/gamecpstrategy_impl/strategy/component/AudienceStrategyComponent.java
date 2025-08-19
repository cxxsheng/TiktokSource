package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component;

import X.C19643411mX;
import X.C19664911q0;
import X.C19705311wW;
import X.C637502Ty;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameStrategyInfo;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AudienceStrategyComponent extends GameDetailComponent<C19705311wW> {
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19705311wW> pureWidget, JSONObject jSONObject) {
    }

    public AudienceStrategyComponent() {
        super("strategy");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str;
        boolean zOptBoolean;
        String strOptString;
        String strOptString2 = null;
        if (jSONObject == null) {
            return null;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        GameStrategyInfo gameStrategyInfo = (GameStrategyInfo) C637502Ty.LJII(GameStrategyInfo.class, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (gameStrategyInfo == null) {
            return null;
        }
        List<GameFeedTabInfo> list = gameStrategyInfo.b;
        boolean zOptBoolean2 = false;
        if (list == null || !(!list.isEmpty()) || (str = list.get(0).a) == null) {
            str = "";
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject2 != null) {
            zOptBoolean = jSONObjectOptJSONObject2.optBoolean("hide_tab", false);
        } else {
            zOptBoolean = false;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject3 != null) {
            zOptBoolean2 = jSONObjectOptJSONObject3.optBoolean("jump_all_enable", false);
        }
        JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject4 != null) {
            strOptString = jSONObjectOptJSONObject4.optString("title_name");
        } else {
            strOptString = null;
        }
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("metadata");
        if (jSONObjectOptJSONObject5 != null) {
            strOptString2 = jSONObjectOptJSONObject5.optString("node_selector");
        }
        return new C19705311wW(C19643411mX.LIZIZ(jSONObject), C19643411mX.LIZJ(jSONObject), strOptString, zOptBoolean, zOptBoolean2, gameStrategyInfo.a, gameStrategyInfo.b, null, str, 15, strOptString2, 2432);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19705311wW> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19705311wW>, Unit> function1) {
        AudienceGameDetailStrategyWidget audienceGameDetailStrategyWidget = new AudienceGameDetailStrategyWidget(7, false, false);
        audienceGameDetailStrategyWidget.l = new ALambdaS923S0100000_39(this, 313);
        return audienceGameDetailStrategyWidget;
    }
}
