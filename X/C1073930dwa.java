package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.api.exceptions.server.TwiceVerifyApiServerException;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.experiment.CommentLeadFastCommentHintSetting;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPublishTips;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dwa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073930dwa extends C1073940dwb implements InterfaceC816740Vu9 {
    public View j;
    public MentionEditText k;
    public AvatarImageView l;

    /* renamed from: m, reason: collision with root package name */
    public ICommentInputManager f2911m;
    public float n;
    public boolean o;
    public final C816760VuB p = new C816760VuB();

    @Override // X.InterfaceC816740Vu9
    public final C816760VuB getDelegate() {
        return this.p;
    }

    static {
        new Object() { // from class: X.0dws
        };
    }

    @Override // X.C1073940dwb
    public final void unBind() {
        ICommentInputManager iCommentInputManager = this.f2911m;
        View view = null;
        if (iCommentInputManager != null) {
            iCommentInputManager.destroy();
        }
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public final void V() {
        Aweme aweme = this.h;
        if (aweme != null) {
            HashMap map = new HashMap();
            map.put("enter_from", this.g);
            map.put("author_id", aweme.getAuthorUid());
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            map.put("group_id", aid);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("author_comment_section_show", map, "com.ss.android.ugc.aweme.feed.bottominput.FollowFeedCommentBottomInputPresenter", "com.ss.android.ugc.aweme.feed.bottominput.FollowFeedCommentBottomInputPresenter", "logBottomInputShow", "()V", "0");
        }
    }

    public final void U() {
        Aweme aweme;
        Aweme aweme2;
        View view = this.j;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view = null;
        }
        if (view.getVisibility() == 8) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0dwe
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                View view2 = this.a.j;
                View view3 = null;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view2 = null;
                }
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                C1073930dwa c1073930dwa = this.a;
                layoutParams.height = (int) (c1073930dwa.n * fFloatValue);
                View view4 = c1073930dwa.j;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                } else {
                    view3 = view4;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
            }
        });
        View view2 = this.j;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentView");
            view2 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.play(valueAnimatorOfFloat).with(objectAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0dwg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.j;
                View view4 = null;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view3 = null;
                }
                view3.setVisibility(8);
                View view5 = this.a.j;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view5 = null;
                }
                view5.setAlpha(1.0f);
                View view6 = this.a.j;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view6 = null;
                }
                ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                C1073930dwa c1073930dwa = this.a;
                layoutParams.height = (int) c1073930dwa.n;
                View view7 = c1073930dwa.j;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                } else {
                    view4 = view7;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                View view3 = this.a.j;
                View view4 = null;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view3 = null;
                }
                view3.setVisibility(8);
                View view5 = this.a.j;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view5 = null;
                }
                view5.setAlpha(1.0f);
                View view6 = this.a.j;
                if (view6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                    view6 = null;
                }
                ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
                C1073930dwa c1073930dwa = this.a;
                layoutParams.height = (int) c1073930dwa.n;
                View view7 = c1073930dwa.j;
                if (view7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentView");
                } else {
                    view4 = view7;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams);
            }
        });
        animatorSet.start();
        W(1);
        Aweme aweme3 = this.h;
        if (aweme3 != null && aweme3.isStory() && (aweme = this.h) != null) {
            C1074000dwh c1074000dwh = C1074000dwh.LIZ;
            String str = this.g;
            Intrinsics.checkNotNull(aweme);
            String aid = aweme.getAid();
            c1074000dwh.getClass();
            C1074000dwh.LIZ(str, aid);
            Aweme aweme4 = this.h;
            Intrinsics.checkNotNull(aweme4);
            if (aweme4.isStory() && (aweme2 = this.i) != null) {
                String str2 = this.g;
                Intrinsics.checkNotNull(aweme2);
                C1074000dwh.LIZ(str2, aweme2.getAid());
            }
            Fragment fragment = this.c;
            if (fragment != null) {
                C2397141Ilx c2397141Ilx = C2397141Ilx.LIZIZ;
                Intrinsics.checkNotNull(fragment);
                c2397141Ilx.LJIJJLI(fragment);
            }
            VideoItemParams videoItemParams = this.videoItemParams;
            if (videoItemParams != null) {
                videoItemParams.LJLLJ(null);
            }
        }
    }

    @Override // X.InterfaceC816740Vu9
    public final void bindModule(InterfaceC816630Vty interfaceC816630Vty) {
        C816770VuC.LIZ(this, interfaceC816630Vty);
    }

    @Override // X.InterfaceC816740Vu9
    public final void setModuleVisibility(int i) {
        C816770VuC.LIZJ(this, 0);
    }

    public final void W(int i) {
        String aid;
        Aweme aweme = this.h;
        if (aweme == null) {
            return;
        }
        C1074000dwh c1074000dwh = C1074000dwh.LIZ;
        String str = this.g;
        String aid2 = aweme.getAid();
        Aweme aweme2 = this.i;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        c1074000dwh.getClass();
        C1074000dwh.LIZLLL(i, str, aid2, aid);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
    
        if (X.C1074000dwh.LIZJ(r7.g, r4.getAid()) == false) goto L14;
     */
    @Override // X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleModuleVisibility(int r8) {
        /*
            r7 = this;
            r3 = 0
            if (r8 != 0) goto L2f
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r7.h
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r7.i
            r6 = 1
            if (r5 == 0) goto L30
            X.0dwh r2 = X.C1074000dwh.LIZ
            java.lang.String r1 = r7.g
            java.lang.String r0 = r5.getAid()
            r2.getClass()
            boolean r0 = X.C1074000dwh.LIZJ(r1, r0)
            if (r0 != 0) goto L2f
            boolean r0 = r5.isStory()
            if (r0 == 0) goto L30
            if (r4 == 0) goto L30
            java.lang.String r1 = r7.g
            java.lang.String r0 = r4.getAid()
            boolean r0 = X.C1074000dwh.LIZJ(r1, r0)
            if (r0 == 0) goto L30
        L2f:
            return r3
        L30:
            X.0t0s r0 = X.C1653190t0s.LIZIZ
            long r4 = r0.LIZIZ()
            r1 = 0
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 <= 0) goto L4b
            bolts.Task r2 = bolts.Task.delay(r4)
            X.0dwc r1 = new X.0dwc
            r1.<init>()
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            r2.continueWith(r1, r0)
            return r6
        L4b:
            android.view.View r0 = r7.j
            r2 = 0
            java.lang.String r1 = "mContentView"
            if (r0 != 0) goto L56
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L56:
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L66
            android.view.View r0 = r7.j
            if (r0 != 0) goto L6d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L63:
            r2.setVisibility(r3)
        L66:
            r7.V()
            r7.W(r3)
            return r6
        L6d:
            r2 = r0
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1073930dwa.handleModuleVisibility(int):boolean");
    }

    @Override // X.C1073940dwb
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.n = UIUtils.dip2Px(T(), 48.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.m6__res_0x7f0a5868);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.l = avatarImageView;
        MentionEditText mentionEditText = null;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mHeadIv");
            avatarImageView = null;
        }
        FrescoHelper.LJIIJJI(AccountProxyService.userService().getCurUser().getAvatarThumb(), avatarImageView);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.d_r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        MentionEditText mentionEditText2 = (MentionEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.k = mentionEditText2;
        if (mentionEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeEditText");
        } else {
            mentionEditText = mentionEditText2;
        }
        mentionEditText.setFocusable(false);
    }

    @Override // X.C1073940dwb, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<String> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData4 = feedItemFragmentVM.k) != null) {
            qLiveData4.observe(fragment, new Observer() { // from class: X.0dwn
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    C1073930dwa c1073930dwa = this.a;
                    VideoItemParams videoItemParams = c1073930dwa.videoItemParams;
                    Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s754626425(...)");
                    C816770VuC.LIZLLL(c1073930dwa, videoItemParams);
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.b) != null) {
            qLiveData3.observe(fragment, new Observer() { // from class: X.0dwl
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    Boolean bool = (Boolean) obj;
                    C1073930dwa c1073930dwa = this.a;
                    Intrinsics.checkNotNull(bool);
                    c1073930dwa.o = bool.booleanValue();
                    if (bool.booleanValue()) {
                        C1073930dwa c1073930dwa2 = this.a;
                        VideoItemParams videoItemParams = c1073930dwa2.videoItemParams;
                        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s754626425(...)");
                        C816770VuC.LIZLLL(c1073930dwa2, videoItemParams);
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM3 = this.e;
        if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.s) != null) {
            qLiveData2.observe(fragment, new Observer() { // from class: X.0dwr
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.a.o = true;
                }
            });
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData = c1655810t56.f3556m) != null) {
            qLiveData.observe(fragment, new Observer() { // from class: X.0dwp
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    if (((Boolean) obj).booleanValue()) {
                        this.a.o = true;
                    }
                }
            });
        }
    }

    @Override // X.C1073940dwb
    public final void bind(VideoItemParams videoItemParams) throws Resources.NotFoundException {
        String string;
        Fragment fragment = this.c;
        MentionEditText mentionEditText = null;
        if (fragment != null) {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            fragment.hashCode();
            CommentInputManager commentInputManagerLLJLLIL = commentServiceLLLL.LLJLLIL(fragment, new AbstractC1055390dSg() { // from class: X.0dwX
                @Override // X.AbstractC1055390dSg
                public final InterfaceC1052840dOZ LIZ() {
                    return new InterfaceC1052840dOZ(this.LIZ) { // from class: X.0dwW
                        @Override // X.InterfaceC1052840dOZ
                        public final void h() {
                        }

                        @Override // X.InterfaceC1052840dOZ
                        public final void seek(float f) {
                        }

                        @Override // X.InterfaceC1052840dOZ
                        public final boolean LLIL() {
                            return ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying();
                        }

                        @Override // X.InterfaceC1052840dOZ
                        public final boolean LLILLIZIL(C1053950dQM c1053950dQM) {
                            ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
                            return true;
                        }

                        @Override // X.InterfaceC1052840dOZ
                        public final boolean B(C1053950dQM c1053950dQM) {
                            if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
                                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                                return true;
                            }
                            return false;
                        }

                        {
                            VideoItemParams videoItemParams2;
                            InterfaceC1659530tB6 interfaceC1659530tB6;
                            FeedPlayerContext feedPlayerContext;
                            final PublishSubject publishSubjectCreate = PublishSubject.create();
                            Fragment fragment2 = c1073930dwa.c;
                            if (fragment2 != null && (videoItemParams2 = c1073930dwa.videoItemParams) != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                                feedPlayerContext.observer(fragment2, new FeedPlayContextObserver() { // from class: X.0mMA
                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
                                    public final long getFeedPlayerContextFlags() {
                                        return FeedPlayContextObserver.B0 | FeedPlayContextObserver.FLAG_PausePlay | FeedPlayContextObserver.F0;
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
                                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
                                        FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
                                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
                                        FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void eN(FeedPlayingParam feedPlayingParam) {
                                        FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
                                        FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
                                        FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
                                        FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
                                        FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
                                        FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
                                        FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
                                        FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void wm(FeedResumeParam feedResumeParam) {
                                        FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void yF(boolean z) {
                                        FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void I1(FeedTryPreRenderParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void In(FeedPlayReadyParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void Ks(FeedSeekStartParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void OG(FeedPlayReadyParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void PJ(FeedSeekEndParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void SL(FeedSubtitleInfoParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void a4(FeedPlayStopParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void yD(FeedResumePlayParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void LI(FeedPausePlayParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        publishSubjectCreate.onNext(0);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void Na(FeedResumePlayParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        publishSubjectCreate.onNext(2);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void ip(FeedPlayCompletedParam param) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                        publishSubjectCreate.onNext(3);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
                                        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
                                    }

                                    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
                                    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
                                        Intrinsics.checkNotNullParameter(param, "param");
                                    }
                                });
                            }
                            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "also(...)");
                        }
                    };
                }

                @Override // X.AbstractC1055390dSg
                public final Aweme LIZIZ() {
                    return this.LIZ.h;
                }

                @Override // X.AbstractC1055390dSg
                public final String LJ() {
                    return this.LIZ.g;
                }

                @Override // X.AbstractC1055390dSg
                public final Integer LIZJ() {
                    this.LIZ.getClass();
                    return 11;
                }
            }, CommentPublishScene.COMMENT_QUICKLY, null);
            this.f2911m = commentInputManagerLLJLLIL;
            if (commentInputManagerLLJLLIL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                commentInputManagerLLJLLIL = null;
            }
            commentInputManagerLLJLLIL.LJIILJJIL();
            MentionEditText mentionEditText2 = this.k;
            if (mentionEditText2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFakeEditText");
                mentionEditText2 = null;
            }
            commentInputManagerLLJLLIL.LJIIJ(mentionEditText2, "commentInputManager_edit");
            commentInputManagerLLJLLIL.LJIILL(new ICmtInputManagerParam() { // from class: X.0dlk
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    String previousPage;
                    FeedParam feedParamLJJ;
                    if (commentInputParam != null) {
                        C1054510dRG c1054510dRG = commentInputParam.LJFF;
                        if (c1054510dRG != null) {
                            c1054510dRG.LIZ = this.LIZ.g;
                        }
                        C1054510dRG c1054510dRG2 = commentInputParam.LJFF;
                        if (c1054510dRG2 != null) {
                            VideoItemParams videoItemParams2 = this.LIZ.videoItemParams;
                            if (videoItemParams2 != null && (feedParamLJJ = videoItemParams2.LJJ()) != null) {
                                previousPage = feedParamLJJ.getPreviousPage();
                            } else {
                                previousPage = null;
                            }
                            c1054510dRG2.LIZIZ = previousPage;
                        }
                        commentInputParam.LJIIL = true;
                        HintConfig hintConfig = commentInputParam.LJI;
                        if (hintConfig != null) {
                            hintConfig.LIZ = false;
                        }
                    }
                }
            });
            commentInputManagerLLJLLIL.build();
            ICommentInputManager iCommentInputManager = this.f2911m;
            if (iCommentInputManager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                iCommentInputManager = null;
            }
            iCommentInputManager.LIZJ(new AbstractC1054300dQv() { // from class: X.0dwO
                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    C1073930dwa c1073930dwa = this.LIZ;
                    param.LJ = c1073930dwa.h;
                    param.LJIIJJI = c1073930dwa.g;
                    param.LJJLIIIJ = "click_author_comment_box";
                }

                @Override // X.AbstractC1054300dQv
                public final void LJ(Comment comment) {
                    StoryGroupStruct storyGroup;
                    int total;
                    C1073930dwa c1073930dwa = this.LIZ;
                    ICommentInputManager iCommentInputManager2 = c1073930dwa.f2911m;
                    String aid = null;
                    if (iCommentInputManager2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                        iCommentInputManager2 = null;
                    }
                    iCommentInputManager2.LJ();
                    if (comment != null && comment.getContainsFakeVideo()) {
                        Fragment fragment2 = c1073930dwa.c;
                        if (fragment2 != null) {
                            InterfaceC1657860t8P interfaceC1657860t8PLJIIL = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment2, fragment2, c1073930dwa.g);
                            Aweme aweme = c1073930dwa.i;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            }
                            total = interfaceC1657860t8PLJIIL.QY(aid);
                        } else {
                            Aweme aweme2 = c1073930dwa.i;
                            if (aweme2 != null && (storyGroup = aweme2.getStoryGroup()) != null) {
                                total = storyGroup.getTotal();
                            }
                            c1073930dwa.U();
                        }
                        if (total >= 2) {
                            return;
                        }
                        c1073930dwa.U();
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    String awemeId;
                    StoryGroupStruct storyGroup;
                    int total;
                    C1073930dwa c1073930dwa = this.LIZ;
                    c1073930dwa.getClass();
                    CommentService.LIZ.getClass();
                    CommentServiceImpl.LLLL().LJJIIZ(c1073930dwa.T(), commentResponse);
                    Comment comment = commentResponse.comment;
                    CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
                    Context contextT = c1073930dwa.T();
                    String aid = null;
                    if (comment != null) {
                        awemeId = comment.getAwemeId();
                    } else {
                        awemeId = null;
                    }
                    if (!commentServiceLLLL2.LJJJJJ(contextT, awemeId)) {
                        if (CommentFeatureSettingsForPublishTips.LIZ() && StringExtKt.isNotNullOrEmpty(commentResponse.LJJZZIII())) {
                            DmtToast.makeNeutralToast(c1073930dwa.T(), commentResponse.LJJZZIII()).show();
                        } else {
                            DmtToast.makeNeutralToast(c1073930dwa.T(), R.string.__res_0x7f1116a8).show();
                        }
                    }
                    Fragment fragment2 = c1073930dwa.c;
                    if (fragment2 != null) {
                        InterfaceC1657860t8P interfaceC1657860t8PLJIIL = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment2, fragment2, c1073930dwa.g);
                        Aweme aweme = c1073930dwa.i;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        }
                        total = interfaceC1657860t8PLJIIL.QY(aid);
                    } else {
                        Aweme aweme2 = c1073930dwa.i;
                        if (aweme2 != null && (storyGroup = aweme2.getStoryGroup()) != null) {
                            total = storyGroup.getTotal();
                        }
                        c1073930dwa.U();
                    }
                    if (total >= 2) {
                        return;
                    }
                    c1073930dwa.U();
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i, Comment comment) {
                    int i2;
                    C1073930dwa c1073930dwa = this.LIZ;
                    c1073930dwa.getClass();
                    if (!(exc instanceof TwiceVerifyApiServerException)) {
                        if (i == 3) {
                            i2 = R.string.__res_0x7f113306;
                        } else {
                            i2 = R.string.__res_0x7f11169d;
                        }
                        CommentService.LIZ.getClass();
                        CommentServiceImpl.LLLL().LJIIZILJ(c1073930dwa.T(), exc, i2, true);
                    }
                }
            });
            ICommentInputManager iCommentInputManager2 = this.f2911m;
            if (iCommentInputManager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                iCommentInputManager2 = null;
            }
            iCommentInputManager2.LIZJ(new AbstractC1055540dSv() { // from class: X.0dlo
                @Override // X.AbstractC1055540dSv
                public final void LIZ() {
                    C1073930dwa c1073930dwa = this.LIZ;
                    Aweme aweme = c1073930dwa.h;
                    if (aweme != null) {
                        HashMap map = new HashMap();
                        map.put("enter_from", c1073930dwa.g);
                        map.put("author_id", aweme.getAuthorUid());
                        String aid = aweme.getAid();
                        if (aid == null) {
                            aid = "";
                        }
                        map.put("group_id", aid);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_author_comment_section", map, "com.ss.android.ugc.aweme.feed.bottominput.FollowFeedCommentBottomInputPresenter", "com.ss.android.ugc.aweme.feed.bottominput.FollowFeedCommentBottomInputPresenter", "onCommentInputClick", "()V", "0");
                    }
                }
            });
            ICommentInputManager iCommentInputManager3 = this.f2911m;
            if (iCommentInputManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCommentInputManager");
                iCommentInputManager3 = null;
            }
            AvatarImageView avatarImageView = this.l;
            if (avatarImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mHeadIv");
                avatarImageView = null;
            }
            iCommentInputManager3.LJI(null, avatarImageView);
        }
        MentionEditText mentionEditText3 = this.k;
        if (mentionEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFakeEditText");
        } else {
            mentionEditText = mentionEditText3;
        }
        Context contextT = T();
        if (contextT == null) {
            CommentLeadFastCommentHintSetting commentLeadFastCommentHintSetting = CommentLeadFastCommentHintSetting.LIZ;
            string = "";
        } else {
            CommentLeadFastCommentHintSetting.LIZ.getClass();
            string = (String) CommentLeadFastCommentHintSetting.LIZIZ.getValue();
            if (string.length() == 0) {
                string = contextT.getResources().getString(R.string.__res_0x7f110967);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        mentionEditText.setHint(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    @Override // X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams r8) {
        /*
            r7 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r1 = r8.getEventType()
            java.lang.String r0 = "homepage_follow"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            r3 = 1
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.d
            r1 = 0
            if (r0 == 0) goto La5
            java.lang.String r4 = r0.LJJIIZI()
        L1b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            if (r0 == 0) goto L94
            boolean r0 = r0.isStory()
            if (r0 != r3) goto L94
            if (r4 == 0) goto La8
            androidx.fragment.app.Fragment r2 = r7.c
            if (r2 == 0) goto La8
            com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService r0 = com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService.INSTANCE
            com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService r1 = r0.getFamiliarStoryService()
            java.lang.String r0 = r7.g
            X.0t8P r1 = r1.LJIIL(r2, r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.i
            java.util.List r0 = r1.MG(r0)
            if (r0 == 0) goto La8
            java.util.Iterator r2 = r0.iterator()
        L43:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getAid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L43
            if (r1 == 0) goto La8
        L5c:
            r6 = 1
        L5d:
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r8.getAweme()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r8.LJJJJI()
            if (r5 == 0) goto L92
            X.0dwh r2 = X.C1074000dwh.LIZ
            java.lang.String r1 = r7.g
            java.lang.String r0 = r5.getAid()
            r2.getClass()
            boolean r0 = X.C1074000dwh.LIZIZ(r1, r0)
            if (r0 != 0) goto L8c
            boolean r0 = r5.isStory()
            if (r0 == 0) goto L92
            if (r4 == 0) goto L92
            java.lang.String r1 = r7.g
            java.lang.String r0 = r4.getAid()
            boolean r0 = X.C1074000dwh.LIZIZ(r1, r0)
            if (r0 == 0) goto L92
        L8c:
            r0 = 1
        L8d:
            if (r6 == 0) goto Laa
            if (r0 != 0) goto Laa
            return r3
        L92:
            r0 = 0
            goto L8d
        L94:
            if (r4 == 0) goto La8
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.h
            if (r0 == 0) goto L9e
            java.lang.String r1 = r0.getAid()
        L9e:
            boolean r0 = r4.equals(r1)
            if (r0 == 0) goto La8
            goto L5c
        La5:
            r4 = r1
            goto L1b
        La8:
            r6 = 0
            goto L5d
        Laa:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1073930dwa.shouldShow(com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }

    @Override // X.C1073940dwb, X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            this.p.LIZ = shouldShow((VideoItemParams) qModel);
        }
    }
}
