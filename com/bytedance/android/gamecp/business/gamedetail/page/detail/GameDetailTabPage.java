package com.bytedance.android.gamecp.business.gamedetail.page.detail;

import X.AbstractC19658911p2;
import X.C19619511ig;
import X.C19626811jr;
import X.C19643411mX;
import X.C19656711og;
import X.C19656911oi;
import X.C19660911pM;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import X.InterfaceC673990QPa;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameDetailTabPage extends AbstractC19658911p2<C19656911oi> {
    public final C19626811jr LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19656911oi> pureWidget, JSONObject jSONObject) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailTabPage(C19626811jr c19626811jr, String tabId, String tabName) {
        super("tab_game_detail");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LJIIJJI = c19626811jr;
        this.LJIIL = tabId;
        this.LJIILIIL = tabName;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        Object next;
        JSONArray jSONArrayOptJSONArray2;
        List<JSONObject> listLIZLLL;
        C19619511ig c19619511ig;
        C19626811jr c19626811jr;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray3;
        JSONObject jSONObjectOptJSONObject2;
        DetailPageViewItemProps detailPageViewItemProps = null;
        if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("structure")) != null && (jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("children")) != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray3.optJSONObject(1)) != null) {
            jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("children");
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray.length());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(((IntIterator) it).nextInt());
                if (jSONObjectOptJSONObject3 != null) {
                    arrayList.add(jSONObjectOptJSONObject3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString((JSONObject) next2, "class"), "tab_navi")) {
                    arrayList2.add(next2);
                }
            }
            JSONArray jSONArrayOptJSONArray4 = ((JSONObject) CollectionsKt___CollectionsKt.first((List) arrayList2)).optJSONArray("children");
            if (jSONArrayOptJSONArray4 != null) {
                IntRange intRangeUntil2 = RangesKt___RangesKt.until(0, jSONArrayOptJSONArray4.length());
                ArrayList arrayList3 = new ArrayList();
                Iterator<Integer> it3 = intRangeUntil2.iterator();
                while (it3.hasNext()) {
                    JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray4.optJSONObject(((IntIterator) it3).nextInt());
                    if (jSONObjectOptJSONObject4 != null) {
                        arrayList3.add(jSONObjectOptJSONObject4);
                    }
                }
                Iterator it4 = arrayList3.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (Intrinsics.areEqual(JSONObjectProtectorUtils.getString((JSONObject) next, "class"), this.LIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                JSONObject jSONObject2 = (JSONObject) next;
                if (jSONObject2 != null && (jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("children")) != null && (listLIZLLL = C19643411mX.LIZLLL(jSONArrayOptJSONArray2)) != null) {
                    DetailPageViewItemProps detailPageViewItemPropsLJFF = null;
                    for (JSONObject jSONObject3 : listLIZLLL) {
                        if (Intrinsics.areEqual(C19643411mX.LIZIZ(jSONObject3), "col_list")) {
                            C19660911pM c19660911pMLJI = LJI();
                            String strLIZIZ = C19643411mX.LIZIZ(jSONObject3);
                            InterfaceC19618611iX interfaceC19618611iX = this.LJI;
                            if (interfaceC19618611iX instanceof C19619511ig) {
                                c19619511ig = (C19619511ig) interfaceC19618611iX;
                            } else {
                                c19619511ig = null;
                            }
                            InterfaceC19618611iX interfaceC19618611iX2 = this.LJII;
                            if (interfaceC19618611iX2 instanceof C19626811jr) {
                                c19626811jr = (C19626811jr) interfaceC19618611iX2;
                            } else {
                                c19626811jr = null;
                            }
                            detailPageViewItemPropsLJFF = c19660911pMLJI.LJFF(strLIZIZ, jSONObject3, c19619511ig, c19626811jr, z, i);
                        }
                    }
                    detailPageViewItemProps = detailPageViewItemPropsLJFF;
                }
            }
        }
        return new C19656911oi(this.LJIIL, this.LJIILIIL, new C19656711og(false), detailPageViewItemProps);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19656911oi> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19656911oi>, Unit> function1) {
        return new DetailTabWidget(this.LJIIJJI, new ALambdaS262S0300000_39(this, c19664911q0, fragmentManager, 11), function1);
    }
}
