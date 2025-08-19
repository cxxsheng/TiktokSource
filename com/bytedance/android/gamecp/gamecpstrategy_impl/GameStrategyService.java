package com.bytedance.android.gamecp.gamecpstrategy_impl;

import X.AbstractC19658911p2;
import X.C09RY;
import X.C09S1;
import X.C09S5;
import X.C09S9;
import X.C09SB;
import X.C09SD;
import X.C09TE;
import X.C09TG;
import X.C09TI;
import X.C09TK;
import X.C09TM;
import X.C09TO;
import X.C09TQ;
import X.C09TS;
import X.C09U5;
import X.C09UI;
import X.C09UY;
import X.C0A51;
import X.C0AEM;
import X.C19661311pQ;
import X.C19673711rQ;
import X.C19674411rX;
import X.C19706811wl;
import X.C19708011wx;
import X.C1IFS;
import X.C21194417q7;
import X.C2410609Px;
import X.C2413709Rc;
import X.C2415409Rt;
import X.C2420809Tv;
import X.C2422409Ul;
import X.C2538709qQ;
import X.C2547009rl;
import X.C2587109yE;
import X.C262410AAa;
import X.C264340AHl;
import X.InterfaceC19660811pL;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.business.gamedetail.page.PageBuilder;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceStrategyComponent;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceStrategyComponentV3;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitor;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.ies.viewpager.PagerItemWidget;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class GameStrategyService implements InterfaceC19660811pL {
    @Override // X.InterfaceC19660811pL
    public GameDetailComponent<? extends DetailPageViewItemProps> getAudienceStrategyComponent() {
        return new AudienceStrategyComponent();
    }

    @Override // X.InterfaceC19660811pL
    public GameDetailComponent<? extends DetailPageViewItemProps> getAudienceStrategyComponentV3() {
        return new AudienceStrategyComponentV3();
    }

    @Override // X.InterfaceC19660811pL
    public void setStrategyPhotoConfig() {
        HostProxy.getHostService().getStrategyService().setStrategyPhotoConfig();
    }

    public GameStrategyService() {
        C09UY.LJ.LIZIZ();
        if (Intrinsics.areEqual("modelx", "modelx")) {
            C09S5.LJ.LIZIZ();
            C09SB.LJ.LIZIZ();
            C09TM.LJ.LIZIZ();
            C09S9.LJ.LIZIZ();
            C0AEM.LJ.LIZIZ();
            C2410609Px.LJ.LIZIZ();
            C09U5.LJ.LIZIZ();
            C09RY.LJ.LIZIZ();
            C2547009rl.LJ.LIZIZ();
            C2415409Rt.LJ.LIZIZ();
            C09TK.LJ.LIZIZ();
            C2538709qQ.LJ.LIZIZ();
            C21194417q7.LJ.LIZIZ();
            C2587109yE.LJ.LIZIZ();
            C09TE.LJ.LIZIZ();
            C09UI.LJ.LIZIZ();
            C09TI.LJ.LIZIZ();
            C09TG.LJ.LIZIZ();
            C262410AAa.LJ.LIZIZ();
            C09TS.LJ.LIZIZ();
            C09SD.LJ.LIZIZ();
            C09S1.LJ.LIZIZ();
            C09TO.LJ.LIZIZ();
            C2413709Rc.LJ.LIZIZ();
            C2420809Tv.LJ.LIZIZ();
            C264340AHl.LJ.LIZIZ();
            C0A51.LJ.LIZIZ();
            C1IFS.LJ.LIZIZ();
            C09TQ.LJ.LIZIZ();
        }
    }

    @Override // X.InterfaceC19660811pL
    public void clearStrategyMonitor(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        StrategyMonitor.LIZ.LIZLLL(gameId);
    }

    @Override // X.InterfaceC19660811pL
    public void bindState(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C19673711rQ.LIZIZ(fragment, new C19706811wl(63, null, null, null));
    }

    @Override // X.InterfaceC19660811pL
    public PagerItemWidget<?> getAudienceStrategyTabWidget(final String tabId, final String tabName) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        PageBuilder pageBuilder = new PageBuilder();
        PageBuilder.LJ(pageBuilder, new AbstractC19658911p2<C19708011wx>(tabId, tabName) { // from class: X.11s1
            public final String LJIIJJI;
            public final String LJIIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("tab_strategy");
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                this.LJIIJJI = tabId;
                this.LJIIL = tabName;
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                JSONArray jSONArrayOptJSONArray;
                Object next;
                JSONArray jSONArrayOptJSONArray2;
                JSONObject jSONObjectOptJSONObject2;
                JSONObject jSONObjectOptJSONObject3;
                String string;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("structure")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("children")) != null) {
                    Iterator it = ((ArrayList) C19643411mX.LIZLLL(jSONArrayOptJSONArray)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((JSONObject) next).optString("id"), "game_detail_page")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    JSONObject jSONObject2 = (JSONObject) next;
                    if (jSONObject2 != null && (jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("children")) != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("data")) != null && (string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject3, "name")) != null) {
                        C19705111wU.LJ = string;
                    }
                }
                return new C19708011wx(this.LJIIJJI, this.LJIIL);
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C19708011wx> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19708011wx>, Unit> function1) {
                return new C19707811wv(function1);
            }
        });
        C19674411rX<C19661311pQ> state = C2422409Ul.LIZ();
        Intrinsics.checkNotNullParameter(state, "state");
        pageBuilder.LIZ = state;
        pageBuilder.LIZIZ = null;
        pageBuilder.LIZJ = null;
        PageBuilder.LIZIZ(pageBuilder);
        PureWidget pureWidgetLIZLLL = pageBuilder.LIZLLL();
        Intrinsics.checkNotNull(pureWidgetLIZLLL, "null cannot be cast to non-null type com.bytedance.ies.viewpager.PagerItemWidget<*>");
        return (PagerItemWidget) pureWidgetLIZLLL;
    }

    @Override // X.InterfaceC19660811pL
    public PagerItemWidget<?> getAudienceStrategyTabWidgetV4(final String tabId, final String tabName) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        PageBuilder pageBuilder = new PageBuilder();
        PageBuilder.LJ(pageBuilder, new AbstractC19658911p2<C19708011wx>(tabId, tabName) { // from class: X.11s0
            public final String LJIIJJI;
            public final String LJIIL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("tab_strategy");
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(tabName, "tabName");
                this.LJIIJJI = tabId;
                this.LJIIL = tabName;
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final InterfaceC673990QPa LIZLLL(boolean z, int i, JSONObject jSONObject) {
                JSONObject jSONObjectOptJSONObject;
                JSONArray jSONArrayOptJSONArray;
                Object next;
                JSONArray jSONArrayOptJSONArray2;
                JSONObject jSONObjectOptJSONObject2;
                JSONObject jSONObjectOptJSONObject3;
                String string;
                if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("structure")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("children")) != null) {
                    Iterator it = ((ArrayList) C19643411mX.LIZLLL(jSONArrayOptJSONArray)).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((JSONObject) next).optString("id"), "game_detail_page")) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    JSONObject jSONObject2 = (JSONObject) next;
                    if (jSONObject2 != null && (jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("children")) != null && (jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(0)) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("data")) != null && (string = JSONObjectProtectorUtils.getString(jSONObjectOptJSONObject3, "name")) != null) {
                        C19705111wU.LJ = string;
                    }
                }
                return new C19708011wx(this.LJIIJJI, this.LJIIL);
            }

            @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
            public final PureWidget<C19708011wx> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19708011wx>, Unit> function1) {
                return new GameStrategyTabWidgetV4(function1);
            }
        });
        C19674411rX<C19661311pQ> state = C2422409Ul.LIZ();
        Intrinsics.checkNotNullParameter(state, "state");
        pageBuilder.LIZ = state;
        pageBuilder.LIZIZ = null;
        pageBuilder.LIZJ = null;
        PageBuilder.LIZIZ(pageBuilder);
        PureWidget pureWidgetLIZLLL = pageBuilder.LIZLLL();
        Intrinsics.checkNotNull(pureWidgetLIZLLL, "null cannot be cast to non-null type com.bytedance.ies.viewpager.PagerItemWidget<*>");
        return (PagerItemWidget) pureWidgetLIZLLL;
    }
}
