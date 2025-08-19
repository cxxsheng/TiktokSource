package Y;

import X.C0XNL;
import X.C1179810ghM;
import X.C1179830ghO;
import X.C1185840gr5;
import X.C1187220gtJ;
import X.C877210YMq;
import X.InterfaceC1185820gr3;
import X.InterfaceC1186810gse;
import X.InterfaceC1188230guw;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.widget.GuideSearchHeadView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.board.CommonSingleLineTextComponent;
import com.ss.android.ugc.aweme.search.mob.ChooseSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.mob.FilterFoldClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ACListenerS15S0201000_26 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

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

    public static final void onClick$0(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS15S0201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0201000_26.class.getName());
            LIZ$0(aCListenerS15S0201000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS15S0201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0201000_26.class.getName());
            LIZ$1(aCListenerS15S0201000_26, view);
        }
    }

    public static final void onClick$2(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS15S0201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0201000_26.class.getName());
            LIZ$2(aCListenerS15S0201000_26, view);
        }
    }

    public static final void onClick$3(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS15S0201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0201000_26.class.getName());
            LIZ$3(aCListenerS15S0201000_26, view);
        }
    }

    public static final void onClick$4(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS15S0201000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS15S0201000_26.class.getName());
            LIZ$4(aCListenerS15S0201000_26, view);
        }
    }

    public static void LIZ$0(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        C1179830ghO c1179830ghO = (C1179830ghO) aCListenerS15S0201000_26.l0;
        List<GuideSearchWord> list = c1179830ghO.c;
        int i = aCListenerS15S0201000_26.i2;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            GuideSearchWord guideSearchWord = (GuideSearchWord) obj;
            if (i2 != i) {
                guideSearchWord.setSelected(false);
                c1179830ghO.notifyItemChanged(i2);
            } else if (i2 == i) {
                guideSearchWord.setSelected(!guideSearchWord.getSelected());
                c1179830ghO.notifyItemChanged(i2);
            }
            i2 = i3;
        }
        String simpleName = null;
        ((C1179810ghM) aCListenerS15S0201000_26.l1).LJIIJJI(((C1179830ghO) aCListenerS15S0201000_26.l0).c.get(aCListenerS15S0201000_26.i2), aCListenerS15S0201000_26.i2, null);
        ((C1179810ghM) aCListenerS15S0201000_26.l1).LJI(((C1179830ghO) aCListenerS15S0201000_26.l0).c.get(aCListenerS15S0201000_26.i2), ((C1179830ghO) aCListenerS15S0201000_26.l0).e);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0201000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.gui3.CommodityGuideSearchHeadView$CommodityGuideSearchAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_discover_commodity_holder_guidesearch_CommodityGuideSearchHeadView$CommodityGuideSearchAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS15S0201000_26 r11, android.view.View r12) {
        /*
            java.lang.Object r0 = r11.l0
            X.0h77 r0 = (X.C1195780h77) r0
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel r1 = r0.LJIILJJIL
            if (r1 == 0) goto L63
            java.lang.String r0 = r0.LIZIZ
            java.lang.Integer r0 = r1.ll1(r0)
            int r1 = r11.i2
            if (r0 == 0) goto L63
            int r0 = r0.intValue()
            if (r0 != r1) goto L63
            r1 = 1
        L19:
            java.lang.Object r0 = r11.l0
            X.0h77 r0 = (X.C1195780h77) r0
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel r5 = r0.LJIILIIL
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel r0 = r0.LJIILJJIL
            r3 = 0
            if (r0 == 0) goto L61
            androidx.lifecycle.MutableLiveData<java.lang.String> r0 = r0.d
            if (r0 == 0) goto L61
            java.lang.Object r6 = r0.getValue()
            java.lang.String r6 = (java.lang.String) r6
        L2e:
            int r7 = r11.i2
            java.lang.String r4 = "1"
            if (r1 == 0) goto L5e
            r8 = r4
        L35:
            java.lang.Object r0 = r11.l1
            android.graphics.RectF r0 = (android.graphics.RectF) r0
            java.lang.String r9 = X.C1195720h71.LIZJ(r0)
            java.lang.String r10 = "click_dot"
            X.C1195430h6Y.LIZ(r5, r6, r7, r8, r9, r10)
            java.lang.Object r0 = r11.l0
            X.0h77 r0 = (X.C1195780h77) r0
            com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel r2 = r0.LJIILJJIL
            if (r2 == 0) goto L65
            java.lang.String r0 = "switch_entity"
            r2.j = r0
            int r0 = r11.i2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r11.l0
            X.0h77 r0 = (X.C1195780h77) r0
            java.lang.String r0 = r0.LIZIZ
            r2.ql1(r1, r0)
            goto L65
        L5e:
            java.lang.String r8 = "0"
            goto L35
        L61:
            r6 = r3
            goto L2e
        L63:
            r1 = 0
            goto L19
        L65:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lb1
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto Lbb
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lb1
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto Lbb
            java.lang.String r5 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lb1
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb1
            r2.<init>()     // Catch: java.lang.Exception -> Lb1
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lb1
            r2.append(r0)     // Catch: java.lang.Exception -> Lb1
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lb1
            java.lang.String r0 = r11.toString()     // Catch: java.lang.Exception -> Lb1
            r2.append(r0)     // Catch: java.lang.Exception -> Lb1
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lb1
            if (r12 == 0) goto L9e
            java.lang.Class r0 = r12.getClass()     // Catch: java.lang.Exception -> Lb1
            java.lang.String r3 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lb1
        L9e:
            r2.append(r3)     // Catch: java.lang.Exception -> Lb1
            r2.append(r1)     // Catch: java.lang.Exception -> Lb1
            r2.append(r5)     // Catch: java.lang.Exception -> Lb1
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lb1
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lb1
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lb1
            return
        Lb1:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.sea.vis1.fra.hol.MixBackgroundHolder$drawDots$1$dotViewParent$1$1"
            java.lang.String r0 = "com_ss_android_ugc_aweme_search_visualsearch_fragment_holder_MixBackgroundHolder$drawDots$1$dotViewParent$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r4)
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS15S0201000_26.LIZ$3(Y.ACListenerS15S0201000_26, android.view.View):void");
    }

    public static void LIZ$1(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        String simpleName;
        if (((GuideSearchHeadView.GuideSearchAdapter) aCListenerS15S0201000_26.l0).c.get(aCListenerS15S0201000_26.i2).getSelectable()) {
            ((GuideSearchHeadView) aCListenerS15S0201000_26.l1).LJIIJJI(((GuideSearchHeadView.GuideSearchAdapter) aCListenerS15S0201000_26.l0).c.get(aCListenerS15S0201000_26.i2), aCListenerS15S0201000_26.i2, ((GuideSearchHeadView.GuideSearchAdapter) aCListenerS15S0201000_26.l0).e);
            GuideSearchHeadView.GuideSearchAdapter guideSearchAdapter = (GuideSearchHeadView.GuideSearchAdapter) aCListenerS15S0201000_26.l0;
            List<GuideSearchWord> list = guideSearchAdapter.c;
            int i = aCListenerS15S0201000_26.i2;
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                GuideSearchWord guideSearchWord = (GuideSearchWord) obj;
                if (guideSearchWord.getSelected() && i2 != i) {
                    guideSearchWord.setSelected(false);
                    guideSearchAdapter.notifyItemChanged(i2);
                } else if (i2 == i) {
                    guideSearchWord.setSelected(true);
                    guideSearchAdapter.notifyItemChanged(i2);
                }
                i2 = i3;
            }
            GuideSearchHeadView.GuideSearchAdapter guideSearchAdapter2 = (GuideSearchHeadView.GuideSearchAdapter) aCListenerS15S0201000_26.l0;
            Intrinsics.checkNotNull(view);
            guideSearchAdapter2.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            GuideSearchHeadView.this.LJIILJJIL((int) ((view.getX() + (view.getWidth() * 0.5f)) - (GuideSearchHeadView.this.getListView().getWidth() * 0.5f)), 0);
            ((GuideSearchHeadView) aCListenerS15S0201000_26.l1).LJI(((GuideSearchHeadView.GuideSearchAdapter) aCListenerS15S0201000_26.l0).c.get(aCListenerS15S0201000_26.i2), ((GuideSearchHeadView.GuideSearchAdapter) aCListenerS15S0201000_26.l0).e);
            ISearchBusinessService.LIZ.getClass();
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ != null) {
                iSearchBusinessServiceLIZIZ.LJJIL();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0201000_26.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.w.GuideSearchHeadView$GuideSearchAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_discover_widget_GuideSearchHeadView$GuideSearchAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        SearchResultParam searchResultParamI0;
        String logText;
        String dataId;
        String componentType;
        String filterOptionRank;
        String searchType;
        String enterFrom;
        String keyword;
        Object obj;
        ItemMobParam itemMobParam;
        HashMap<Class<?>, Object> map;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        InterfaceC1185820gr3 interfaceC1185820gr3 = (InterfaceC1185820gr3) aCListenerS15S0201000_26.l0;
        String simpleName = null;
        if (interfaceC1185820gr3 != null) {
            interfaceC1185820gr3.LIZ(aCListenerS15S0201000_26.i2);
            C1185840gr5 c1185840gr5 = (C1185840gr5) aCListenerS15S0201000_26.l1;
            FilterViewModel filterViewModel = c1185840gr5.g;
            if (filterViewModel != null && (interfaceC1186810gse3 = filterViewModel.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null) {
                searchResultParamI0 = mob3.i0();
            } else {
                searchResultParamI0 = null;
            }
            ChooseSearchFilterMobEvent chooseSearchFilterMobEvent = new ChooseSearchFilterMobEvent();
            RenderItem renderItem = c1185840gr5.e;
            if (renderItem != null && (businessItem = renderItem.getBusinessItem()) != null) {
                logText = businessItem.getLogText();
            } else {
                logText = null;
            }
            chooseSearchFilterMobEvent.LJJI("filter_option", logText);
            RenderItem renderItem2 = c1185840gr5.e;
            if (renderItem2 != null) {
                dataId = renderItem2.getDataId();
            } else {
                dataId = null;
            }
            chooseSearchFilterMobEvent.LJJI("filter_option_id", dataId);
            RenderItem renderItem3 = c1185840gr5.e;
            if (renderItem3 != null) {
                componentType = renderItem3.getComponentType();
            } else {
                componentType = null;
            }
            chooseSearchFilterMobEvent.LJJI("filter_option_type", componentType);
            RenderItem renderItem4 = c1185840gr5.e;
            if (renderItem4 != null) {
                filterOptionRank = renderItem4.getFilterOptionRank();
            } else {
                filterOptionRank = null;
            }
            chooseSearchFilterMobEvent.LJJI("filter_option_rank", filterOptionRank);
            FilterViewModel filterViewModel2 = c1185840gr5.g;
            if (filterViewModel2 != null && (interfaceC1186810gse2 = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                searchType = mob2.getSearchType();
            } else {
                searchType = null;
            }
            chooseSearchFilterMobEvent.LJLIIIL(searchType);
            FilterViewModel filterViewModel3 = c1185840gr5.g;
            if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                enterFrom = mob.getEnterFrom();
            } else {
                enterFrom = null;
            }
            chooseSearchFilterMobEvent.LJJIJIIJI(enterFrom);
            if (searchResultParamI0 != null) {
                keyword = searchResultParamI0.getKeyword();
            } else {
                keyword = null;
            }
            chooseSearchFilterMobEvent.LJJZ(keyword);
            FilterViewModel filterViewModel4 = c1185840gr5.g;
            if (filterViewModel4 != null && (map = filterViewModel4.o) != null) {
                obj = map.get(ItemMobParam.class);
            } else {
                obj = null;
            }
            if (!(obj instanceof ItemMobParam) || (itemMobParam = (ItemMobParam) obj) == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            chooseSearchFilterMobEvent.LJJLL(itemMobParam.LJIIL);
            chooseSearchFilterMobEvent.LJJI("is_sidebar_guide", ProfileManager.VERSION);
            chooseSearchFilterMobEvent.post();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0201000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.FilterBroadLeftListViewHoder$click$1", "com_ss_android_ugc_aweme_search_filter_component_FilterBroadLeftListViewHoder$click$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS15S0201000_26 aCListenerS15S0201000_26, View view) {
        InterfaceC1188230guw mob;
        String str;
        String strLIZ;
        String type;
        String strW0;
        String strW02;
        int size;
        RenderItem renderItemLIZ;
        List<RenderItem> childrenComponent;
        List<RenderItem> listSubList;
        CommonSingleLineTextComponent commonSingleLineTextComponent;
        List<RenderItem> childrenComponent2;
        BusinessItem businessItem;
        RenderItem.FilterLogParams filterLogParams;
        InterfaceC1186810gse interfaceC1186810gse;
        C1187220gtJ c1187220gtJ = (C1187220gtJ) aCListenerS15S0201000_26.l0;
        boolean z = !c1187220gtJ.k;
        c1187220gtJ.k = z;
        FilterViewModel filterViewModel = c1187220gtJ.b;
        String simpleName = null;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            mob = interfaceC1186810gse.getMob();
        } else {
            mob = null;
        }
        FilterFoldClickMobEvent filterFoldClickMobEvent = new FilterFoldClickMobEvent();
        if (z) {
            str = "extend";
        } else {
            str = "fold";
        }
        filterFoldClickMobEvent.LJJI("click_type", str);
        RenderItem renderItemLIZ2 = c1187220gtJ.LIZ();
        if (renderItemLIZ2 != null && (filterLogParams = renderItemLIZ2.getFilterLogParams()) != null) {
            strLIZ = filterLogParams.LIZ();
        } else {
            strLIZ = null;
        }
        filterFoldClickMobEvent.LJJI("filter_option", strLIZ);
        RenderItem renderItemLIZ3 = c1187220gtJ.LIZ();
        if (renderItemLIZ3 != null && (businessItem = renderItemLIZ3.getBusinessItem()) != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        filterFoldClickMobEvent.LJJI("filter_type", type);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        filterFoldClickMobEvent.LJJLL(strW0);
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        filterFoldClickMobEvent.LJJLIIIJ(strW02);
        filterFoldClickMobEvent.post();
        ((C1187220gtJ) aCListenerS15S0201000_26.l0).LJJIJL();
        C1187220gtJ c1187220gtJ2 = (C1187220gtJ) aCListenerS15S0201000_26.l0;
        int i = ((Ref.IntRef) aCListenerS15S0201000_26.l1).element;
        RenderItem renderItemLIZ4 = c1187220gtJ2.LIZ();
        if (renderItemLIZ4 != null && (childrenComponent2 = renderItemLIZ4.getChildrenComponent()) != null) {
            size = childrenComponent2.size();
        } else {
            size = 0;
        }
        if (size >= i && (renderItemLIZ = c1187220gtJ2.LIZ()) != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (listSubList = childrenComponent.subList(i, size)) != null) {
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                BaseSelectItemView renderView = ((RenderItem) it.next()).getRenderView();
                if ((renderView instanceof CommonSingleLineTextComponent) && (commonSingleLineTextComponent = (CommonSingleLineTextComponent) renderView) != null) {
                    commonSingleLineTextComponent.f = false;
                }
            }
        }
        C1187220gtJ c1187220gtJ3 = (C1187220gtJ) aCListenerS15S0201000_26.l0;
        c1187220gtJ3.LJJIJIIJIL(((Ref.IntRef) aCListenerS15S0201000_26.l1).element, aCListenerS15S0201000_26.i2, c1187220gtJ3.k);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS15S0201000_26.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.CommonDropdownComponent$bind$1", "com_ss_android_ugc_aweme_search_filter_component_board_CommonDropdownComponent$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS15S0201000_26(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
