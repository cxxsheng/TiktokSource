package Y;

import X.C050A;
import X.C09L7;
import X.C0XNL;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideApi;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.snackbar_control.NoticeBiz;
import com.ss.android.ugc.exview.AIPortraitView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class ACListenerS2S2400000_2 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S2400000_2 aCListenerS2S2400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S2400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2400000_2.class.getName());
            LIZ$0(aCListenerS2S2400000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS2S2400000_2 aCListenerS2S2400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S2400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2400000_2.class.getName());
            LIZ$1(aCListenerS2S2400000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS2S2400000_2 aCListenerS2S2400000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S2400000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2400000_2.class.getName());
            LIZ$2(aCListenerS2S2400000_2, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$0(ACListenerS2S2400000_2 aCListenerS2S2400000_2, View view) {
        boolean zLJJLJ;
        String simpleName;
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS2S2400000_2.l2).element;
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        C09L7 c09l7 = C09L7.LIZ;
        FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS2S2400000_2.l3;
        TheaterGuideApi.Response response = (TheaterGuideApi.Response) aCListenerS2S2400000_2.l4;
        if (response != null) {
            zLJJLJ = response.LJJLJ();
        } else {
            zLJJLJ = false;
        }
        String str = aCListenerS2S2400000_2.s0;
        String str2 = aCListenerS2S2400000_2.s1;
        c09l7.getClass();
        C09L7.LIZJ(fragmentActivity, str, zLJJLJ, str2);
        FragmentActivity fragmentActivity2 = (FragmentActivity) aCListenerS2S2400000_2.l3;
        DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
        DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivity2, new NoticeBiz() { // from class: X.19DS
        });
        builder.setLeftTitle("“放映厅”已添加至“我”的页面");
        builder.setLeftTextAttrs(AFLambdaS354S0000000_2.get$arr$(148));
        builder.setRightIconAttrs(AFLambdaS354S0000000_2.get$arr$(149));
        builder.setRightTextAttrs(new ALambdaS886S0100000_2(builder, 290));
        builder.setUseButtonStyleAtEnd(true);
        builder.build().show();
        ((C050A) aCListenerS2S2400000_2.l5).LIZ();
        String str3 = aCListenerS2S2400000_2.s0;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("previous_page", str3);
        eventMapBuilderNewBuilder.appendParam("enter_from", "lvideo_page");
        eventMapBuilderNewBuilder.appendParam("button_name", "add_lvideo_homepage");
        eventMapBuilderNewBuilder.appendParam("section", "button");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_button_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent", "com.ss.android.ugc.aweme.lvideo.theater.guide.TheaterGuideComponent$showSpecificAddDialog$view$1$listener$1", "com_ss_android_ugc_aweme_lvideo_theater_guide_TheaterGuideComponent$showSpecificAddDialog$view$1$listener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.gu.TheaterGuideComponent$showSpecificAddDialog$view$1$listener$1", "com_ss_android_ugc_aweme_lvideo_theater_guide_TheaterGuideComponent$showSpecificAddDialog$view$1$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S2400000_2 aCListenerS2S2400000_2, View view) {
        Set<Map.Entry> setEntrySet;
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS2S2400000_2.l2).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        String enterFrom = aCListenerS2S2400000_2.s0;
        String guideType = aCListenerS2S2400000_2.s1;
        Map map = (Map) aCListenerS2S2400000_2.l3;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("guide_type", guideType);
            jSONObject.put("event_type", "close");
            jSONObject.put("notify_type", "default");
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportCloseDialogEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.ReportUtils", "reportCloseDialogEvent", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ((Function1) aCListenerS2S2400000_2.l4).invoke(Boolean.FALSE);
        Runnable runnable = (Runnable) aCListenerS2S2400000_2.l5;
        if (runnable != null) {
            runnable.run();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.notice_bar.PushPermissionNoticeHelper$showPushPermissionBar$1$5$1", "com_ss_android_ugc_awemepushlib_notice_bar_PushPermissionNoticeHelper$showPushPermissionBar$1$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S2400000_2 aCListenerS2S2400000_2, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS2S2400000_2.l2)) {
            Function0 function0 = (Function0) aCListenerS2S2400000_2.l3;
            if (function0 != null) {
                function0.invoke();
            }
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((AIPortraitView) aCListenerS2S2400000_2.l4).getContext(), "//tools/ai_creation/portrait");
            smartRouteBuildRoute.withParam("enter_from", aCListenerS2S2400000_2.s0);
            smartRouteBuildRoute.withParam("enter_method", aCListenerS2S2400000_2.s1);
            Map map = (Map) aCListenerS2S2400000_2.l5;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    smartRouteBuildRoute.withParam((String) entry.getKey(), (Parcelable) entry.getValue());
                }
            }
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2400000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.exv.AIPortraitView$updateContent$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_exview_AIPortraitView$updateContent$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S2400000_2(Object obj, Object obj2, Object obj3, String str, String str2, Object obj4, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l3 = obj2;
        this.l4 = obj3;
        this.s0 = str;
        this.s1 = str2;
        this.l5 = obj4;
    }
}
