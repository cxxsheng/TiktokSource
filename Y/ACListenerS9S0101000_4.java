package Y;

import X.C08OC;
import X.C08QN;
import X.C08RK;
import X.C08Y2;
import X.C0XNL;
import X.C1039670d3K;
import X.C1201910hH0;
import X.C1360610lOy;
import X.C1435630nLy;
import X.C1864380yVV;
import X.C1883160yzn;
import X.C2252208lJ;
import X.C330880CrL;
import X.C644350P9a;
import X.C678860QdF;
import X.InterfaceC2163808Sz;
import X.ViewOnClickListenerC1040410d4W;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.feed.LiveDrawerPagerSlidingTabStrip;
import com.bytedance.android.livesdk.widget.LivePagerSlidingTabStrip;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp.anchor.adapter.ElementAdapter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.impl.UIKitEventMonitorHelper;
import com.ss.android.ugc.aweme.sticker.view.internal.search.SearchPropMobEvent;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.push.permission_dialog.optionalview.PushGuideAdapter;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class ACListenerS9S0101000_4 implements View.OnClickListener {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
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
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$0(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$1(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$1(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$10(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$10(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$11(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$11(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$12(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ElementAdapter elementAdapter = (ElementAdapter) aCListenerS9S0101000_4.l0;
        int i = aCListenerS9S0101000_4.i1;
        if (elementAdapter.b != null) {
            elementAdapter.b.eH(((ArrayList) elementAdapter.a).get(i));
        }
    }

    public static final void onClick$13(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$12(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$2(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$2(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$3(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$3(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$4(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$4(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$5(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$5(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$6(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$6(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$7(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$7(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$8(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$8(aCListenerS9S0101000_4, view);
        }
    }

    public static final void onClick$9(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS9S0101000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS9S0101000_4.class.getName());
            LIZ$9(aCListenerS9S0101000_4, view);
        }
    }

    public static void LIZ$0(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) throws Resources.NotFoundException {
        String simpleName;
        C08Y2 c08y2 = ((LiveDrawerPagerSlidingTabStrip) aCListenerS9S0101000_4.l0).H;
        if (c08y2 != null) {
            c08y2.LIZ(aCListenerS9S0101000_4.i1);
        }
        ((LiveDrawerPagerSlidingTabStrip) aCListenerS9S0101000_4.l0).f.setCurrentItem(aCListenerS9S0101000_4.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.LiveDrawerPagerSlidingTabStrip$2", "com_bytedance_android_livesdk_feed_LiveDrawerPagerSlidingTabStrip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) throws Resources.NotFoundException {
        String simpleName;
        LivePagerSlidingTabStrip.OnTabClickListener onTabClickListener = ((LivePagerSlidingTabStrip) aCListenerS9S0101000_4.l0).L;
        if (onTabClickListener != null) {
            onTabClickListener.onClick(aCListenerS9S0101000_4.i1);
        }
        ((LivePagerSlidingTabStrip) aCListenerS9S0101000_4.l0).f.setCurrentItem(aCListenerS9S0101000_4.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.w.LivePagerSlidingTabStrip$2", "com_bytedance_android_livesdk_widget_LivePagerSlidingTabStrip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        InterfaceC2163808Sz interfaceC2163808Sz;
        int i = aCListenerS9S0101000_4.i1;
        C1435630nLy c1435630nLy = (C1435630nLy) aCListenerS9S0101000_4.l0;
        if (i != c1435630nLy.e && (interfaceC2163808Sz = c1435630nLy.f) != null && c1435630nLy.g) {
            interfaceC2163808Sz.onItemClick(i);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ada.LiveBeautyTemplateAdapter$onBindViewHolder$1", "com_bytedance_android_live_effect_adapter_LiveBeautyTemplateAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        C678860QdF c678860QdF = (C678860QdF) aCListenerS9S0101000_4.l0;
        c678860QdF.b.LIZ(c678860QdF.c.get(aCListenerS9S0101000_4.i1));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.cho1.pag.lis.ban.BannerAdapter$instantiateItem$4", "com_bytedance_android_live_openplatform_impl_miniappanchor_choose_page_list_banner_BannerAdapter$instantiateItem$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        ((C330880CrL) aCListenerS9S0101000_4.l0).getHeadAbility().tg(aCListenerS9S0101000_4.i1, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.ItemView$onBind$4", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_ItemView$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        C644350P9a c644350P9a = ((ViewOnClickListenerC1040410d4W) aCListenerS9S0101000_4.l0).c;
        Intrinsics.checkNotNull(view);
        C1039670d3K.LJIILL(c644350P9a, view, ((ViewOnClickListenerC1040410d4W) aCListenerS9S0101000_4.l0).d, aCListenerS9S0101000_4.i1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS9S0101000_4.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.CommentViewHolderOldStyle$showImages$2", "com_ss_android_ugc_aweme_comment_adapter_CommentViewHolderOldStyle$showImages$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        int i = aCListenerS9S0101000_4.i1;
        if (i >= 0) {
            C1360610lOy c1360610lOy = (C1360610lOy) aCListenerS9S0101000_4.l0;
            c1360610lOy.a.invoke(c1360610lOy.b.get(i).LIZIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.NewInfiniSubtitleTemplateAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_NewInfiniSubtitleTemplateAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        PushGuideSelection pushGuideSelection;
        PushGuideSelection pushGuideSelection2;
        PushGuideAdapter pushGuideAdapter = (PushGuideAdapter) aCListenerS9S0101000_4.l0;
        int i = aCListenerS9S0101000_4.i1;
        int i2 = pushGuideAdapter.b;
        if (i != i2) {
            pushGuideAdapter.b = i;
            List<PushGuideSelection> list = pushGuideAdapter.a;
            if (list != null && (pushGuideSelection2 = list.get(i)) != null) {
                pushGuideSelection2.setSelected(1);
            }
            List<PushGuideSelection> list2 = pushGuideAdapter.a;
            if (list2 != null && (pushGuideSelection = list2.get(i2)) != null) {
                pushGuideSelection.setSelected(0);
            }
            pushGuideAdapter.notifyDataSetChanged();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.opt8.PushGuideAdapter$onBindViewHolder$1$2", "com_ss_android_ugc_push_permission_dialog_optionalview_PushGuideAdapter$onBindViewHolder$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        long jumpTime;
        VideoAbstractSections videoAbstractSections;
        C2252208lJ c2252208lJ = (C2252208lJ) aCListenerS9S0101000_4.l0;
        Function1<? super Long, Unit> function1 = c2252208lJ.d;
        if (function1 != null) {
            List<VideoAbstractSections> list = c2252208lJ.c;
            if (list != null && (videoAbstractSections = (VideoAbstractSections) CollectionsKt___CollectionsKt.getOrNull(list, aCListenerS9S0101000_4.i1)) != null) {
                jumpTime = videoAbstractSections.getJumpTime();
            } else {
                jumpTime = -1;
            }
            function1.invoke(Long.valueOf(jumpTime));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.SearchVideoAbstractWidget$SectionAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_discover_mixfeed_ui_SearchVideoAbstractWidget$SectionAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
        ImageView imageView;
        ImageView imageView2;
        int i = aCListenerS9S0101000_4.i1;
        C1864380yVV c1864380yVV = (C1864380yVV) aCListenerS9S0101000_4.l0;
        int i2 = c1864380yVV.LJIIL;
        String simpleName = null;
        if (i == i2) {
            C08QN c08qn = c1864380yVV.LJIIJ;
            if (c08qn != null) {
                Intrinsics.checkNotNull(view);
                c08qn.LIZ(view);
            }
        } else {
            LinearLayout linearLayout = c1864380yVV.LIZJ;
            if (linearLayout != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id.jsl)) != null) {
                imageView2.setVisibility(8);
            }
            LinearLayout linearLayout2 = c1864380yVV.LIZJ;
            if (linearLayout2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i)) != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2, R.id.jsl)) != null) {
                imageView.setVisibility(0);
            }
            C1864380yVV c1864380yVV2 = (C1864380yVV) aCListenerS9S0101000_4.l0;
            c1864380yVV2.LJIIL = aCListenerS9S0101000_4.i1;
            C08QN c08qn2 = c1864380yVV2.LJIIJ;
            if (c08qn2 != null) {
                Intrinsics.checkNotNull(view);
                c08qn2.LIZ(view);
            }
        }
        ((C1864380yVV) aCListenerS9S0101000_4.l0).LIZJ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.de.mission.v.WorkBenchSourcePopWindow$initItemView$1$2", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_mission_view_WorkBenchSourcePopWindow$initItemView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$6(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        C08RK c08rk = (C08RK) aCListenerS9S0101000_4.l0;
        c08rk.c = ((C1201910hH0) ((ArrayList) c08rk.b).get(aCListenerS9S0101000_4.i1)).LIZLLL();
        c08rk.notifyDataSetChanged();
        C08RK c08rk2 = (C08RK) aCListenerS9S0101000_4.l0;
        Function1<C1201910hH0, Unit> function1 = c08rk2.a;
        if (function1 != 0) {
            function1.invoke(((ArrayList) c08rk2.b).get(aCListenerS9S0101000_4.i1));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com3.ui.inp.deepthink.DeepThinkModeAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_search_component_ui_input_deepthink_DeepThinkModeAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        int i;
        String simpleName;
        View.OnClickListener onClickListener = ((CreativeStyleProgressBuilder) aCListenerS9S0101000_4.l0).LIZ.LJII;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        C1883160yzn c1883160yzn = ((CreativeStyleProgressBuilder) aCListenerS9S0101000_4.l0).LIZ;
        int i2 = c1883160yzn.LJIIL;
        String str = c1883160yzn.LIZJ;
        if (c1883160yzn.LIZIZ) {
            i = 2;
        } else {
            i = 1;
        }
        UIKitEventMonitorHelper.LIZIZ(6, i2, i, aCListenerS9S0101000_4.i1, str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uik.im.CreativeStyleProgressServiceImpl$createProgress$progressDialog$1$4", "com_ss_android_ugc_aweme_shortvideo_uikit_impl_CreativeStyleProgressServiceImpl$createProgress$progressDialog$1$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS9S0101000_4 aCListenerS9S0101000_4, View view) {
        String simpleName;
        C08OC c08oc = (C08OC) aCListenerS9S0101000_4.l0;
        c08oc.a.setValue(((Pair) ((ArrayList) c08oc.e).get(aCListenerS9S0101000_4.i1)).getFirst());
        ((C08OC) aCListenerS9S0101000_4.l0).b.setValue(new SearchPropMobEvent.GuessTagTrendingWordsClick(String.valueOf(aCListenerS9S0101000_4.i1 + 1), (String) ((Pair) ((ArrayList) ((C08OC) aCListenerS9S0101000_4.l0).e).get(aCListenerS9S0101000_4.i1)).getFirst(), ((C08OC) aCListenerS9S0101000_4.l0).d.invoke(), ((Number) ((Pair) ((ArrayList) ((C08OC) aCListenerS9S0101000_4.l0).e).get(aCListenerS9S0101000_4.i1)).getSecond()).longValue(), ((C08OC) aCListenerS9S0101000_4.l0).f));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS9S0101000_4.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.v.in.sea.SearchGuessTagAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_sticker_view_internal_search_SearchGuessTagAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS9S0101000_4(int i, Object obj, int i2) {
        this.$t = i2;
        this.i1 = i;
        this.l0 = obj;
    }
}
