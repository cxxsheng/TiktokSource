package Y;

import X.C0XNL;
import X.C1165090gJc;
import X.C1165310gJy;
import X.C1166270gLW;
import X.C1166860gMT;
import X.C1166870gMU;
import X.C1168140gOX;
import X.C1176270gbe;
import X.C1190370gyO;
import X.C1IUN;
import X.C8398039t;
import X.InterfaceC1164620gIr;
import X.InterfaceC1164900gJJ;
import X.InterfaceC1992507kW;
import android.view.View;
import bolts.Task;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.adapter.sug.SearchSugGoodsIcon;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class ACListenerS8S1201000_26 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS8S1201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1201000_26.class.getName());
            LIZ$0(aCListenerS8S1201000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS8S1201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1201000_26.class.getName());
            LIZ$1(aCListenerS8S1201000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        C1165090gJc c1165090gJc = (C1165090gJc) aCListenerS8S1201000_26.l1;
        int i = aCListenerS8S1201000_26.i3;
        SearchSugEntity searchSugEntity = (SearchSugEntity) aCListenerS8S1201000_26.l2;
        String str = aCListenerS8S1201000_26.s0;
        c1165090gJc.getClass();
        c1165090gJc.i2(i, searchSugEntity, str, Long.valueOf(System.currentTimeMillis()), c1165090gJc.itemView);
    }

    public static final void onClick$3(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS8S1201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1201000_26.class.getName());
            LIZ$2(aCListenerS8S1201000_26, view);
        }
    }

    public static final void onClick$4(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS8S1201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS8S1201000_26.class.getName());
            LIZ$3(aCListenerS8S1201000_26, view);
        }
    }

    public static void LIZ$0(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        int iIntValue;
        NextLiveData<Integer> nextLiveDataBl1;
        Integer value;
        C1166860gMT c1166860gMT = (C1166860gMT) aCListenerS8S1201000_26.l1;
        int i = aCListenerS8S1201000_26.i3;
        SearchSugEntity searchSugEntity = (SearchSugEntity) aCListenerS8S1201000_26.l2;
        String str = aCListenerS8S1201000_26.s0;
        if (str == null) {
            str = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c1166860gMT.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String simpleName = null;
        if (jCurrentTimeMillis2 - c1166860gMT.b >= 500) {
            c1166860gMT.b = jCurrentTimeMillis2;
            String str2 = C1176270gbe.LJIJ;
            SuggestViewModel suggestViewModel = c1166860gMT.g;
            if (suggestViewModel != null && (nextLiveDataBl1 = suggestViewModel.bl1()) != null && (value = nextLiveDataBl1.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 3;
            }
            Task.callInBackground(new ACallableS0S4202000_26(c1166860gMT, searchSugEntity, C1168140gOX.LIZ(), i, iIntValue, str2, C1IUN.LIZJ.getSearchSessionId(), C1166270gLW.LIZ(), 0));
            InterfaceC1164900gJJ interfaceC1164900gJJ = c1166860gMT.a;
            if (interfaceC1164900gJJ != null) {
                interfaceC1164900gJJ.Tp(searchSugEntity, str, i, new ALambdaS910S0100000_26(c1166860gMT, 25), jCurrentTimeMillis, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1201000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.ecs101.NoSaasEcLynxSugViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_adapter_ecsug_NoSaasEcLynxSugViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        String groupId;
        Function0<Unit> function0 = ((C1190370gyO) aCListenerS8S1201000_26.l1).LIZLLL;
        if (function0 != null) {
            function0.invoke();
        }
        ((C1190370gyO) aCListenerS8S1201000_26.l1).LIZIZ(((DuxTextView) aCListenerS8S1201000_26.l2).getText().toString(), "visual_recom_search");
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        trendingWordsClickMobEvent.LJJIII(((C1190370gyO) aCListenerS8S1201000_26.l1).LIZ, "c72566.d0");
        VisualSearchParams visualSearchParams = ((C1190370gyO) aCListenerS8S1201000_26.l1).LJIIZILJ;
        String simpleName = null;
        if (visualSearchParams != null) {
            groupId = visualSearchParams.getGroupId();
        } else {
            groupId = null;
        }
        trendingWordsClickMobEvent.LJJIJIL(groupId);
        trendingWordsClickMobEvent.LLIIIZ(aCListenerS8S1201000_26.s0);
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(aCListenerS8S1201000_26.i3));
        trendingWordsClickMobEvent.LLIIL("visual_recom_search");
        trendingWordsClickMobEvent.LJJI("is_draw_page", ProfileManager.VERSION);
        trendingWordsClickMobEvent.post();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1201000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.VisualCircleSearchPageMaskView$getWordItemView$1", "com_ss_android_ugc_aweme_search_visualsearch_ui_VisualCircleSearchPageMaskView$getWordItemView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        String id;
        String specialType;
        String tagText;
        String id2;
        SearchSugGoodsIcon searchSugGoodsIcon = (SearchSugGoodsIcon) aCListenerS8S1201000_26.l1;
        int i = aCListenerS8S1201000_26.i3;
        SearchSugEntity searchSugEntity = (SearchSugEntity) aCListenerS8S1201000_26.l2;
        searchSugGoodsIcon.getClass();
        Word wordLJI = searchSugEntity.LJI();
        String str = "";
        if (wordLJI == null) {
            id = "";
        } else {
            id = wordLJI.getId();
        }
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        String simpleName = null;
        if (sugExtraInfoLJ == null || (specialType = sugExtraInfoLJ.getSpecialType()) == null) {
            specialType = "";
        }
        SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
        if (sugExtraInfoLJ2 == null || (tagText = sugExtraInfoLJ2.getTagText()) == null) {
            tagText = "";
        }
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        Word wordLJI2 = searchSugEntity.LJI();
        if (wordLJI2 == null || (id2 = wordLJI2.getId()) == null) {
            id2 = "";
        }
        trendingWordsClickMobEvent.LJJIJIL(id2);
        trendingWordsClickMobEvent.LLIIL("sug");
        trendingWordsClickMobEvent.LLIIIZ(searchSugEntity.LIZ());
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
        trendingWordsClickMobEvent.LLFZ(specialType);
        trendingWordsClickMobEvent.LLIIIL(tagText);
        trendingWordsClickMobEvent.LLF(SugGoodsKt.LIZLLL(searchSugEntity));
        trendingWordsClickMobEvent.LL("jump_goods");
        trendingWordsClickMobEvent.LJLLLLLL(id);
        trendingWordsClickMobEvent.LJJL(searchSugEntity.LIZJ());
        trendingWordsClickMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
        TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
        trendingWordsClickMobEvent2.LJLJLJ();
        trendingWordsClickMobEvent2.LJ("session_id", C1166270gLW.LIZ(), InterfaceC1992507kW.LIZ);
        trendingWordsClickMobEvent2.post();
        InterfaceC1164900gJJ interfaceC1164900gJJ = ((SearchSugGoodsIcon) aCListenerS8S1201000_26.l1).LJFF;
        if (interfaceC1164900gJJ != null) {
            SearchSugEntity searchSugEntity2 = (SearchSugEntity) aCListenerS8S1201000_26.l2;
            String str2 = aCListenerS8S1201000_26.s0;
            if (str2 != null) {
                str = str2;
            }
            interfaceC1164900gJJ.Br(searchSugEntity2, str, aCListenerS8S1201000_26.i3, null, 0L);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1201000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.sug1.SearchSugGoodsIcon$show$2", "com_ss_android_ugc_aweme_discover_adapter_sug_SearchSugGoodsIcon$show$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS8S1201000_26 aCListenerS8S1201000_26, View view) {
        String specialType;
        String tagText;
        String poiId;
        String previousPage;
        String jSONString;
        ArrayList<String> ecomInterveneQuerySpreadIds;
        C1166870gMU c1166870gMU = (C1166870gMU) aCListenerS8S1201000_26.l1;
        SearchSugEntity searchSugEntity = (SearchSugEntity) aCListenerS8S1201000_26.l2;
        String str = aCListenerS8S1201000_26.s0;
        String id = "";
        if (str == null) {
            str = "";
        }
        int i = aCListenerS8S1201000_26.i3;
        View itemView = c1166870gMU.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        String simpleName = null;
        if (System.currentTimeMillis() - c1166870gMU.b >= 500) {
            c1166870gMU.b = System.currentTimeMillis();
            Word wordLJI = searchSugEntity.LJI();
            if (wordLJI != null) {
                id = wordLJI.getId();
            }
            SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
            if (sugExtraInfoLJ != null) {
                specialType = sugExtraInfoLJ.getSpecialType();
            } else {
                specialType = null;
            }
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            if (sugExtraInfoLJ2 != null) {
                tagText = sugExtraInfoLJ2.getTagText();
            } else {
                tagText = null;
            }
            String str2 = C1176270gbe.LJIJ;
            TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
            trendingWordsClickMobEvent.LJJIJIL(id);
            trendingWordsClickMobEvent.LLIIL("sug");
            trendingWordsClickMobEvent.LLIIIZ(searchSugEntity.LIZ());
            trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i));
            trendingWordsClickMobEvent.LLFZ(specialType);
            trendingWordsClickMobEvent.LLIIIL(tagText);
            trendingWordsClickMobEvent.LLF(SugGoodsKt.LIZLLL(searchSugEntity));
            trendingWordsClickMobEvent.LL(GoodsType.LIZ(searchSugEntity));
            trendingWordsClickMobEvent.LJLLLLLL(id);
            SearchEnterParam searchEnterParam = c1166870gMU.c;
            if (searchEnterParam != null) {
                poiId = searchEnterParam.getPoiId();
            } else {
                poiId = null;
            }
            trendingWordsClickMobEvent.LJJLIIIJLLLLLLLZ(poiId);
            trendingWordsClickMobEvent.LJJL(searchSugEntity.LIZJ());
            trendingWordsClickMobEvent.appendExtraParams(searchSugEntity.LIZIZ());
            TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
            trendingWordsClickMobEvent2.LJJLJLI(C1165310gJy.LIZJ(searchSugEntity));
            trendingWordsClickMobEvent2.LJJLIL(C1165310gJy.LIZLLL(searchSugEntity));
            trendingWordsClickMobEvent2.LJJLJ(C1165310gJy.LJ(searchSugEntity));
            trendingWordsClickMobEvent2.LJLJL(VideoInfoExtraHelper.LIZ(c1166870gMU.c));
            trendingWordsClickMobEvent2.LLD(3);
            trendingWordsClickMobEvent2.LJLLL(str2);
            SearchEnterParam searchEnterParam2 = c1166870gMU.c;
            if (searchEnterParam2 == null) {
                previousPage = null;
            } else {
                previousPage = searchEnterParam2.getPreviousPage();
            }
            trendingWordsClickMobEvent2.LJJJ(previousPage);
            trendingWordsClickMobEvent2.LLIIIJ("0");
            C1IUN c1iun = C1IUN.LIZJ;
            trendingWordsClickMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
            trendingWordsClickMobEvent2.LJLJLLL();
            trendingWordsClickMobEvent2.LLIFFJFJJ(C1165310gJy.LJI(searchSugEntity, c1166870gMU.c));
            trendingWordsClickMobEvent2.LJLZ(C1165310gJy.LJFF(searchSugEntity));
            trendingWordsClickMobEvent2.LLII(C1165310gJy.LJII(searchSugEntity));
            String searchSessionId = c1iun.getSearchSessionId();
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            trendingWordsClickMobEvent2.LJ("search_session_id", searchSessionId, c8398039t);
            trendingWordsClickMobEvent2.LJ("ecom_lynx_type", c1166870gMU.j2(searchSugEntity), c8398039t);
            SugExtraInfo sugExtraInfoLJ3 = searchSugEntity.LJ();
            if (sugExtraInfoLJ3 != null && (ecomInterveneQuerySpreadIds = sugExtraInfoLJ3.getEcomInterveneQuerySpreadIds()) != null) {
                jSONString = ECHybridGsonUtilKt.toJSONString(ecomInterveneQuerySpreadIds);
            } else {
                jSONString = null;
            }
            trendingWordsClickMobEvent2.LJ("ecom_intervene_query_spread_ids", jSONString, c8398039t);
            trendingWordsClickMobEvent2.post();
            InterfaceC1164620gIr interfaceC1164620gIr = c1166870gMU.a;
            if (interfaceC1164620gIr != null) {
                interfaceC1164620gIr.qK(i, searchSugEntity, str);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS8S1201000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.sug1.vie.SaasEcLynxSugViewHolder$bind$1", "com_ss_android_ugc_aweme_search_common_result_sug_viewholder_SaasEcLynxSugViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS8S1201000_26(int i, Object obj, Object obj2, String str, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.i3 = i;
        this.l2 = obj2;
        this.s0 = str;
    }
}
