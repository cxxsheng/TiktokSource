package X;

import Y.ACListenerS42S0100000_4;
import Y.ACListenerS65S0100000_28;
import Y.AConsumerS106S0100000_19;
import Y.AObjectS165S0100000_28;
import Y.AUListenerS212S0100000_28;
import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.ab.BottomActionReverseConfig;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0l7R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349740l7R extends AbstractC1079860e69 {
    public ViewGroup a;
    public LottieAnimationView b;
    public DmtTextView c;
    public ImageView d;
    public Aweme e;
    public Disposable f;
    public boolean g;
    public final RunnableC1349760l7T h = new Runnable() { // from class: X.0l7T
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.W();
        }
    };
    public final RunnableC1349730l7Q i = new Runnable() { // from class: X.0l7Q
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.getClass();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_music_collection_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.music.FeedMusicCollectPresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.music.FeedMusicCollectPresenter", "mobEntranceShow", "()V", "0");
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            C1349740l7R c1349740l7R = this.a;
            valueAnimatorOfFloat.setDuration(250L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS212S0100000_28(c1349740l7R, 11));
            valueAnimatorOfFloat.start();
            LottieAnimationView lottieAnimationView = this.a.b;
            ViewGroup viewGroup = null;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLottie");
                lottieAnimationView = null;
            }
            lottieAnimationView.setVisibility(8);
            DmtTextView dmtTextView = this.a.c;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mText");
                dmtTextView = null;
            }
            dmtTextView.setVisibility(0);
            DmtTextView dmtTextView2 = this.a.c;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mText");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(this.a.getQContext().context().getString(R.string.__res_0x7f111b2e));
            ImageView imageView = this.a.d;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mImage");
                imageView = null;
            }
            imageView.setVisibility(0);
            ViewGroup viewGroup2 = this.a.a;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                viewGroup2 = null;
            }
            viewGroup2.setClickable(true);
            String string = this.a.getQContext().context().getString(R.string.__res_0x7f111b2e);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ViewGroup viewGroup3 = this.a.a;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                viewGroup3 = null;
            }
            viewGroup3.setContentDescription(string);
            C1349740l7R c1349740l7R2 = this.a;
            c1349740l7R2.getClass();
            ViewGroup viewGroup4 = c1349740l7R2.a;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                viewGroup4 = null;
            }
            C1897210zMS.LIZIZ(viewGroup4, string);
            ViewGroup viewGroup5 = this.a.a;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            } else {
                viewGroup = viewGroup5;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS65S0100000_28(this.a, 38));
        }
    };

    static {
        new Object() { // from class: X.0l7U
        };
    }

    public final boolean X() {
        Music music;
        DspBaseHelper.LJIIJ().LJIIIIZZ();
        C1349750l7S c1349750l7S = C1349750l7S.LIZ;
        Aweme aweme = this.e;
        if (aweme != null) {
            music = aweme.getMusic();
        } else {
            music = null;
        }
        return c1349750l7S.LIZ(music);
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        Aweme aweme = this.e;
        if (aweme != null) {
            aweme.guideBtnShowing = false;
        }
        this.g = false;
    }

    public final void W() {
        DmtTextView dmtTextView = this.c;
        ViewGroup viewGroup = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mText");
            dmtTextView = null;
        }
        if (Intrinsics.areEqual(dmtTextView.getText(), getQContext().context().getString(R.string.__res_0x7f111b2b))) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(getQContext().context(), 4.0f));
            ViewGroup viewGroup2 = this.a;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            } else {
                viewGroup = viewGroup2;
            }
            C10787043q.LIZJ(viewGroup, gradientDrawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f060078), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getQContext().context().getResources(), R.color.__res_0x7f060156), 250L);
            this.g = true;
        }
    }

    public final void V() {
        LottieAnimationView lottieAnimationView = this.b;
        ViewGroup viewGroup = null;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottie");
            lottieAnimationView = null;
        }
        lottieAnimationView.setVisibility(0);
        LottieAnimationView lottieAnimationView2 = this.b;
        if (lottieAnimationView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottie");
            lottieAnimationView2 = null;
        }
        lottieAnimationView2.cancelAnimation();
        LottieAnimationView lottieAnimationView3 = this.b;
        if (lottieAnimationView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottie");
            lottieAnimationView3 = null;
        }
        lottieAnimationView3.setFrame(0);
        DmtTextView dmtTextView = this.c;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mText");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(8);
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mText");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(getQContext().context().getString(R.string.__res_0x7f111b2b));
        ImageView imageView = this.d;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImage");
            imageView = null;
        }
        imageView.setVisibility(8);
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup2 = null;
        }
        viewGroup2.setClickable(true);
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup3 = null;
        }
        viewGroup3.setContentDescription(getQContext().context().getString(R.string.__res_0x7f111b2b));
        ViewGroup viewGroup4 = this.a;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
        } else {
            viewGroup = viewGroup4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS42S0100000_4(this, 275));
    }

    public final void T() {
        String aid;
        String mid;
        String mid2;
        String aid2;
        Music music;
        Music music2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        Aweme aweme = this.e;
        ImageView imageView = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", aid);
        Aweme aweme2 = this.e;
        if (aweme2 != null && (music2 = aweme2.getMusic()) != null) {
            mid = music2.getMid();
        } else {
            mid = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", mid);
        eventMapBuilderNewBuilder.appendParam("is_enter_mini", C0IIE.LIZ(X()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_song", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.music.FeedMusicCollectPresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.music.FeedMusicCollectPresenter", "mobCollectClick", "()V", "0");
        IDspApiHelper iDspApiHelperCreateIDspApiHelperbyMonsterPlugin = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false);
        Aweme aweme3 = this.e;
        if (aweme3 != null && (music = aweme3.getMusic()) != null) {
            mid2 = music.getMid();
        } else {
            mid2 = null;
        }
        Aweme aweme4 = this.e;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        } else {
            aid2 = null;
        }
        this.f = iDspApiHelperCreateIDspApiHelperbyMonsterPlugin.LJIIJ(1, 26, mid2, aid2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS912S0100000_28(this, 116), 135), new AConsumerS106S0100000_19((Function1) new ALambdaS912S0100000_28(this, 117), 135));
        ViewGroup viewGroup = this.a;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup = null;
        }
        viewGroup.setBackgroundResource(R.drawable.__res_0x7f0812e9);
        String string = getQContext().context().getString(R.string.__res_0x7f111a19);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ViewGroup viewGroup2 = this.a;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup2 = null;
        }
        viewGroup2.setContentDescription(string);
        ViewGroup viewGroup3 = this.a;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayout");
            viewGroup3 = null;
        }
        C1897210zMS.LIZIZ(viewGroup3, string);
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottie");
            lottieAnimationView = null;
        }
        lottieAnimationView.setVisibility(0);
        U(true);
        DmtTextView dmtTextView = this.c;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mText");
            dmtTextView = null;
        }
        dmtTextView.setVisibility(8);
        DmtTextView dmtTextView2 = this.c;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mText");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(getQContext().context().getString(R.string.__res_0x7f111a19));
        ImageView imageView2 = this.d;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImage");
        } else {
            imageView = imageView2;
        }
        imageView.setVisibility(8);
        C559490LqC.LIZIZ(30L);
    }

    public final void U(boolean z) {
        float f;
        int i;
        float f2 = 0.55f;
        if (z) {
            i = R.string.__res_0x7f111b2b;
            f2 = 0.0f;
            f = 0.55f;
        } else {
            f = 1.0f;
            i = R.string.__res_0x7f111a19;
        }
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLottie");
            lottieAnimationView = null;
        }
        lottieAnimationView.setMinAndMaxProgress(f2, f);
        lottieAnimationView.playAnimation();
        lottieAnimationView.setContentDescription(lottieAnimationView.getResources().getString(i));
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObjectS165S0100000_28(this, 48));
    }

    @Override // X.InterfaceC816740Vu9
    public final boolean shouldShow(VideoItemParams videoItemParams) {
        Music music;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        String eventType = videoItemParams.getEventType();
        Aweme aweme = videoItemParams.getAweme();
        if (BottomActionReverseConfig.LIZIZ(aweme, getDelegate().LIZ(videoItemParams), eventType, null) || aweme == null || !Intrinsics.areEqual(aweme.showMusicCollectButton, Boolean.TRUE) || aweme == null || (music = aweme.getMusic()) == null || music.isCollected()) {
            return false;
        }
        return true;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicCollectEvent(C1335550kkY event) {
        String mid;
        Music music;
        Intrinsics.checkNotNullParameter(event, "event");
        String musicId = event.LIZIZ.getMusicId();
        Aweme aweme = this.e;
        LottieAnimationView lottieAnimationView = null;
        if (aweme != null && (music = aweme.getMusic()) != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        if (Intrinsics.areEqual(musicId, mid) && event.LIZ == 0) {
            V();
            W();
            LottieAnimationView lottieAnimationView2 = this.b;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLottie");
                lottieAnimationView2 = null;
            }
            lottieAnimationView2.cancelAnimation();
            LottieAnimationView lottieAnimationView3 = this.b;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLottie");
            } else {
                lottieAnimationView = lottieAnimationView3;
            }
            lottieAnimationView.setFrame(0);
        }
    }

    @Override // X.AbstractC1079860e69, X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (qModel instanceof VideoItemParams) {
            VideoItemParams videoItemParams = (VideoItemParams) qModel;
            if (videoItemParams.getAweme() != null) {
                EventBusWrapper.register(this);
                this.e = videoItemParams.getAweme();
                ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.l___res_0x7f0a5337).view();
                this.a = viewGroup;
                ViewGroup viewGroup2 = null;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                    viewGroup = null;
                }
                viewGroup.setBackgroundResource(R.drawable.__res_0x7f0812e9);
                ViewGroup viewGroup3 = this.a;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                    viewGroup3 = null;
                }
                UIUtils.updateLayout(viewGroup3, (int) UIUtils.dip2Px(getQContext().context(), 263.0f), (int) UIUtils.dip2Px(getQContext().context(), 34.0f));
                ViewGroup viewGroup4 = this.a;
                if (viewGroup4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLayout");
                } else {
                    viewGroup2 = viewGroup4;
                }
                viewGroup2.setVisibility(0);
                this.b = (LottieAnimationView) getQuery().find(R.id.p8y).view();
                this.c = (DmtTextView) getQuery().find(R.id._1yn_res_0x7f0ab5a2).view();
                this.d = (ImageView) getQuery().find(R.id.arrow).view();
                V();
            }
        }
    }
}
