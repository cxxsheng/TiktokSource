package Y;

import X.C0XNL;
import X.C1209290hSu;
import X.C1209390hT4;
import X.C1213670hZy;
import X.C1213700ha1;
import X.C1213710ha2;
import X.C962930b3Y;
import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.screenshot_panel.popup_item.base.ScreenshotPopupItemModel;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelEditor;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionHorizontalWidget;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionTitleClickEvent;
import com.ss.android.ugc.aweme.search.visualsearch.searchvtag.SearchVTagInfo;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public class ACListenerS1S2500000_26 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS1S2500000_26 aCListenerS1S2500000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S2500000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S2500000_26.class.getName());
            LIZ$0(aCListenerS1S2500000_26, view);
        }
    }

    public static final void onClick$1(ACListenerS1S2500000_26 aCListenerS1S2500000_26, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS1S2500000_26, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S2500000_26.class.getName());
            LIZ$1(aCListenerS1S2500000_26, view);
        }
    }

    public static void LIZ$1(ACListenerS1S2500000_26 aCListenerS1S2500000_26, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S2500000_26.l2)) {
            DecisionTitleClickEvent decisionTitleClickEvent = new DecisionTitleClickEvent();
            decisionTitleClickEvent.LJLJL("users_mentioned");
            decisionTitleClickEvent.LJJI("button_type", "click_words");
            Intrinsics.checkNotNull(decisionTitleClickEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionTitleMobEvent");
            DecisionHorizontalWidget.LIZ(decisionTitleClickEvent, (DecisionHorizontalWidget) aCListenerS1S2500000_26.l3, aCListenerS1S2500000_26.s1, (C1209290hSu) aCListenerS1S2500000_26.l6, (C1209390hT4) aCListenerS1S2500000_26.l5, aCListenerS1S2500000_26.s0);
            decisionTitleClickEvent.post();
            DecisionHorizontalWidget decisionHorizontalWidget = (DecisionHorizontalWidget) aCListenerS1S2500000_26.l3;
            String strLIZIZ = ((C962930b3Y) aCListenerS1S2500000_26.l4).LIZIZ();
            String strLJ = ((C1209390hT4) aCListenerS1S2500000_26.l5).LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            C1209290hSu c1209290hSu = (C1209290hSu) aCListenerS1S2500000_26.l6;
            String str = aCListenerS1S2500000_26.s0;
            if (str == null) {
                str = "";
            }
            decisionHorizontalWidget.LIZJ(strLIZIZ, strLJ, "users_mentioned", c1209290hSu, str);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S2500000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.custome.DecisionHorizontalWidget$bindData$lambda$10$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_search_ai_commonbiz_markdown_custome_DecisionHorizontalWidget$bindData$lambda$10$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS1S2500000_26 aCListenerS1S2500000_26, View view) {
        String aid;
        Integer numValueOf;
        String string;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS1S2500000_26.l2)) {
            ScreenshotPanelTracker screenshotPanelTracker = ScreenshotPanelTracker.INSTANCE;
            ScreenshotPopupItemModel screenshotPopupItemModel = (ScreenshotPopupItemModel) aCListenerS1S2500000_26.l3;
            Aweme aweme = screenshotPopupItemModel.LJ;
            String enterFrom = screenshotPopupItemModel.LIZ.LIZLLL;
            Object obj = ((Ref.ObjectRef) aCListenerS1S2500000_26.l4).element;
            String strLIZ = C1213700ha1.LIZ((C1213710ha2) aCListenerS1S2500000_26.l5);
            Integer num = EcomScreenshotPanelEditor.LIZIZ;
            screenshotPanelTracker.getClass();
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("enter_from", enterFrom);
            String str = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            linkedHashMap.put("group_id", aid);
            linkedHashMap.put("product_id", strLIZ);
            if (obj == null) {
                obj = "";
            }
            linkedHashMap.put("words_content", obj);
            if (num != null && (string = num.toString()) != null) {
                str = string;
            }
            linkedHashMap.put("screen_short_video_frame_time", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_search_screen_short_panel_click", linkedHashMap, "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker", "onEcomSearchScreenShortPanelClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "0");
            if (((Ref.BooleanRef) aCListenerS1S2500000_26.l6).element) {
                ((ScreenshotPopupItemModel) aCListenerS1S2500000_26.l3).LIZLLL(new C1213670hZy(false, aCListenerS1S2500000_26.s0, aCListenerS1S2500000_26.s1, 120));
            } else {
                ScreenshotPopupItemModel screenshotPopupItemModel2 = (ScreenshotPopupItemModel) aCListenerS1S2500000_26.l3;
                String str2 = aCListenerS1S2500000_26.s0;
                String str3 = aCListenerS1S2500000_26.s1;
                C1213710ha2 c1213710ha2 = (C1213710ha2) aCListenerS1S2500000_26.l5;
                Bitmap bitmap = c1213710ha2.LIZIZ;
                SearchVTagInfo searchVTagInfo = c1213710ha2.LIZ;
                Integer num2 = EcomScreenshotPanelEditor.LIZIZ;
                if (num2 != null) {
                    numValueOf = Integer.valueOf(num2.intValue());
                } else {
                    numValueOf = null;
                }
                screenshotPopupItemModel2.LIZLLL(new C1213670hZy(false, str2, str3, true, bitmap, searchVTagInfo, numValueOf));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S2500000_26.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.scr7.ut.EcomScreenshotPanelUtils$observableEcomResult$disposable$1$invoke$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_screenshot_panel_utils_EcomScreenshotPanelUtils$observableEcomResult$disposable$1$invoke$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S2500000_26(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l3 = obj2;
        this.l4 = obj3;
        this.l5 = obj4;
        this.l6 = obj5;
        this.s0 = str;
        this.s1 = str2;
    }
}
