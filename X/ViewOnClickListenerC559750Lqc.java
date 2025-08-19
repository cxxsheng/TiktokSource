package X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.DiaryStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Lqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC559750Lqc extends AbstractC550300LbN implements View.OnClickListener {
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
        TrackerAttributionWrapper.mobClickHelperOnEventV3("diary_concept_item_publish_show", LJJII(), "com.ss.android.ugc.aweme.videodiary.VideoDiaryBottomView", "com.ss.android.ugc.aweme.videodiary.VideoDiaryBottomView", "onShow", "()V", "0");
    }

    public final JSONObject LJJII() {
        String groupIdForMob;
        String authorUid;
        Long lValueOf;
        String aid;
        String enterFrom;
        Integer numValueOf;
        DiaryStruct diaryStruct;
        DiaryStruct diaryStruct2;
        Music music;
        AnchorInfo anchorInfo;
        String id;
        C1289540jYL c1289540jYL = new C1289540jYL();
        Aweme aweme = this.a;
        String str = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        c1289540jYL.LIZIZ("group_id", groupIdForMob);
        Aweme aweme2 = this.a;
        String str2 = null;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        c1289540jYL.LIZIZ("author_id", authorUid);
        c1289540jYL.LIZIZ("enter_method", "");
        Aweme aweme3 = this.a;
        if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null && (id = anchorInfo.getId()) != null) {
            str = id;
        }
        c1289540jYL.LIZIZ("prop_id", str);
        Aweme aweme4 = this.a;
        if (aweme4 != null && (music = aweme4.getMusic()) != null) {
            lValueOf = Long.valueOf(music.getId());
        } else {
            lValueOf = null;
        }
        c1289540jYL.LIZ(lValueOf, "music_id");
        Aweme aweme5 = this.a;
        if (aweme5 != null) {
            aid = aweme5.getAid();
        } else {
            aid = null;
        }
        c1289540jYL.LIZIZ("item_id", aid);
        FeedParam feedParam = this.o;
        if (feedParam != null) {
            enterFrom = feedParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c1289540jYL.LIZIZ("enter_from", enterFrom);
        Aweme aweme6 = this.a;
        if (aweme6 != null && (diaryStruct2 = aweme6.videoDiaryInfo) != null) {
            numValueOf = Integer.valueOf(diaryStruct2.id);
        } else {
            numValueOf = null;
        }
        c1289540jYL.LIZ(numValueOf, "concept_id");
        Aweme aweme7 = this.a;
        if (aweme7 != null && (diaryStruct = aweme7.videoDiaryInfo) != null) {
            str2 = diaryStruct.name;
        }
        c1289540jYL.LIZIZ("concept_name", str2);
        return c1289540jYL.LIZJ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIFFI(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC559750Lqc.class.getName());
            LJJIFFI(this, view);
        }
    }

    @Override // X.AbstractC550510Lbi
    public final void LJFF(VideoItemParams videoItemParams) {
        UrlModel urlModel;
        DiaryStruct diaryStruct;
        DiaryStruct diaryStruct2;
        LJI(videoItemParams);
        RemoteImageView remoteImageView = this.q;
        String str = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("icon");
            remoteImageView = null;
        }
        Aweme aweme = this.a;
        if (aweme != null && (diaryStruct2 = aweme.videoDiaryInfo) != null) {
            urlModel = diaryStruct2.icon;
        } else {
            urlModel = null;
        }
        FrescoHelper.LJIIJJI(urlModel, remoteImageView);
        TextView textView = this.r;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
            textView = null;
        }
        Aweme aweme2 = this.a;
        if (aweme2 != null && (diaryStruct = aweme2.videoDiaryInfo) != null) {
            str = diaryStruct.name;
        }
        textView.setText(str);
    }

    @Override // X.AbstractC550510Lbi
    public final void LJII(View view) {
        if (view == null) {
            return;
        }
        this.k = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fzt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fzr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.r = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fzs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC559750Lqc(View view, InterfaceC550250LbI managerContext) {
        super(view, managerContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
    }

    public static void LJJIFFI(ViewOnClickListenerC559750Lqc viewOnClickListenerC559750Lqc, View view) {
        Intent intent;
        String enterFrom;
        FragmentActivity activity;
        TrackerAttributionWrapper.mobClickHelperOnEventV3("diary_concept_item_publish_click", viewOnClickListenerC559750Lqc.LJJII(), "com.ss.android.ugc.aweme.videodiary.VideoDiaryBottomView", "com.ss.android.ugc.aweme.videodiary.VideoDiaryBottomView", "com_ss_android_ugc_aweme_videodiary_VideoDiaryBottomView__onClick$___twin___", "(Landroid/view/View;)V", "0");
        Context context = UGFileUtilsKt.getContext();
        Aweme aweme = viewOnClickListenerC559750Lqc.a;
        Fragment fragment = viewOnClickListenerC559750Lqc.i.getFragment();
        String simpleName = null;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            intent = activity.getIntent();
        } else {
            intent = null;
        }
        FeedParam feedParam = viewOnClickListenerC559750Lqc.o;
        if (feedParam != null) {
            enterFrom = feedParam.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1339220kqT.LIZ(context, "aweme://studio/create?type=multi&shoot_way=diary_lite&bottom_tab_only_show=split_combine,quick_combine", aweme, intent, enterFrom);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC559750Lqc.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.videodiary.VideoDiaryBottomView", "com_ss_android_ugc_aweme_videodiary_VideoDiaryBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
