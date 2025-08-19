package X;

import Y.AObjectS165S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.newmedia.data.AppBaseUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.helper.MeteorVideoPlayStrategyHelper;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.service.FeedComponentServiceImpl;
import com.ss.android.ugc.aweme.feed.service.IFeedComponentService;
import com.ss.android.ugc.aweme.feed.service.IMovieRecordService;
import com.ss.android.ugc.aweme.feed.service.IStickerRecordService;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.model.OpenPlatformStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0khe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333750khe extends AbstractC1079860e69 {
    public static final C1333760khf c = new Object() { // from class: X.0khf
    };
    public static final float d = UIUtils.dip2Px(ApplicationHolder.getApplication().getApplicationContext(), 12.0f);
    public static final int e = UIUtils.getScreenWidth(ApplicationHolder.getApplication().getApplicationContext());
    public static final float f = UIUtils.dip2Px(ApplicationHolder.getApplication().getApplicationContext(), 34.0f);
    public static final long g = 300;
    public ViewGroup a;
    public Aweme b;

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
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).n4.observe(getQContext().lifecycleOwner(), new AObjectS165S0100000_28(this, 245));
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        String authorUid;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && !aweme.isMeteor()) {
            return false;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        Intrinsics.areEqual(curUserId, authorUid);
        return false;
    }

    @Override // X.AbstractC1079860e69, X.InterfaceC816740Vu9
    public final boolean handleModuleVisibility(int i) {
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
        sb.append(i);
        StringBuilderCache.release(sb);
        if (i == 0) {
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
                        valueAnimatorOfFloat.setDuration(g);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(this, 30));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0khd
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                String eventType;
                                Object objValueOf;
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                C1333750khe c1333750khe = this.a;
                                Aweme aweme2 = c1333750khe.b;
                                if (aweme2 != null) {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    VideoItemParams videoItemParams3 = c1333750khe.videoItemParams;
                                    String str = "";
                                    if (videoItemParams3 == null || (eventType = videoItemParams3.getEventType()) == null) {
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
                                    TrackerAttributionWrapper.mobClickHelperOnEventV3("item_reuse_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.presenter.FeedQuickRecordGuidePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.presenter.FeedQuickRecordGuidePresenter", "mobButtonDisplay", "()V", "0");
                                }
                                ViewGroup viewGroup3 = this.a.a;
                                ViewGroup viewGroup4 = null;
                                if (viewGroup3 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                                    viewGroup3 = null;
                                }
                                C1333760khf c1333760khf = C1333750khe.c;
                                c1333760khf.getClass();
                                UIUtils.updateLayout(viewGroup3, (C1333750khe.e * 260) / 375, 0);
                                ViewGroup viewGroup5 = this.a.a;
                                if (viewGroup5 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                                    viewGroup5 = null;
                                }
                                c1333760khf.getClass();
                                UIUtils.updateLayoutMargin(viewGroup5, -3, (int) C1333750khe.d, -3, -3);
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
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                this.b = videoItemParams.getAweme();
                this.a = (ViewGroup) getQuery().find(R.id.mab).view();
                AbstractC1033930cu4 abstractC1033930cu4 = new AbstractC1033930cu4() { // from class: X.0khg
                    @Override // X.AbstractC1033930cu4
                    public final void LIZLLL(View view) {
                        final C1333750khe c1333750khe;
                        Aweme aweme;
                        boolean z;
                        OpenPlatformStruct openPlatformStruct;
                        String link;
                        String str;
                        IFeedComponentService iFeedComponentServiceLIZ;
                        IMovieRecordService iMovieRecordServiceLJIIIIZZ;
                        IStickerRecordService iStickerRecordServiceLJIILIIL;
                        Intrinsics.checkNotNullParameter(view, "view");
                        if (!NoDoubleClickUtils.isDoubleClick(view) && (aweme = (c1333750khe = this.a).b) != null) {
                            String stickerIDs = aweme.getStickerIDs();
                            if (stickerIDs != null && stickerIDs.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                Aweme aweme2 = c1333750khe.b;
                                if (aweme2 != null) {
                                    String aid = null;
                                    if (aweme2.hasStickerID()) {
                                        C688270QsQ.LIZJ = "meteormode_button";
                                        IFeedComponentService iFeedComponentServiceLIZ2 = FeedComponentServiceImpl.LIZ();
                                        if (iFeedComponentServiceLIZ2 != null && (iStickerRecordServiceLJIILIIL = iFeedComponentServiceLIZ2.LJIILIIL()) != null) {
                                            FragmentActivity fragmentActivityActivity = c1333750khe.getQContext().activity();
                                            NewFaceStickerBean newFaceStickerBean = new NewFaceStickerBean();
                                            newFaceStickerBean.id = aweme2.getStickerIDs();
                                            ArrayList<NewFaceStickerBean> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(newFaceStickerBean);
                                            Music music = aweme2.getMusic();
                                            RecordConfig.Builder builder = new RecordConfig.Builder();
                                            Aweme aweme3 = c1333750khe.b;
                                            if (aweme3 != null) {
                                                aid = aweme3.getAid();
                                            }
                                            builder.lastGroupId(aid);
                                            iStickerRecordServiceLJIILIIL.startRecordSticker(fragmentActivityActivity, arrayListArrayListOf, music, 0, builder.build(), null);
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            String str2 = aweme.getUploadMiscInfoStruct().mvThemeId;
                            if (str2 != null && str2.length() != 0) {
                                Aweme aweme4 = c1333750khe.b;
                                if (aweme4 == null || (str = aweme4.getUploadMiscInfoStruct().mvThemeId) == null || (iFeedComponentServiceLIZ = FeedComponentServiceImpl.LIZ()) == null || (iMovieRecordServiceLJIIIIZZ = iFeedComponentServiceLIZ.LJIIIIZZ()) == null) {
                                    return;
                                }
                                Context context = c1333750khe.getQContext().context();
                                RecordConfig.Builder builder2 = new RecordConfig.Builder();
                                builder2.shootWay("meteormode_button");
                                iMovieRecordServiceLJIIIIZZ.startRecordMovie(context, str, 7, builder2.build());
                                return;
                            }
                            if (aweme.getUploadMiscInfoStruct().hasVimoInfo()) {
                                Aweme aweme5 = c1333750khe.b;
                                if (aweme5 == null || (openPlatformStruct = aweme5.getUploadMiscInfoStruct().vimoInfo) == null || (link = openPlatformStruct.getLink()) == null) {
                                    return;
                                }
                                Intent intent = new Intent();
                                intent.setData(Uri.parse(link));
                                intent.putExtra("use_webview_title", true);
                                AppBaseUtils.LIZJ(c1333750khe.getQContext().context(), intent);
                                return;
                            }
                            final String string = UUID.randomUUID().toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            IExternalService orNull = IExternalService.Companion.getOrNull();
                            if (orNull != null) {
                                orNull.asyncService("QuickRecordGuidePresenter", new IExternalService.ServiceLoadCallback() { // from class: X.0djo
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
                                    public final void onLoad(AsyncAVService service, long j) {
                                        String groupIdForMob;
                                        Intrinsics.checkNotNullParameter(service, "service");
                                        IRecordService iRecordServiceRecordService = service.uiService().recordService();
                                        Context context2 = c1333750khe.getQContext().context();
                                        RecordConfig.Builder builder3 = new RecordConfig.Builder();
                                        builder3.shootWay("meteormode_button");
                                        String eventType = c1333750khe.videoItemParams.getEventType();
                                        String str3 = "";
                                        if (eventType == null) {
                                            eventType = "";
                                        }
                                        builder3.enterFrom(eventType);
                                        Aweme aweme6 = c1333750khe.b;
                                        if (aweme6 != null && (groupIdForMob = aweme6.getGroupIdForMob()) != null) {
                                            str3 = groupIdForMob;
                                        }
                                        builder3.groupId(str3);
                                        builder3.creationId(string);
                                        iRecordServiceRecordService.startRecord(context2, builder3.build());
                                    }
                                });
                            }
                            Aweme aweme6 = c1333750khe.b;
                            if (aweme6 == null) {
                                return;
                            }
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("shoot_way", "meteormode_button");
                            String eventType = c1333750khe.videoItemParams.getEventType();
                            if (eventType == null) {
                                eventType = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
                            eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(aweme6.getRequestId()));
                            eventMapBuilderNewBuilder.appendParam("group_id", aweme6.getGroupIdForMob());
                            eventMapBuilderNewBuilder.appendParam("creation_id", string);
                            eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.presenter.FeedQuickRecordGuidePresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.meteor.presenter.FeedQuickRecordGuidePresenter", "quickRecord", "()V", "0");
                        }
                    }
                };
                ViewGroup viewGroup = this.a;
                ViewGroup viewGroup2 = null;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                    viewGroup = null;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewGroup, abstractC1033930cu4);
                Aweme aweme = this.b;
                if (aweme == null || !aweme.hasViewed()) {
                    MeteorVideoPlayStrategyHelper meteorVideoPlayStrategyHelper = MeteorVideoPlayStrategyHelper.LIZ;
                    Aweme aweme2 = this.b;
                    meteorVideoPlayStrategyHelper.getClass();
                    if (MeteorVideoPlayStrategyHelper.LIZIZ(5, aweme2)) {
                        ViewGroup viewGroup3 = this.a;
                        if (viewGroup3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                        } else {
                            viewGroup2 = viewGroup3;
                        }
                        viewGroup2.setVisibility(8);
                        return;
                    }
                }
                ViewGroup viewGroup4 = this.a;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                    viewGroup4 = null;
                }
                UIUtils.updateLayout(viewGroup4, (e * 260) / 375, (int) f);
                ViewGroup viewGroup5 = this.a;
                if (viewGroup5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                    viewGroup5 = null;
                }
                UIUtils.updateLayoutMargin(viewGroup5, -3, (int) d, -3, -3);
                ViewGroup viewGroup6 = this.a;
                if (viewGroup6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mItemMusicQuickRecordGuideLayout");
                } else {
                    viewGroup2 = viewGroup6;
                }
                viewGroup2.setVisibility(0);
            }
        }
    }
}
