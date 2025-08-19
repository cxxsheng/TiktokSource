package X;

import Y.ACListenerS34S0200000_21;
import Y.ACListenerS40S0200000_28;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MainArchCommon;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemePlayerUIShootOptExperiment;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l4z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1348220l4z extends ListenAwemeBasePresenter {
    public DuxImageView i;
    public DuxTextView j;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void b0() {
        ListenAwemeFragmentVM listenAwemeFragmentVMU = U();
        if (listenAwemeFragmentVMU != null) {
            int iIntValue = ((Number) ListenAwemePlayerUIShootOptExperiment.LIZIZ.getValue()).intValue();
            if (iIntValue != 1 && iIntValue != 2) {
                if (iIntValue != 3 && iIntValue != 4) {
                    return;
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_view_music_show", C20139813kP.LJIIIZ(listenAwemeFragmentVMU, null).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenMusicDetailEntranceShowEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
                return;
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("listen_video_follow_shoot_show", C20139813kP.LJIIIZ(listenAwemeFragmentVMU, null).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "listenShootEntranceShowEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;)V", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1348220l4z(Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public void Z(C20140813kZ c20140813kZ) {
        if (getFragment() == null) {
            return;
        }
        this.i = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n5f);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.n5g);
        int iIntValue = ((Number) ListenAwemePlayerUIShootOptExperiment.LIZIZ.getValue()).intValue();
        if (iIntValue != 1 && iIntValue != 2) {
            if (iIntValue == 3 || iIntValue == 4) {
                DuxImageView duxImageView = this.i;
                if (duxImageView != null) {
                    duxImageView.setImageResource(R.drawable.__res_0x7f082e6e);
                }
                DuxTextView duxTextView = this.j;
                if (duxTextView != null) {
                    duxTextView.setText(R.string.__res_0x7f11510e);
                }
                DuxTextView duxTextView2 = this.j;
                if (duxTextView2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(getQContext().context().getString(R.string.__res_0x7f11510e));
                    sb.append("按钮");
                    duxTextView2.setContentDescription(StringBuilderCache.release(sb));
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS34S0200000_21(this, c20140813kZ, 42));
            }
        } else {
            DuxImageView duxImageView2 = this.i;
            if (duxImageView2 != null) {
                duxImageView2.setImageResource(R.drawable.__res_0x7f082a7f);
            }
            DuxTextView duxTextView3 = this.j;
            if (duxTextView3 != null) {
                duxTextView3.setText(R.string.__res_0x7f11510f);
            }
            DuxTextView duxTextView4 = this.j;
            if (duxTextView4 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(getQContext().context().getString(R.string.__res_0x7f11510f));
                sb2.append("按钮");
                duxTextView4.setContentDescription(StringBuilderCache.release(sb2));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS40S0200000_28(this, c20140813kZ, 13));
        }
        if (c20140813kZ != null) {
            c20140813kZ.getAweme();
        }
    }

    public final void d0(Aweme aweme) {
        String reason;
        if (aweme != null) {
            C1347550l3u c1347550l3u = C1347550l3u.LIZ;
            FragmentActivity fragmentActivityT = T();
            c1347550l3u.getClass();
            if (C1347550l3u.LIZLLL(fragmentActivityT, aweme, false) != MusicCoverUnavailableReason.SERVER_POLITICAL_REVIEW_OFFLINE) {
                Music music = aweme.getMusic();
                if (music != null) {
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("music_id", music.getId());
                    eventMapBuilderNewBuilder.appendParam("enter_from", "listen_video_page");
                    eventMapBuilderNewBuilder.appendParam("process_id", string);
                    eventMapBuilderNewBuilder.appendParam("enter_method", "listen_video");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeShootPresenter", "com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeShootPresenter", "navToMusicDetailPage", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "aweme://music/detail/");
                    smartRouteBuildRoute.withParam("id", music.getMid());
                    smartRouteBuildRoute.withParam("aweme_id", aweme.getAid());
                    C1347550l3u c1347550l3u2 = C1347550l3u.LIZ;
                    FragmentActivity fragmentActivityT2 = T();
                    c1347550l3u2.getClass();
                    MusicCoverUnavailableReason musicCoverUnavailableReasonLIZLLL = C1347550l3u.LIZLLL(fragmentActivityT2, aweme, false);
                    if (C1347550l3u.LJI(musicCoverUnavailableReasonLIZLLL)) {
                        MainArchCommon mainArchCommon = aweme.mainArchCommon;
                        if (mainArchCommon == null || (reason = mainArchCommon.musicDetailFailReason) == null) {
                            reason = "";
                        }
                    } else {
                        reason = musicCoverUnavailableReasonLIZLLL.getReason();
                    }
                    smartRouteBuildRoute.withParam("music_unavailable_reason", reason);
                    smartRouteBuildRoute.withParam("shoot_previous_page", "listen_video_page");
                    smartRouteBuildRoute.withParam("previous_page", "listen_video_page");
                    smartRouteBuildRoute.withParam("process_id", string);
                    smartRouteBuildRoute.withParam("extra_music_from", "listen_video_page");
                    smartRouteBuildRoute.withParam("multi_music", 1);
                    smartRouteBuildRoute.open();
                    return;
                }
                return;
            }
        }
        FragmentActivity fragmentActivityT3 = T();
        Intrinsics.checkNotNull(fragmentActivityT3);
        DuxToast.showText(fragmentActivityT3, R.string.__res_0x7f11602a);
    }
}
