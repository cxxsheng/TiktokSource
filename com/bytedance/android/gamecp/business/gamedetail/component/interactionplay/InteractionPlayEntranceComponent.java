package com.bytedance.android.gamecp.business.gamedetail.component.interactionplay;

import X.C19619511ig;
import X.C19626811jr;
import X.C19643411mX;
import X.C19664911q0;
import X.C19676311rq;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class InteractionPlayEntranceComponent extends GameDetailComponent<C19676311rq> {
    public InteractionPlayEntranceComponent() {
        super("interaction_play_entrance");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZIZ;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        float f;
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        } else {
            strLIZIZ = "";
        }
        C19619511ig c19619511ig = null;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
            strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
            strOptString2 = jSONObjectOptJSONObject.optString("icon");
            strOptString3 = jSONObjectOptJSONObject.optString("sub_icon");
            strOptString4 = jSONObjectOptJSONObject.optString("button_text");
            strOptString5 = jSONObjectOptJSONObject.optString("button_schema");
        } else {
            strOptString = null;
            strOptString2 = null;
            strOptString3 = null;
            strOptString4 = null;
            strOptString5 = null;
        }
        InterfaceC19618611iX interfaceC19618611iX = this.LJI;
        if (interfaceC19618611iX instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX;
        }
        if (c19619511ig != null && c19619511ig.LIZJ()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        return new C19676311rq(strLIZIZ, strOptString, strOptString5, strOptString2, strOptString3, strOptString4, true, f);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19676311rq> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19676311rq>, Unit> function1) {
        C19626811jr c19626811jr;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        InteractionPlayEntranceLayerWidget interactionPlayEntranceLayerWidget = new InteractionPlayEntranceLayerWidget(c19626811jr, AFLambdaS397S0000000_39.get$arr$(113));
        interactionPlayEntranceLayerWidget.l = new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 135);
        return interactionPlayEntranceLayerWidget;
    }
}
