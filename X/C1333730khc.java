package X;

import Y.AObjectS165S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentVideoCommentExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.ml.api.ISmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.CommentVideoConfig;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.BtnPropertyStruct;
import com.ss.ugc.aweme.GuideBtnStruct;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0khc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333730khc extends AbstractC1079860e69 {
    public static final C1333720khb d = new Object() { // from class: X.0khb
    };
    public static final float e = UIUtils.dip2Px(ApplicationHolder.getApplication().getApplicationContext(), 12.0f);
    public static final int f = UIUtils.getScreenWidth(ApplicationHolder.getApplication().getApplicationContext());
    public static final float g = UIUtils.dip2Px(ApplicationHolder.getApplication().getApplicationContext(), 34.0f);
    public static final long h = 300;
    public static final String i = "video_reply_video_btn_red";
    public ViewGroup a;
    public DmtTextView b;
    public Aweme c;

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).n4.observe(getQContext().lifecycleOwner(), new AObjectS165S0100000_28(this, 256));
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        GuideBtnStruct guideBtnStruct;
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        boolean zLIZ = CommentVideoCommentExperiment.LIZ();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (guideBtnStruct = aweme.guideBtn) != null && (str = guideBtnStruct.config) != null && str.equals(i) && zLIZ) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i2) {
        String aid;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("---lin--->  seekbar handleModuleVisibility:  ");
        VideoItemParams videoItemParams = this.videoItemParams;
        ViewGroup viewGroup = null;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append("     ");
        sb.append(i2);
        StringBuilderCache.release(sb);
        if (i2 == 0) {
            VideoItemParams videoItemParams2 = this.videoItemParams;
            if (videoItemParams2 != null && videoItemParams2.feedItemFragment != null) {
                QContext qContext = getQContext();
                C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
                Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                if (Intrinsics.areEqual(((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).n4.getValue(), Boolean.TRUE)) {
                    ViewGroup viewGroup2 = this.a;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                    } else {
                        viewGroup = viewGroup2;
                    }
                    if (viewGroup.getVisibility() != 0) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                        valueAnimatorOfFloat.setDuration(h);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 41));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0kha
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Object objValueOf;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C1333730khc c1333730khc = this.a;
                                Aweme aweme2 = c1333730khc.c;
                                if (aweme2 != null) {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    String eventType = c1333730khc.videoItemParams.getEventType();
                                    String str = "";
                                    if (eventType == null) {
                                        eventType = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                                    eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme2.getRequestId()));
                                    String groupIdForMob = aweme2.getGroupIdForMob();
                                    if (groupIdForMob == null) {
                                        groupIdForMob = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("group_id", groupIdForMob);
                                    String authorUid = aweme2.getAuthorUid();
                                    if (authorUid == null) {
                                        authorUid = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                                    String stickerIDs = aweme2.getStickerIDs();
                                    if (stickerIDs == null) {
                                        stickerIDs = "";
                                    }
                                    eventMapBuilderNewBuilder.appendParam("prop_id", stickerIDs);
                                    Music music = aweme2.getMusic();
                                    if (music == null) {
                                        objValueOf = "";
                                    } else {
                                        objValueOf = Long.valueOf(music.getId());
                                    }
                                    eventMapBuilderNewBuilder.appendParam("music_id", objValueOf);
                                    String str2 = aweme2.getUploadMiscInfoStruct().mvThemeId;
                                    if (str2 != null) {
                                        str = str2;
                                    }
                                    eventMapBuilderNewBuilder.appendParam("mv_id", str);
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("item_reuse_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.reply.FeedVideoReplyQuickRecordGuidePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.reply.FeedVideoReplyQuickRecordGuidePresenter", "mobButtonDisplay", "()V", "0");
                                }
                                ViewGroup viewGroup3 = this.a.a;
                                ViewGroup viewGroup4 = null;
                                if (viewGroup3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                                    viewGroup3 = null;
                                }
                                C1333720khb c1333720khb = C1333730khc.d;
                                c1333720khb.getClass();
                                UIUtils.updateLayout(viewGroup3, (C1333730khc.f * 260) / 375, 0);
                                ViewGroup viewGroup5 = this.a.a;
                                if (viewGroup5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                                    viewGroup5 = null;
                                }
                                c1333720khb.getClass();
                                UIUtils.updateLayoutMargin(viewGroup5, -3, (int) C1333730khc.e, -3, -3);
                                ViewGroup viewGroup6 = this.a.a;
                                if (viewGroup6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                                } else {
                                    viewGroup4 = viewGroup6;
                                }
                                viewGroup4.setVisibility(0);
                            }
                        });
                        valueAnimatorOfFloat.start();
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        GuideBtnStruct guideBtnStruct;
        String str;
        List<BtnPropertyStruct> list;
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                this.c = videoItemParams.getAweme();
                this.a = (ViewGroup) getQuery().find(R.id.mab).view();
                this.b = (DmtTextView) getQuery().find(R.id.kcl).view();
                Aweme aweme = this.c;
                ViewGroup viewGroup = null;
                if (aweme != null && (guideBtnStruct = aweme.guideBtn) != null && (str = guideBtnStruct.config) != null && str.equals(i) && (list = guideBtnStruct.buttons) != null) {
                    Intrinsics.checkNotNull(list);
                    if (!list.isEmpty()) {
                        DmtTextView dmtTextView = this.b;
                        if (dmtTextView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mButton");
                            dmtTextView = null;
                        }
                        List<BtnPropertyStruct> list2 = guideBtnStruct.buttons;
                        Intrinsics.checkNotNull(list2);
                        dmtTextView.setText(list2.get(0).btnText);
                    }
                }
                AbstractC1033930cu4 abstractC1033930cu4 = new AbstractC1033930cu4() { // from class: X.0khZ
                    @Override // X.AbstractC1033930cu4
                    public final void LIZLLL(View view) {
                        String eventType;
                        Intrinsics.checkNotNullParameter(view, "view");
                        if (NoDoubleClickUtils.isDoubleClick(view)) {
                            return;
                        }
                        final C1333730khc c1333730khc = this.a;
                        if (c1333730khc.c != null) {
                            final String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            IExternalService orNull = IExternalService.Companion.getOrNull();
                            if (orNull != null) {
                                orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: X.0djn
                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onDismiss() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onFailed() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onOK() {
                                        IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                                    public final void onLoad(AsyncAVService service, long j) throws NumberFormatException {
                                        String authorUid;
                                        String nickname;
                                        UrlModel avatarThumb;
                                        String aid;
                                        int i2;
                                        User author;
                                        int followStatus;
                                        int followerStatus;
                                        String desc;
                                        Integer numValueOf;
                                        Video video;
                                        Video video2;
                                        User author2;
                                        User author3;
                                        User author4;
                                        User author5;
                                        User author6;
                                        String groupIdForMob;
                                        Intrinsics.checkNotNullParameter(service, "service");
                                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                                        Context context = c1333730khc.getQContext().context();
                                        RecordConfig.Builder builder = new RecordConfig.Builder();
                                        builder.shootWay("meteormode_button");
                                        String eventType2 = c1333730khc.videoItemParams.getEventType();
                                        String str2 = "";
                                        if (eventType2 == null) {
                                            eventType2 = "";
                                        }
                                        builder.enterFrom(eventType2);
                                        Aweme aweme2 = c1333730khc.c;
                                        if (aweme2 != null && (groupIdForMob = aweme2.getGroupIdForMob()) != null) {
                                            str2 = groupIdForMob;
                                        }
                                        builder.groupId(str2);
                                        builder.creationId(string);
                                        CommentVideoConfig commentVideoConfig = new CommentVideoConfig();
                                        C1333730khc c1333730khc2 = c1333730khc;
                                        Aweme aweme3 = c1333730khc2.c;
                                        UrlModel cover = null;
                                        if (aweme3 != null) {
                                            authorUid = aweme3.getAuthorUid();
                                        } else {
                                            authorUid = null;
                                        }
                                        Aweme aweme4 = c1333730khc2.c;
                                        if (aweme4 != null && (author6 = aweme4.getAuthor()) != null) {
                                            nickname = author6.getNickname();
                                        } else {
                                            nickname = null;
                                        }
                                        Aweme aweme5 = c1333730khc2.c;
                                        if (aweme5 != null && (author5 = aweme5.getAuthor()) != null) {
                                            avatarThumb = author5.getAvatarThumb();
                                        } else {
                                            avatarThumb = null;
                                        }
                                        Aweme aweme6 = c1333730khc2.c;
                                        if (aweme6 != null) {
                                            aid = aweme6.getAid();
                                        } else {
                                            aid = null;
                                        }
                                        int iLIZ = C16EP.LIZ(c1333730khc2.videoItemParams.getEventType());
                                        String strLJIJI = c1333730khc2.videoItemParams.LJIJI();
                                        Aweme aweme7 = c1333730khc2.c;
                                        boolean z = false;
                                        if (aweme7 != null && (author4 = aweme7.getAuthor()) != null) {
                                            i2 = Integer.parseInt(C1035290cwG.LIZ(author4));
                                        } else {
                                            i2 = 0;
                                        }
                                        Aweme aweme8 = c1333730khc2.c;
                                        if (aweme8 != null) {
                                            author = aweme8.getAuthor();
                                        } else {
                                            author = null;
                                        }
                                        boolean zLJIL = C10W6.LJIL(author);
                                        Aweme aweme9 = c1333730khc2.c;
                                        if (aweme9 != null && (author3 = aweme9.getAuthor()) != null) {
                                            followStatus = author3.getFollowStatus();
                                        } else {
                                            followStatus = 0;
                                        }
                                        Aweme aweme10 = c1333730khc2.c;
                                        if (aweme10 != null && (author2 = aweme10.getAuthor()) != null) {
                                            followerStatus = author2.getFollowerStatus();
                                        } else {
                                            followerStatus = 0;
                                        }
                                        Aweme aweme11 = c1333730khc2.c;
                                        if (aweme11 != null) {
                                            desc = aweme11.getDesc();
                                        } else {
                                            desc = null;
                                        }
                                        Aweme aweme12 = c1333730khc2.c;
                                        if (aweme12 != null) {
                                            numValueOf = Integer.valueOf(aweme12.getAwemeType());
                                        } else {
                                            numValueOf = null;
                                        }
                                        Aweme aweme13 = c1333730khc2.c;
                                        if (aweme13 != null && aweme13.isMeteor()) {
                                            z = true;
                                        }
                                        Aweme aweme14 = c1333730khc2.c;
                                        if (z) {
                                            if (aweme14 != null && (video2 = aweme14.getVideo()) != null) {
                                                cover = video2.blurCover;
                                            }
                                        } else if (aweme14 != null && (video = aweme14.getVideo()) != null) {
                                            cover = video.getCover();
                                        }
                                        commentVideoConfig.setCommentVideoModel(new CommentVideoModel(authorUid, nickname, avatarThumb, "", "", aid, "", "", iLIZ, strLJIJI, null, i2, zLJIL ? 1 : 0, 1, followStatus, followerStatus, 1, desc, cover, numValueOf, false, "", "", 0, null, null, null, -1, 0, null));
                                        builder.commentVideoConfig(commentVideoConfig);
                                        iRecordServiceRecordService.startRecord(context, builder.build());
                                    }
                                });
                            }
                            Aweme aweme2 = c1333730khc.c;
                            if (aweme2 != null) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("shoot_way", "meteormode_button");
                                VideoItemParams videoItemParams2 = c1333730khc.videoItemParams;
                                String str2 = "";
                                if (videoItemParams2 == null || (eventType = videoItemParams2.getEventType()) == null) {
                                    eventType = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                                eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme2.getRequestId()));
                                String groupIdForMob = aweme2.getGroupIdForMob();
                                if (groupIdForMob != null) {
                                    str2 = groupIdForMob;
                                }
                                eventMapBuilderNewBuilder.appendParam("group_id", str2);
                                eventMapBuilderNewBuilder.appendParam("creation_id", string);
                                SmartHARService.Companion.getClass();
                                ISmartHARService iSmartHARService = C135L.LIZ;
                                iSmartHARService.triggerSmartHarPredict("tools");
                                eventMapBuilderNewBuilder.appendParam("har_record", String.valueOf(iSmartHARService.getLastStatus()));
                                eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.reply.FeedVideoReplyQuickRecordGuidePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.reply.FeedVideoReplyQuickRecordGuidePresenter", "quickRecord", "()V", "0");
                            }
                        }
                    }
                };
                ViewGroup viewGroup2 = this.a;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                    viewGroup2 = null;
                }
                C1333760khf c1333760khf = C1333750khe.c;
                c1333760khf.getClass();
                int i2 = (C1333750khe.e * 260) / 375;
                c1333760khf.getClass();
                UIUtils.updateLayout(viewGroup2, i2, (int) C1333750khe.f);
                ViewGroup viewGroup3 = this.a;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                    viewGroup3 = null;
                }
                c1333760khf.getClass();
                UIUtils.updateLayoutMargin(viewGroup3, -3, (int) C1333750khe.d, -3, -3);
                ViewGroup viewGroup4 = this.a;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                    viewGroup4 = null;
                }
                viewGroup4.setVisibility(0);
                ViewGroup viewGroup5 = this.a;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                } else {
                    viewGroup = viewGroup5;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, abstractC1033930cu4);
            }
        }
    }
}
