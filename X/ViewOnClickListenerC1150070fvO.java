package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.ShootParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.EffectGuideStruct;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1150070fvO extends AbstractC550300LbN implements View.OnClickListener {
    public RemoteImageView q;
    public TextView r;

    @Override // X.AbstractC550510Lbi
    public final void LJIIIIZZ(C1318760kJT c1318760kJT) {
    }

    @Override // X.AbstractC550510Lbi
    public final void LJIIIZ() {
    }

    @Override // X.AbstractC550300LbN
    public final void onShow() {
        String id;
        String title;
        String aid;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.a;
        String str = "";
        if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (id = anchorInfo2.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("prop_id", id);
        Aweme aweme2 = this.a;
        if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null || (title = anchorInfo.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("guide_content", title);
        eventMapBuilderNewBuilder.appendParam("enter_from", "creation_new_challenge_task_page");
        Aweme aweme3 = this.a;
        if (aweme3 != null && (aid = aweme3.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_task_bottom_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newstickerchallenge.NewStickerChallengeBottomView", "com.ss.android.ugc.aweme.newstickerchallenge.NewStickerChallengeBottomView", "reportPropTaskBottomBarShowEvent", "()V", "0");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIFFI(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1150070fvO.class.getName());
            LJJIFFI(this, view);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        UrlModel urlModel;
        String title;
        AnchorInfo anchorInfo;
        EffectGuideStruct effectGuide;
        LJI(videoItemParams);
        RemoteImageView remoteImageView = this.q;
        Aweme aweme = this.a;
        if (aweme != null && (effectGuide = aweme.getEffectGuide()) != null) {
            urlModel = effectGuide.icon;
        } else {
            urlModel = null;
        }
        FrescoHelper.LJIIJJI(urlModel, remoteImageView);
        TextView textView = this.r;
        if (textView != null) {
            Aweme aweme2 = this.a;
            if (aweme2 == null || (anchorInfo = aweme2.getAnchorInfo()) == null || (title = anchorInfo.getTitle()) == null) {
                title = "";
            }
            textView.setText(title);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        if (view == null) {
            return;
        }
        this.k = view;
        this.q = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fza);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fy__res_0x7f0a2aab);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fy__res_0x7f0a2aac);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1150070fvO(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }

    public static void LJJIFFI(ViewOnClickListenerC1150070fvO viewOnClickListenerC1150070fvO, View view) {
        String id;
        String taskId;
        String taskName;
        String taskKey;
        String activityMobJson;
        Context context;
        String id2;
        String title;
        String aid;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        String shootWay;
        AnchorInfo anchorInfo3;
        Aweme aweme = viewOnClickListenerC1150070fvO.a;
        String str = "";
        if (aweme == null || (anchorInfo3 = aweme.getAnchorInfo()) == null || (id = anchorInfo3.getId()) == null) {
            id = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://studio/create?sticker_id=");
        sb.append(id);
        sb.append("&group_id=");
        sb.append(CurPlayVideoRecord.INSTANCE.getVideoId());
        sb.append("&from_group_id=");
        sb.append(C1289670jYY.LIZJ());
        String strRelease = StringBuilderCache.release(sb);
        ShootParam shootParam = viewOnClickListenerC1150070fvO.i.LJJIL().getShootParam();
        String enterFrom = viewOnClickListenerC1150070fvO.i.LJJIL().getEnterFrom();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append("&task_id=");
        if (shootParam == null || (taskId = shootParam.getTaskId()) == null) {
            taskId = "120006";
        }
        sb2.append(taskId);
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease2);
        sb3.append("&task_name=");
        if (shootParam == null || (taskName = shootParam.getTaskName()) == null) {
            taskName = "%E6%96%B0%E9%81%93%E5%85%B7%E6%8C%91%E6%88%98%E6%8A%95%E7%A8%BF%E4%BB%BB%E5%8A%A1";
        }
        sb3.append(taskName);
        String strRelease3 = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease3);
        sb4.append("&task_key=");
        String str2 = "creation_new_challenge_task";
        if (shootParam == null || (taskKey = shootParam.getTaskKey()) == null) {
            taskKey = "creation_new_challenge_task";
        }
        sb4.append(taskKey);
        String strRelease4 = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease4);
        sb5.append("&activity_mob_json=");
        if (shootParam == null || (activityMobJson = shootParam.getActivityMobJson()) == null) {
            activityMobJson = "{\"task_id\":\"120006\",\"task_name\":\"%E6%96%B0%E9%81%93%E5%85%B7%E6%8C%91%E6%88%98%E6%8A%95%E7%A8%BF%E4%BB%BB%E5%8A%A1\",\"shoot_enter_from\":\"creation_new_challenge_task_prop_video_detail\"}";
        }
        sb5.append(activityMobJson);
        String strRelease5 = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(strRelease5);
        sb6.append("&shoot_way=");
        if (shootParam != null && (shootWay = shootParam.getShootWay()) != null) {
            str2 = shootWay;
        }
        sb6.append(str2);
        String strRelease6 = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(strRelease6);
        sb7.append("&enter_from=");
        if (enterFrom == null) {
            enterFrom = "creation_new_challenge_task_prop_video_detail";
        }
        sb7.append(enterFrom);
        String strRelease7 = StringBuilderCache.release(sb7);
        String simpleName = null;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme2 = viewOnClickListenerC1150070fvO.a;
        if (aweme2 == null || (anchorInfo2 = aweme2.getAnchorInfo()) == null || (id2 = anchorInfo2.getId()) == null) {
            id2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("prop_id", id2);
        Aweme aweme3 = viewOnClickListenerC1150070fvO.a;
        if (aweme3 == null || (anchorInfo = aweme3.getAnchorInfo()) == null || (title = anchorInfo.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("guide_content", title);
        eventMapBuilderNewBuilder.appendParam("enter_from", "creation_new_challenge_task_page");
        Aweme aweme4 = viewOnClickListenerC1150070fvO.a;
        if (aweme4 != null && (aid = aweme4.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("item_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("prop_task_bottom_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.newstickerchallenge.NewStickerChallengeBottomView", "com.ss.android.ugc.aweme.newstickerchallenge.NewStickerChallengeBottomView", "reportPropTaskBottomBarClickEvent", "()V", "0");
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("click button, context = ");
        sb8.append(context);
        sb8.append(", sticker id = ");
        sb8.append(id);
        ALog.i("NewStickerChallengeBottomView", StringBuilderCache.release(sb8));
        SmartRouter.buildRoute(context, strRelease7).open();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb9 = new StringBuilder();
                sb9.append(System.currentTimeMillis());
                sb9.append(",2,");
                sb9.append(viewOnClickListenerC1150070fvO.toString());
                sb9.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb9.append(simpleName);
                sb9.append(',');
                sb9.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb9.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.newstickerchallenge.NewStickerChallengeBottomView", "com_ss_android_ugc_aweme_newstickerchallenge_NewStickerChallengeBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
