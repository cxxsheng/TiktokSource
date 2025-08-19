package X;

import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import Y.AUListenerS0S0100002_1;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.photos.mob.PlayFinishObserveParam;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tKS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665330tKS extends QPresenter {
    public CommonHorizonView a;
    public IPinchViewModel b;
    public boolean c;
    public boolean d;
    public C1080670e7S e;
    public FragmentActivity f;
    public ValueAnimator g;
    public int h;
    public int i;
    public int j;
    public C1665340tKT k;
    public final ViewOnLongClickListenerC2155508Pu l = new View.OnLongClickListener() { // from class: X.08Pu
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC2155508Pu.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(ViewOnLongClickListenerC2155508Pu viewOnLongClickListenerC2155508Pu, View view) {
            boolean z;
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(viewOnLongClickListenerC2155508Pu.toString());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.f.pho.sli9.AdSlidePhotoPresenter$mLongClickListener$1", "com_ss_android_ugc_aweme_commercialize_feed_photo_slide_AdSlidePhotoPresenter$mLongClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            C1665330tKS c1665330tKS = viewOnLongClickListenerC2155508Pu.a;
            if (c1665330tKS.c) {
                z = false;
            } else {
                IPinchViewModel iPinchViewModel = c1665330tKS.b;
                if (iPinchViewModel != null) {
                    iPinchViewModel.Tx(true);
                }
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (boolValueOf != null) {
                return boolValueOf.booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };

    /* renamed from: m, reason: collision with root package name */
    public final C1665350tKU f3600m = new ViewPager.SimpleOnPageChangeListener() { // from class: X.0tKU
        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        public final void onPageScrollStateChanged(int i) {
            AwemeRawAd awemeRawAdLIZIZ;
            Aweme aweme;
            if (i != 0) {
                if (i == 1) {
                    C1665330tKS c1665330tKS = this.a;
                    c1665330tKS.d = true;
                    c1665330tKS.i = c1665330tKS.h;
                    return;
                }
                return;
            }
            C1665330tKS c1665330tKS2 = this.a;
            if (c1665330tKS2.d && c1665330tKS2.h == c1665330tKS2.i) {
                C1665340tKT c1665340tKT = c1665330tKS2.k;
                if (c1665340tKT != null && (aweme = c1665340tKT.a) != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                C1573830qws.LIZ(awemeRawAdLIZIZ, "still", this.a.i);
            }
            this.a.d = false;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
        @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onPageSelected(int r5) {
            /*
                r4 = this;
                X.0tKS r0 = r4.a
                r0.getClass()
                X.0tKS r1 = r4.a
                int r0 = r1.h
                r3 = 0
                if (r0 == r5) goto L23
                if (r0 >= r5) goto L67
                java.lang.String r2 = "right"
            L10:
                X.0tKT r0 = r1.k
                if (r0 == 0) goto L65
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.a
                if (r0 == 0) goto L65
                com.ss.android.ugc.aweme.feed.model.AwemeRawAd r1 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            L1c:
                X.0tKS r0 = r4.a
                int r0 = r0.h
                X.C1573830qws.LIZ(r1, r2, r0)
            L23:
                X.0tKS r0 = r4.a
                r0.h = r5
                X.0t6d r2 = new X.0t6d
                X.0tKT r0 = r0.k
                if (r0 == 0) goto L62
                java.lang.String r1 = r0.e
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.a
                if (r0 == 0) goto L63
                java.lang.String r0 = r0.getAid()
            L37:
                r2.<init>(r1, r0, r5)
                com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r2)
                X.0tKS r1 = r4.a
                int r0 = r1.j
                int r0 = r0 + (-1)
                if (r5 != r0) goto L61
                X.0tKT r0 = r1.k
                if (r0 == 0) goto L51
                com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.a
                if (r0 == 0) goto L51
                com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            L51:
                java.lang.String r0 = "slide"
                X.12Zc r2 = X.C1573830qws.LIZIZ(r3, r0)
                java.lang.String r1 = "refer"
                java.lang.String r0 = "image_over"
                r2.LIZLLL(r0, r1)
                r2.LJIIIZ()
            L61:
                return
            L62:
                r1 = r3
            L63:
                r0 = r3
                goto L37
            L65:
                r1 = r3
                goto L1c
            L67:
                java.lang.String r2 = "left"
                goto L10
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1665350tKU.onPageSelected(int):void");
        }
    };

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        CommonHorizonView commonHorizonView = this.a;
        if (commonHorizonView != null) {
            commonHorizonView.unbind();
        }
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1665340tKT c1665340tKT;
        int size;
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        Bitmap bitmap;
        Integer num;
        boolean z;
        Fragment fragment;
        Fragment fragment2;
        String str;
        Aweme aweme;
        QUIManager uiManager;
        QUIManager uiManager2;
        String str2;
        Aweme aweme2;
        List<ImageUrlStruct> list;
        Context context = getQContext().context();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.f = (FragmentActivity) context;
        if (qModel instanceof C1665340tKT) {
            c1665340tKT = (C1665340tKT) qModel;
        } else {
            c1665340tKT = null;
        }
        this.k = c1665340tKT;
        if (c1665340tKT != null && (aweme2 = c1665340tKT.a) != null && (list = aweme2.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        this.j = size;
        C1665340tKT c1665340tKT2 = this.k;
        if (c1665340tKT2 != null) {
            i = c1665340tKT2.b;
        } else {
            i = 0;
        }
        this.h = i;
        Object objContext = getQContext().context();
        Intrinsics.checkNotNull(objContext, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        this.e = (C1080670e7S) new ViewModelProvider((ViewModelStoreOwner) objContext).get(C1080670e7S.class);
        C1665340tKT c1665340tKT3 = this.k;
        if (c1665340tKT3 != null && (str2 = c1665340tKT3.f) != null) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            FragmentActivity fragmentActivity = this.f;
            if (fragmentActivity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                fragmentActivity = null;
            }
            this.b = feedPinchService.getPinchViewModel(fragmentActivity, str2);
        }
        IPinchViewModel iPinchViewModel = this.b;
        if (iPinchViewModel != null) {
            FragmentActivity fragmentActivity2 = this.f;
            if (fragmentActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                fragmentActivity2 = null;
            }
            iPinchViewModel.TI0(fragmentActivity2, new AObjectS162S0100000_24(this, 57));
        }
        Fragment fragment3 = getQContext().getUiManager().getFragment();
        if (fragment3 != null) {
            PhotosService photosService = PhotosService.LIZIZ;
            FragmentActivity fragmentActivity3 = this.f;
            if (fragmentActivity3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("activity");
                fragmentActivity3 = null;
            }
            photosService.LJJLIIIJLJLI(new PlayFinishObserveParam(fragmentActivity3, fragment3, new ALambdaS917S0100000_33(this, BuildConfig.VERSION_CODE), new ALambdaS864S0100000_33(this, 194), null, false));
        }
        ViewGroup.LayoutParams layoutParams = getView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        C1665340tKT c1665340tKT4 = this.k;
        if (c1665340tKT4 != null) {
            i2 = c1665340tKT4.k;
        } else {
            i2 = 0;
        }
        layoutParams2.bottomMargin = i2;
        if (c1665340tKT4 != null) {
            i3 = c1665340tKT4.j;
        } else {
            i3 = 0;
        }
        layoutParams2.topMargin = i3;
        if (c1665340tKT4 != null) {
            f = c1665340tKT4.k;
            f2 = c1665340tKT4.j;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        if (f != 0.0f || f2 != 0.0f) {
            ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(0.65f, 0.0f, 0.35f, 1.0f));
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS0S0100002_1(f, f2, this, 0));
            this.g = valueAnimatorOfFloat;
        }
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.DETAIL);
        C1665340tKT c1665340tKT5 = this.k;
        if (c1665340tKT5 != null) {
            i4 = c1665340tKT5.b;
        } else {
            i4 = 0;
        }
        builder.initPosition(i4);
        builder.dragEnabled(true);
        C1665340tKT c1665340tKT6 = this.k;
        if (c1665340tKT6 != null) {
            bitmap = c1665340tKT6.c;
        } else {
            bitmap = null;
        }
        builder.bitmap(bitmap);
        builder.showInnerProgressBar(false);
        builder.showStickerTag(true);
        builder.enterForceMobSlide(false);
        C1665340tKT c1665340tKT7 = this.k;
        if (c1665340tKT7 != null) {
            num = c1665340tKT7.g;
        } else {
            num = null;
        }
        builder.pageType(num);
        builder.playMobType(PlayMobType.ACTIVE);
        C1665340tKT c1665340tKT8 = this.k;
        if (c1665340tKT8 != null) {
            z = c1665340tKT8.d;
        } else {
            z = false;
        }
        builder.autoPlay(z);
        builder.stopByDrag(true);
        builder.enableLoopPlay(false);
        builder.pinchEnabled(true);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        QContext qContext = getQContext();
        if (qContext != null && (uiManager2 = qContext.getUiManager()) != null) {
            fragment = uiManager2.getFragment();
        } else {
            fragment = null;
        }
        commonHorizonParams.setFragment(fragment);
        QContext qContext2 = getQContext();
        if (qContext2 != null && (uiManager = qContext2.getUiManager()) != null) {
            fragment2 = uiManager.getFragment();
        } else {
            fragment2 = null;
        }
        commonHorizonParams.setLifecycleOwner(fragment2);
        commonHorizonParams.LJJIIZ = getQContext();
        C1665340tKT c1665340tKT9 = this.k;
        if (c1665340tKT9 != null) {
            str = c1665340tKT9.f;
        } else {
            str = null;
        }
        commonHorizonParams.setEventType(str);
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(87));
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        View view = getView();
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
        CommonHorizonView commonHorizonView = new CommonHorizonView((ViewGroup) view, commonHorizonParams);
        this.a = commonHorizonView;
        commonHorizonView.D.LJIIJJI = new ACListenerS61S0100000_24(this, 75);
        commonHorizonView.addOnPageChangeListener(this.f3600m);
        CommonHorizonView commonHorizonView2 = this.a;
        if (commonHorizonView2 != null) {
            commonHorizonView2.setLongClickListener(this.l);
        }
        CommonHorizonView commonHorizonView3 = this.a;
        if (commonHorizonView3 != null) {
            C1665340tKT c1665340tKT10 = this.k;
            if (c1665340tKT10 != null) {
                aweme = c1665340tKT10.a;
            } else {
                aweme = null;
            }
            commonHorizonView3.bind(new CommonHorizonModel(aweme, null, 6));
        }
        ValueAnimator valueAnimator = this.g;
        if (valueAnimator != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new Animator.AnimatorListener() { // from class: X.0tKV
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    Intrinsics.checkNotNullParameter(animator, "animator");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    CommonHorizonView commonHorizonView4;
                    Intrinsics.checkNotNullParameter(animator, "animator");
                    C1665330tKS c1665330tKS = this.a;
                    C1665340tKT c1665340tKT11 = c1665330tKS.k;
                    if (c1665340tKT11 != null && c1665340tKT11.d && (commonHorizonView4 = c1665330tKS.a) != null) {
                        IPlayController.DefaultImpls.startLoop$default(commonHorizonView4, false, 1, null);
                    }
                }
            });
            valueAnimator.start();
        }
    }
}
