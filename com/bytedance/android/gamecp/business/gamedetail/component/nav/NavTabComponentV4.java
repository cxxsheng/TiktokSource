package com.bytedance.android.gamecp.business.gamedetail.component.nav;

import X.C19626811jr;
import X.C19643411mX;
import X.C19658811p1;
import X.C19659311p6;
import X.C19660911pM;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NavTabComponentV4 extends GameDetailComponent<C19659311p6> {
    public final C19660911pM LJIIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavTabComponentV4(C19660911pM componentFactory) {
        super("tab_navi_v4");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.LJIIJ = componentFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.ArrayList] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        String strLIZJ;
        ?? EmptyList;
        boolean zOptBoolean;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        JSONObject jSONObjectOptJSONObject2;
        String strOptString2;
        String strLIZIZ = "tab_navi_v4";
        if (jSONObject == null) {
            strLIZJ = "tab_navi_v4";
        } else {
            strLIZJ = C19643411mX.LIZJ(jSONObject);
            strLIZIZ = C19643411mX.LIZIZ(jSONObject);
        }
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("children")) != null) {
            List<JSONObject> listLIZLLL = C19643411mX.LIZLLL(jSONArrayOptJSONArray);
            EmptyList = new ArrayList();
            Iterator it = ((ArrayList) listLIZLLL).iterator();
            while (it.hasNext()) {
                JSONObject jSONObject2 = (JSONObject) it.next();
                String strOptString3 = jSONObject2.optString("class");
                if (strOptString3 != null && (strOptString = jSONObject2.optString("id")) != null && (jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("metadata")) != null && (strOptString2 = jSONObjectOptJSONObject2.optString("tab_name")) != null) {
                    EmptyList.add(new C19658811p1(strOptString, strOptString2, strOptString3));
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z2 = false;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("style")) != null) {
            zOptBoolean = jSONObjectOptJSONObject.optBoolean("hide_tab");
        } else {
            zOptBoolean = false;
        }
        if (zOptBoolean && EmptyList.size() <= 1) {
            z2 = true;
        }
        return new C19659311p6(strLIZJ, strLIZIZ, EmptyList, 1, Boolean.valueOf(z2), "tab_game_detail", null, -1);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19659311p6> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19659311p6>, Unit> function1) {
        C19626811jr c19626811jr;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (c19626811jr != null) {
            c19626811jr.LJII();
        }
        NavTabWidgetV4 navTabWidgetV4 = new NavTabWidgetV4(c19664911q0, c19626811jr, this.LJIIJ, sVEAdapter);
        navTabWidgetV4.Eh(AFLambdaS397S0000000_39.get$arr$(123));
        return navTabWidgetV4;
    }
}
