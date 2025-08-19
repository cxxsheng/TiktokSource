package X;

import O.O;
import Y.ADListenerS698S0100000_4;
import Y.AObjectS315S0100000_24;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.DislikeActionType;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dataextra.FeedbackEntrance;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.favorites.ui.UnFavouritesDialog;
import com.ss.android.ugc.aweme.feed.DeleteDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.feed.monitor.JankDataManager;
import com.ss.android.ugc.aweme.feed.utils.FeedShareUtilKt;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.logger.WarmBootLogger;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.miniluna.share.DisLikeIconType;
import com.ss.android.ugc.aweme.miniluna.share.FeedbackPageFrom;
import com.ss.android.ugc.aweme.miniluna.share.ShareDouyinInfo;
import com.ss.android.ugc.aweme.miniluna.share.ShareItemType;
import com.ss.android.ugc.aweme.playable.feed.service.PlayableServiceImpl;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.share.MusicCardSharePanelListenerHelper$getMusicShareCallBack$1;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.CircleTipStruct;
import com.ss.ugc.aweme.MusicCardInfo;
import com.ss.ugc.aweme.MusicCardShareInfo;
import com.ss.ugc.aweme.MusicCardUrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1093670eSQ extends AbstractC1027280cjL implements InterfaceC2209471BSs {
    public final InterfaceC2238708j8<C21629419e5> i;
    public C2255381D9h j;
    public Dialog k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f2934m;
    public boolean n;
    public String o;
    public InterfaceC1657860t8P p;

    public C1093670eSQ() {
        throw null;
    }

    public final boolean LJI() {
        CommentService.LIZ.getClass();
        return CommentServiceImpl.LLLL().LLJZ(this.a);
    }

    public final boolean LJII() {
        Dialog dialog = this.k;
        if (dialog != null && dialog.isShowing()) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        C2255381D9h c2255381D9h = new C2255381D9h(this.a);
        this.j = c2255381D9h;
        c2255381D9h.bindModel(new C0G0V());
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        Fragment fragment = this.b;
        this.p = familiarStoryService.LJIIL(fragment, fragment, this.c);
        TabChangeServiceImpl.LIZJ().LIZ((FragmentActivity) this.a).x7(this);
    }

    @Override // X.C1971507h8
    public final void onDetach() {
        if (this.a != null) {
            TabChangeServiceImpl.LIZJ().LIZ((FragmentActivity) this.a).Wh(this);
        }
        super.onDetach();
        C2255381D9h c2255381D9h = this.j;
        if (c2255381D9h != null) {
            c2255381D9h.unBindModel();
        }
        Dialog dialog = this.k;
        if (dialog != null) {
            dialog.setOnShowListener(null);
        }
        C1321460kNp.LIZIZ = null;
    }

    @Override // X.C1971507h8
    public final void LIZLLL(String str) {
        this.c = str;
    }

    @Override // X.C1971507h8
    public final void LJ(String str) {
        this.e = str;
    }

    public final void LJIIIZ(Bundle bundle, Aweme aweme) {
        if (this.b != null && aweme != null && this.a != null) {
            this.k = ShareProxyService.shareService().shareAweme(this.a, this.b, aweme, FeedShareUtilKt.LIZ(aweme), this.i, bundle);
        }
    }

    public C1093670eSQ(String str, int i, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8) {
        super(str, i);
        this.l = "";
        this.f2934m = "";
        this.i = interfaceC2238708j8;
        C1295080jhH.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r4v36, types: [X.0eIW] */
    public final void LJIIJ(Activity activity, final Aweme aweme, C1093680eSR c1093680eSR) {
        int i;
        boolean z;
        String str;
        boolean z2;
        int i2;
        MusicCardInfo musicCardInfo;
        String mid;
        List<String> list;
        Activity activity2 = this.a;
        if (activity2 != null && !activity2.isFinishing() && aweme != null) {
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LLJZ(activity)) {
                i = 0;
            } else {
                i = -1;
            }
            if (c1093680eSR != null && TextUtils.equals("hangout_outer", c1093680eSR.LIZLLL)) {
                i = 0;
                z = false;
            } else {
                z = true;
            }
            boolean z3 = JankDataManager.LJFF;
            C819780Vz3.LIZ().getClass();
            C997103oM.LIZ.LJ = false;
            WarmBootLogger.LIZ = false;
            C1289400jY7.LIZ();
            C21692119oC.LIZIZ.LIZ(SnapshotAction.SHARE_PANEL, aweme.getAid());
            if (C16EO.LJJJJJL(aweme) && aweme.isProhibited()) {
                DeleteDialog deleteDialog = new DeleteDialog(this.a, this.i, this.c, this.d, i, c1093680eSR);
                deleteDialog.setAweme(aweme);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(deleteDialog);
                return;
            }
            if (C1339000kq7.LIZJ(aweme, this.c)) {
                Activity activity3 = this.a;
                if (activity3 == null || activity3.isFinishing()) {
                    return;
                }
                UnFavouritesDialog unFavouritesDialog = new UnFavouritesDialog(this.a, aweme, this.c, i);
                try {
                    if (unFavouritesDialog.isShowing()) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(unFavouritesDialog);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dia17", "sunfav1di", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            final Bundle bundle = new Bundle();
            bundle.putString(Scene.SCENE_SERVICE, this.h);
            bundle.putString("event_type", this.c);
            bundle.putInt("page_type", this.d);
            String str2 = c1093680eSR.LIZLLL;
            String str3 = "click_share_button";
            if (str2 == null || str2.isEmpty()) {
                str = "click_share_button";
            } else {
                str = c1093680eSR.LIZLLL;
            }
            bundle.putString("enter_method", str);
            bundle.putString("from", this.e);
            bundle.putString("tracker_data", this.o);
            if (this.n && !this.g && !C21629519e6.LJJJJLL(aweme) && AccountProxyService.userService().getCurUser().getDouPlusShareLocation() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            bundle.putBoolean("scroll_to_tail", z2);
            bundle.putString("video_tag", C1IUN.LIZJ.LLLLLLZZ(aweme));
            bundle.putInt("share_aweme_dialog_style", i);
            bundle.putInt("content_count", 0);
            bundle.putInt("current_index", 0);
            bundle.putInt("from_index", 0);
            bundle.putBoolean("is_auto_play_next_video", false);
            bundle.putBoolean("dou_plus_for_follow_user", c1093680eSR.LJII);
            bundle.putString("dislike_success_toast", null);
            String strLJIL = c1093680eSR.LIZIZ;
            if (TextUtils.isEmpty(strLJIL)) {
                strLJIL = C16EO.LJIL(9, aweme);
            }
            bundle.putString("rank", strLJIL);
            bundle.putString("creation_id", this.l);
            bundle.putBoolean("in_my_publish", c1093680eSR.LIZJ);
            CircleTipStruct circleTipStruct = aweme.circleInfo;
            if (circleTipStruct != null) {
                bundle.putString("circle_name", circleTipStruct.title);
                if (!TextUtils.isEmpty(c1093680eSR.LJIIIIZZ)) {
                    bundle.putString("sub_page", c1093680eSR.LJIIIIZZ);
                }
            }
            C1GPY.LIZIZ.awemeTaskBundleMark(aweme, bundle);
            C21630919eK.LIZIZ.awemeShareTaskBundleMark(aweme, bundle, this.c);
            bundle.putString("from_group_id", this.f2934m);
            if (!TextUtils.isEmpty(c1093680eSR.LIZ)) {
                bundle.putString("tab_name", c1093680eSR.LIZ);
            }
            if (!TextUtils.isEmpty(c1093680eSR.LJIIIZ)) {
                bundle.putString("pre_enter_from", c1093680eSR.LJIIIZ);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("pre_enter_method", null);
            }
            if (!TextUtils.isEmpty(null)) {
                bundle.putString("is_self_publish", null);
            }
            bundle.putBundle("play_feed_back_params", c1093680eSR.LJFF);
            bundle.putSerializable("feed_live_share_params", C14BS.LIZIZ.getMobService().LIZLLL(this.b));
            C1321460kNp.LIZIZ = new AObjectS315S0100000_24(this, 0);
            InterfaceC1067450dm8 interfaceC1067450dm8 = c1093680eSR.LJI;
            if (interfaceC1067450dm8 != null) {
                C1082900eB3.LIZIZ(bundle, interfaceC1067450dm8);
            }
            String str4 = c1093680eSR.LJ;
            if (str4 != null) {
                bundle.putString("sort_method", str4);
            }
            bundle.putSerializable("pad_share_dialog_anchor_config", c1093680eSR.LJIIJ);
            if (C21621719cq.LJIILL(aweme)) {
                bundle.putString("video_source", "mediaStore");
            }
            bundle.putString("profile_uid", c1093680eSR.LJIIJJI);
            bundle.putString("profile_sec_uid", c1093680eSR.LJIIL);
            if (!c1093680eSR.LJIILIIL.isEmpty()) {
                bundle.putSerializable(MiPushMessage.KEY_EXTRA, c1093680eSR.LJIILIIL);
            }
            if (!c1093680eSR.LJIILJJIL.isEmpty()) {
                bundle.putSerializable("share_icon_flip_params", c1093680eSR.LJIILJJIL);
            }
            Long l = c1093680eSR.LJIILL;
            if (l != null) {
                bundle.putLong("share_with_timestamp", l.longValue());
            }
            String str5 = c1093680eSR.LJIILLIIL;
            if (str5 != null) {
                bundle.putString("inject_contacts", str5);
            }
            try {
                if (((ISearchService) AsyncService.from(ISearchService.class).ensureReady()).LJLLLLLL(aweme)) {
                    bundle.putString("page_name", "ai_chat_original_feed_page");
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.dia17", "constructShareBundle", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(e2.getMessage());
            }
            if (C1073000dv5.LIZJ(aweme)) {
                if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).isMusicCardShareAweme()) {
                    if (this.b == null || this.a == null) {
                        return;
                    }
                    this.k = ShareProxyService.shareService().shareAweme(this.a, this.b, aweme, FeedShareUtilKt.LIZ(aweme), this.i, bundle);
                    return;
                }
                Fragment fragment = this.b;
                if (fragment == null || fragment.getActivity() == null || (musicCardInfo = aweme.musicCardInfo) == null || musicCardInfo.shareInfo == null) {
                    return;
                }
                String str6 = null;
                C1092910eRC c1092910eRC = new C1092910eRC(C1073000dv5.LIZ(aweme), ShareItemType.Track, null);
                MusicCardUrlModel musicCardUrlModel = aweme.musicCardInfo.shareInfo.shareCover;
                if (musicCardUrlModel != null && (list = musicCardUrlModel.urls) != null && !list.isEmpty()) {
                    str6 = aweme.musicCardInfo.shareInfo.shareCover.urls.get(0);
                }
                if (aweme.getMusic() != null) {
                    mid = aweme.getMusic().getMid();
                } else {
                    mid = "";
                }
                C1092930eRE c1092930eRE = new C1092930eRE(aweme.getDesc(), aweme.musicCardInfo.artistNames, str6, 8700);
                MusicCardInfo musicCardInfo2 = aweme.musicCardInfo;
                MusicCardShareInfo musicCardShareInfo = musicCardInfo2.shareInfo;
                C1092940eRF c1092940eRF = new C1092940eRF(c1092910eRC, c1092930eRE, new C1092960eRH(musicCardShareInfo.shortShareLink, musicCardShareInfo.shareLink, musicCardShareInfo.commonDesc), new ShareDouyinInfo(mid, null, aweme.musicCardInfo.shareInfo.openAnchorShareId), null, new C1093000eRL(null, null, DislikeActionType.DISLIKE.getValue(), DisLikeIconType.MUSIC_CARD), new C1093010eRM(FeedbackEntrance.TRACK, musicCardInfo2.lyricId, null, null, null, FeedbackPageFrom.MUSIC_CARD));
                ShareService shareService = ShareProxyService.shareService();
                FragmentActivity activity4 = this.b.getActivity();
                Fragment fragment2 = this.b;
                String str7 = this.c;
                boolean z4 = C1084480eDb.LIZ;
                final InterfaceC2238708j8<C21629419e5> eventListener = this.i;
                Intrinsics.checkNotNullParameter(eventListener, "eventListener");
                final ?? r4 = new InterfaceC1084240eDD() { // from class: X.0eIW
                    @Override // X.InterfaceC1084240eDD
                    public final void LIZ(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZIZ(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        eventListener.onInternalEvent(new C21629419e5(28));
                        PlayableServiceImpl.LJIIIIZZ().LIZ(aweme, null, "close");
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZLLL(Long l2, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                        C1091790ePO.LIZIZ(this, sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void onChannelShare(String channelKey, boolean z5, SharePackage sharePackage, Context context) {
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C1084990eEQ c1084990eEQ = new C1084990eEQ(new C1085000eER(aweme, bundle, sharePackage, channelKey));
                        String str8 = c1084990eEQ.LJIIIZ;
                        if (z5) {
                            if (C1084480eDb.LIZIZ.contains(channelKey)) {
                                ShareFeedImpl.LJJI().LJIIIZ(c1084990eEQ, context);
                                EventBusWrapper.post(new C0LND(aweme));
                            }
                            if (C1084480eDb.LIZJ.contains(channelKey)) {
                                C2244551CmQ c2244551CmQ = new C2244551CmQ();
                                c2244551CmQ.bindModel(new C1087750eIs());
                                C2266301DgP c2266301DgP = new C2266301DgP();
                                c2266301DgP.LIZIZ = aweme.getAid();
                                c2266301DgP.LIZIZ(aweme.isFamiliar());
                                c2266301DgP.LJJJI = 1;
                                c2266301DgP.LIZJ = aweme.getAwemeType();
                                c2266301DgP.LIZ = C16EP.LIZ(str8);
                                c2266301DgP.LJJIJIIJIL = VideoHighLightIdsKt.LIZ(aweme);
                                c2244551CmQ.sendRequest(c2266301DgP.LIZ());
                            }
                            if (C1084480eDb.LJ.contains(channelKey)) {
                                RelationService.INSTANCE.feedService().LJIIL(aweme.getAid(), "share");
                                if (!Intrinsics.areEqual(channelKey, ChannelKey.lunaDaily.getValue())) {
                                    ShareUtilImpl.LJJJLIIL().recordLastShareType(channelKey);
                                }
                            }
                        }
                    }
                };
                this.k = shareService.shareMiniLuna(activity4, fragment2, "music_card", aweme, str7, c1092940eRF, new InterfaceC1084240eDD() { // from class: X.0eDB
                    @Override // X.InterfaceC1084240eDD
                    public final void LIZIZ(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        LIZLLL(null, null, sharePackage, context);
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void LIZ(Context context, SharePackage sharePackage) {
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        r4.LIZ(context, sharePackage);
                        CrashlyticsWrapper.log("MusicCardSharePanelListenerHelper", "onCancelClicked");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1 A[PHI: r5
                      0x00f1: PHI (r5v6 X.0e85) = (r5v4 X.0e85), (r5v8 X.0e85) binds: [B:29:0x00ef, B:27:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // X.InterfaceC1084240eDD
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZLLL(java.lang.Long r19, X.C1069070dok r20, com.ss.android.ugc.aweme.sharer.ui.SharePackage r21, android.content.Context r22) {
                        /*
                            Method dump skipped, instructions count: 350
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1084220eDB.LIZLLL(java.lang.Long, X.0dok, com.ss.android.ugc.aweme.sharer.ui.SharePackage, android.content.Context):void");
                    }

                    @Override // X.InterfaceC1084240eDD
                    public final void onChannelShare(String channelKey, boolean z5, SharePackage sharePackage, Context context) {
                        String str8;
                        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                        Intrinsics.checkNotNullParameter(context, "context");
                        r4.onChannelShare(channelKey, z5, sharePackage, context);
                        CrashlyticsWrapper.log("MusicCardSharePanelListenerHelper", O.C("onChannelShare channelKey ", channelKey));
                        C1084480eDb.LIZ = true;
                        if (Intrinsics.areEqual(channelKey, ChannelKey.lunaDaily.getValue())) {
                            String strValueOf = String.valueOf(sharePackage.getExtras().get("enter_from"));
                            String.valueOf(sharePackage.getExtras().get("enter_method"));
                            EventMapBuilder eventMapBuilder = new EventMapBuilder();
                            eventMapBuilder.appendParam("enter_from", strValueOf);
                            String aid = aweme.getAid();
                            String str9 = "";
                            if (aid == null) {
                                aid = "";
                            }
                            eventMapBuilder.appendParam("from_group_id", aid);
                            eventMapBuilder.appendParam("enter_method", "click_share_button");
                            String groupIdForMob = aweme.getGroupIdForMob();
                            if (groupIdForMob == null) {
                                groupIdForMob = "";
                            }
                            eventMapBuilder.appendParam("group_id", groupIdForMob);
                            String authorUid = aweme.getAuthorUid();
                            if (authorUid != null) {
                                str9 = authorUid;
                            }
                            eventMapBuilder.appendParam("author_id", str9);
                            eventMapBuilder.appendParam("share_type", UGCMonitor.TYPE_VIDEO);
                            eventMapBuilder.appendParam("from_aweme_type", aweme.getAwemeType());
                            if (Intrinsics.areEqual(aweme.getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                                str8 = ProfileManager.VERSION;
                            } else {
                                str8 = "0";
                            }
                            eventMapBuilder.appendParam("is_own_video", str8);
                            Aweme aweme2 = aweme;
                            if (Intrinsics.areEqual(strValueOf, "recommend_page")) {
                                eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme2.getRequestId()));
                            }
                            MusicCardExtKt.appendMusicCardParams(eventMapBuilder, aweme);
                            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
                            eventMapBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(aweme));
                            Map<String, String> mapBuilder = eventMapBuilder.builder();
                            c1093580eSH.LJFF().cacheMob(context, mapBuilder);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.share.MusicCardSharePanelListenerHelper", "com.ss.android.ugc.aweme.share.MusicCardSharePanelListenerHelper$wrapSharePanelListener$1", "onChannelShare", "(Ljava/lang/String;ZLcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Landroid/content/Context;)V", "0");
                        }
                    }
                }, new MusicCardSharePanelListenerHelper$getMusicShareCallBack$1(aweme));
                return;
            }
            if (C1ISK.LIZIZ.LJIILLIIL(aweme)) {
                LJIIIZ(bundle, aweme);
                return;
            }
            if (z && ShareServiceImpl.LIZIZ().openSocialActionsPanel(aweme, c1093680eSR.LIZLLL, bundle)) {
                Activity activity5 = this.a;
                Fragment fragment3 = this.b;
                String str8 = this.c;
                String str9 = c1093680eSR.LIZLLL;
                if (str9 != null) {
                    str3 = str9;
                }
                Dialog dialogShowSocialActionsPanel = ShareProxyService.shareService().showSocialActionsPanel(new C1090860eNt(activity5, aweme, fragment3, str8, str3, this.d, this.i, bundle));
                this.k = dialogShowSocialActionsPanel;
                if (dialogShowSocialActionsPanel == null) {
                    return;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowSocialActionsPanel, new ADListenerS698S0100000_4(this, 2));
                Activity activity6 = this.a;
                if (activity6 == null) {
                    return;
                }
                if (activity6 instanceof IMainActivity) {
                    i2 = 1;
                } else if (activity6 instanceof AnonymousClass1463) {
                    i2 = 2;
                } else {
                    i2 = -1;
                }
                EventBusWrapper.post(new C1351460lAD(true, i2, 5, activity6.hashCode()));
                return;
            }
            if (this.c.equals("inside_flashback")) {
                DmtToast.makeNeutralToast(activity, R.string.__res_0x7f111c2e).show();
                return;
            }
            if (FeedShareUtilKt.LIZ(aweme) && !C1390260mAn.LJIIIIZZ(C1390260mAn.LJI(aweme))) {
                if (this.a == null) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("event_type", this.c);
                bundle2.putInt("page_type", this.d);
                bundle2.putString("enter_method", "click_share_button");
                bundle2.putString("from", this.e);
                bundle2.putInt("share_aweme_dialog_style", i);
                bundle2.putBundle("play_feed_back_params", c1093680eSR.LJFF);
                this.k = ShareProxyService.shareService().shareAweme(this.a, this.b, aweme, true, this.i, bundle2);
                return;
            }
            LJIIIZ(bundle, aweme);
        }
    }

    public final void LJIIIIZZ(String str, String str2, boolean z, boolean z2) {
        if (TextUtils.equals(str, "NOTIFICATION")) {
            if (LJII()) {
                this.k.dismiss();
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJIIJJI(this.a);
        }
    }

    @Override // X.InterfaceC2209471BSs
    public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
        LJIIIIZZ(str, str2, z, z2);
    }
}
