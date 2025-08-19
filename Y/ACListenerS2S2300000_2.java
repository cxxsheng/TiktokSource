package Y;

import X.C054X;
import X.C0XNL;
import X.C1239004mH;
import X.C13342053x;
import X.C15GI;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.CommentDeleteConfirmDialog;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.chatroom.dsl.view.VideoPlayViewProvider;
import com.bytedance.android.livesdk.chatroom.end.dynamic.SecurityDynamicGenerator;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterCommonDialogPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.TheaterGuidBarConfig;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes23.dex */
public class ACListenerS2S2300000_2 implements View.OnClickListener {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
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
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS2S2300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2300000_2.class.getName());
            LIZ$0(aCListenerS2S2300000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS2S2300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2300000_2.class.getName());
            LIZ$1(aCListenerS2S2300000_2, view);
        }
    }

    public static final void onClick$2(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS2S2300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2300000_2.class.getName());
            LIZ$2(aCListenerS2S2300000_2, view);
        }
    }

    public static final void onClick$3(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS2S2300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2300000_2.class.getName());
            LIZ$3(aCListenerS2S2300000_2, view);
        }
    }

    public static final void onClick$4(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS2S2300000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS2S2300000_2.class.getName());
            LIZ$4(aCListenerS2S2300000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        String simpleName;
        CommentReplyListAdapter commentReplyListAdapter = (CommentReplyListAdapter) aCListenerS2S2300000_2.l2;
        Intrinsics.checkNotNull(view);
        String str = aCListenerS2S2300000_2.s0;
        String str2 = aCListenerS2S2300000_2.s1;
        commentReplyListAdapter.getClass();
        CommentReplyListAdapter.LLLLLLZ(view, str, str2);
        ((CommentDeleteConfirmDialog) aCListenerS2S2300000_2.l3).dismiss();
        ((Dialog) aCListenerS2S2300000_2.l4).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2300000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.ada.CommentReplyListAdapter$optionsClick$1$2$onItemSelected$1", "com_bytedance_android_gamecp_business_comment_adapter_CommentReplyListAdapter$optionsClick$1$2$onItemSelected$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        String simpleName;
        VideoPlayViewProvider videoPlayViewProvider = (VideoPlayViewProvider) aCListenerS2S2300000_2.l2;
        Map map = (Map) aCListenerS2S2300000_2.l3;
        String str = aCListenerS2S2300000_2.s0;
        videoPlayViewProvider.getClass();
        VideoPlayViewProvider.LIZJ(str, "video_enlarge", map);
        Context context = ((C1239004mH) aCListenerS2S2300000_2.l4).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str2 = aCListenerS2S2300000_2.s1;
        if (str2 == null) {
            str2 = "";
        }
        C054X.LIZ(context, str2, aCListenerS2S2300000_2.s0, ((C1239004mH) aCListenerS2S2300000_2.l4).getPosition(), GsonProtectorUtils.toJson(GsonHelper.get(), (Map) aCListenerS2S2300000_2.l3));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2300000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.dsl.v.VideoPlayViewProvider$bindPropData$4", "com_bytedance_android_livesdk_chatroom_dsl_view_VideoPlayViewProvider$bindPropData$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        SecurityDynamicGenerator securityDynamicGenerator = (SecurityDynamicGenerator) aCListenerS2S2300000_2.l2;
        Map map = (Map) aCListenerS2S2300000_2.l3;
        String str = aCListenerS2S2300000_2.s0;
        securityDynamicGenerator.getClass();
        SecurityDynamicGenerator.LJ(str, "video_enlarge", map);
        Context context = ((LiveVideoPreviewView) aCListenerS2S2300000_2.l4).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String str2 = aCListenerS2S2300000_2.s1;
        if (str2 == null) {
            str2 = "";
        }
        String simpleName = null;
        C054X.LIZ(context, str2, null, ((LiveVideoPreviewView) aCListenerS2S2300000_2.l4).getPosition(), null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2300000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.end.dy.SecurityDynamicGenerator$initPlayerView$4", "com_bytedance_android_livesdk_chatroom_end_dynamic_SecurityDynamicGenerator$initPlayerView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$3(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        String simpleName;
        if (!TextUtils.isEmpty(((TheaterGuidBarConfig) aCListenerS2S2300000_2.l2).getSchema())) {
            SmartRouter.buildRoute(((TheaterCommonDialogPresenter) aCListenerS2S2300000_2.l3).getQContext().context(), ((TheaterGuidBarConfig) aCListenerS2S2300000_2.l2).getSchema()).open();
        }
        DialogFragment dialogFragment = (DialogFragment) ((Ref.ObjectRef) aCListenerS2S2300000_2.l4).element;
        if (dialogFragment != null) {
            dialogFragment.dismissAllowingStateLoss();
        }
        TheaterCommonDialogPresenter theaterCommonDialogPresenter = (TheaterCommonDialogPresenter) aCListenerS2S2300000_2.l3;
        String str = aCListenerS2S2300000_2.s0;
        String str2 = aCListenerS2S2300000_2.s1;
        theaterCommonDialogPresenter.getClass();
        TheaterCommonDialogPresenter.LLJLILLLLZIIL(str, str2, "i_got");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2300000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.dy.pre.TheaterCommonDialogPresenter$showCommonDialog$1$1$listener$1", "com_ss_android_ugc_aweme_lvideo_theater_dynamic_presenter_TheaterCommonDialogPresenter$showCommonDialog$1$1$listener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS2S2300000_2 aCListenerS2S2300000_2, View view) {
        Set<Map.Entry> setEntrySet;
        aCListenerS2S2300000_2.getClass();
        final String str = aCListenerS2S2300000_2.s0;
        final String str2 = aCListenerS2S2300000_2.s1;
        final Map map = (Map) aCListenerS2S2300000_2.l2;
        C15GI.LJ(str, new C13342053x() { // from class: X.053w
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionGranted() {
                Set<Map.Entry<String, Object>> setEntrySet2;
                String enterFrom = str;
                String guideType = str2;
                Map<String, Object> map2 = map;
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(guideType, "guideType");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("enter_from", enterFrom);
                    jSONObject.put("guide_type", guideType);
                    jSONObject.put("event_type", "open");
                    jSONObject.put("notify_type", "default");
                    if (map2 != null && (setEntrySet2 = map2.entrySet()) != null) {
                        Iterator<T> it = setEntrySet2.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            jSONObject.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportOpenPermissionEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.ReportUtils", "reportOpenPermissionEvent", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        });
        String enterFrom = aCListenerS2S2300000_2.s0;
        String guideType = aCListenerS2S2300000_2.s1;
        Map map2 = (Map) aCListenerS2S2300000_2.l2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(guideType, "guideType");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("guide_type", guideType);
            jSONObject.put("event_type", "click");
            jSONObject.put("notify_type", "default");
            if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                for (Map.Entry entry : setEntrySet) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("out_app_notify_guide", jSONObject, "com.ss.android.ugc.push.permission_dialog.ReportUtils", "com.ss.android.ugc.push.permission_dialog.ReportUtils", "reportClickDialogEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.ReportUtils", "reportClickDialogEvent", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ((Function1) aCListenerS2S2300000_2.l3).invoke(Boolean.TRUE);
        DuxPopupNotice popupNoticeDelegate = ((DuxPopupNotice.Builder) aCListenerS2S2300000_2.l4).getPopupNoticeDelegate();
        String simpleName = null;
        if (popupNoticeDelegate != null) {
            popupNoticeDelegate.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS2S2300000_2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.notice_bar.PushPermissionNoticeHelper$showPushPermissionBar$1$4$1", "com_ss_android_ugc_awemepushlib_notice_bar_PushPermissionNoticeHelper$showPushPermissionBar$1$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS2S2300000_2(Object obj, String str, String str2, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj2;
        this.l4 = obj3;
    }
}
