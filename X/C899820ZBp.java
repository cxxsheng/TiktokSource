package X;

import Y.ACListenerS58S0100000_21;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.app.ComponentActivity;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchMuteExperiment;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.ButtonInfo;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener;
import com.ss.android.ugc.aweme.mute.api.MuteModeService;
import com.ss.android.ugc.aweme.search.mob.mute.SearchMuteIconShowMobEvent;
import com.ss.android.ugc.aweme.search.mute.SearchMutePresenter;
import com.ss.android.ugc.aweme.search.utils.SearchCommonTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899820ZBp extends FrameLayout {
    public TextView a;
    public ImageView b;
    public CardView c;
    public IMuteModeChangeListener d;
    public final Lazy e;
    public String f;
    public boolean g;
    public C1163970gHo h;
    public Activity i;
    public String j;
    public HandlerC276560Alv k;

    public final Activity getActivityContext() {
        return this.i;
    }

    public final ImageView getButtonMuteIv() {
        return this.b;
    }

    public final TextView getButtonMuteTv() {
        return this.a;
    }

    public final String getButtonStatus() {
        return this.f;
    }

    public final IMuteModeChangeListener getMuteListener() {
        return this.d;
    }

    public final CardView getSearchMuteViewContainer() {
        return this.c;
    }

    public final C1163970gHo getSearchMuteViewModel() {
        return this.h;
    }

    public final boolean getShouldHide() {
        return this.g;
    }

    public final String getTabName() {
        return this.j;
    }

    public final float getButtonWidth() {
        if (Intrinsics.areEqual(this.f, "ui_spread")) {
            return 112.0f;
        }
        return 44.0f;
    }

    public final SearchMutePresenter getSearchMutePresenter() {
        return (SearchMutePresenter) this.e.getValue();
    }

    public final int getMuteIvImageResource() {
        if (SearchMuteExperiment.LIZ()) {
            getSearchMutePresenter().getClass();
            if (SearchMutePresenter.LIZ()) {
                return R.drawable.__res_0x7f082edf;
            }
        }
        if (SearchMuteExperiment.LIZJ()) {
            getSearchMutePresenter().getClass();
            if (!SearchMutePresenter.LIZ()) {
                return R.drawable.__res_0x7f082ee4;
            }
        }
        return R.drawable.__res_0x7f082edf;
    }

    public final void LIZJ() {
        ViewGroup.LayoutParams layoutParams;
        ImageView imageView = this.b;
        if (imageView != null) {
            imageView.setImageResource(getMuteIvImageResource());
        }
        if (Intrinsics.areEqual(this.f, "ui_fold")) {
            TextView textView = this.a;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ImageView imageView2 = this.b;
            ViewGroup.MarginLayoutParams marginLayoutParams = null;
            if (imageView2 != null) {
                layoutParams = imageView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginStart((int) UIUtils.dip2Px(getContext(), 12.0f));
            }
            ImageView imageView3 = this.b;
            if (imageView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, marginLayoutParams);
            }
        }
        TextView textView2 = this.a;
        if (textView2 != null) {
            textView2.setText(getMuteTvText());
        }
    }

    public final String getMuteTvText() {
        if (SearchMuteExperiment.LIZ()) {
            getSearchMutePresenter().getClass();
            if (SearchMutePresenter.LIZ()) {
                return getContext().getResources().getString(R.string.__res_0x7f11793e);
            }
        }
        if (SearchMuteExperiment.LIZJ()) {
            getSearchMutePresenter().getClass();
            if (!SearchMutePresenter.LIZ()) {
                return getContext().getResources().getString(R.string.__res_0x7f117940);
            }
            return null;
        }
        return null;
    }

    public final void setActivityContext(Activity activity) {
        this.i = activity;
    }

    public final void setButtonMuteIv(ImageView imageView) {
        this.b = imageView;
    }

    public final void setButtonMuteTv(TextView textView) {
        this.a = textView;
    }

    public final void setMuteListener(IMuteModeChangeListener iMuteModeChangeListener) {
        this.d = iMuteModeChangeListener;
    }

    public final void setSearchMuteViewContainer(CardView cardView) {
        this.c = cardView;
    }

    public final void setSearchMuteViewModel(C1163970gHo c1163970gHo) {
        this.h = c1163970gHo;
    }

    public final void setShouldHide(boolean z) {
        this.g = z;
    }

    public final void setTabName(String str) {
        this.j = str;
    }

    public final void setButtonStatus(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    public final void LIZIZ(String buttonStatus) {
        Intrinsics.checkNotNullParameter(buttonStatus, "buttonStatus");
        if (Intrinsics.areEqual(buttonStatus, "ui_spread")) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setAlpha(1.0f);
                return;
            }
            return;
        }
        ImageView imageView2 = this.b;
        if (imageView2 == null) {
            return;
        }
        imageView2.setAlpha(0.75f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mut.SearchMuteView", "com_ss_android_ugc_aweme_discover_ui_feedcontainer_mute_SearchMuteView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZLLL(C899820ZBp c899820ZBp) {
        int marginStart;
        if (Intrinsics.areEqual(c899820ZBp.f, "ui_spread")) {
            TextView textView = c899820ZBp.a;
            if (textView != null) {
                textView.setVisibility(8);
            }
            CardView cardView = c899820ZBp.c;
            if (cardView != null) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(cardView.getWidth(), (int) UIUtils.dip2Px(c899820ZBp.getContext(), 44.0f));
                valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1((Object) cardView, 116));
                valueAnimatorOfInt.setDuration(500L);
                valueAnimatorOfInt.start();
            }
            ImageView imageView = c899820ZBp.b;
            if (imageView != null) {
                int[] iArr = new int[2];
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginStart = MarginLayoutParamsCompat.getMarginStart((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    marginStart = 0;
                }
                iArr[0] = marginStart;
                iArr[1] = (int) UIUtils.dip2Px(c899820ZBp.getContext(), 12.0f);
                ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iArr);
                valueAnimatorOfInt2.addUpdateListener(new AUListenerS189S0100000_1(imageView, 117));
                valueAnimatorOfInt2.setDuration(500L);
                valueAnimatorOfInt2.start();
            }
            c899820ZBp.f = "ui_fold";
            c899820ZBp.LIZIZ("ui_fold");
        }
    }

    public final void LIZ(C898510Z6o c898510Z6o, boolean z) {
        BottomBarConfig bottomBarConfigLIZIZ;
        C1163970gHo c1163970gHo;
        NextLiveData<Boolean> nextLiveData;
        float f;
        ButtonInfo buttonInfo;
        if (!this.g) {
            if (c898510Z6o != null) {
                bottomBarConfigLIZIZ = C898070Z4w.LIZIZ(c898510Z6o);
            } else {
                bottomBarConfigLIZIZ = null;
            }
            boolean z2 = true;
            if ((bottomBarConfigLIZIZ == null || (((buttonInfo = bottomBarConfigLIZIZ.getButtonInfo()) == null || !buttonInfo.isShow()) && !bottomBarConfigLIZIZ.isShow())) && (((c1163970gHo = this.h) == null || (nextLiveData = c1163970gHo.a) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) && !z)) {
                z2 = false;
            }
            CardView cardView = this.c;
            if (cardView != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), getButtonWidth()), (int) UIUtils.dip2Px(getContext(), 44.0f));
                layoutParams.gravity = 85;
                Context context = getContext();
                if (z2) {
                    f = 120.0f;
                } else {
                    f = 70.0f;
                }
                layoutParams.bottomMargin = (int) UIUtils.dip2Px(context, f);
                layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 18.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(cardView, layoutParams);
            }
            LIZJ();
            setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C899820ZBp(Context context, Fragment fragment) throws Throwable {
        CardView cardView;
        TextView textView;
        String str;
        ComponentActivity componentActivity;
        NextLiveData<Boolean> nextLiveData;
        String str2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(334));
        this.f = "ui_spread";
        if (!this.g) {
            C899850ZBs.LIZ = System.currentTimeMillis();
            Activity activityByContext = ActivityUtil.INSTANCE.getActivityByContext(context);
            this.i = activityByContext;
            Lazy lazy = SearchCommonTools.LIZ;
            TabFeedModel tabFeedModelLIZIZ = SearchCommonTools.LIZIZ((FragmentActivity) activityByContext);
            this.j = (tabFeedModelLIZIZ == null || (str2 = tabFeedModelLIZIZ.tabType) == null) ? "general" : str2;
            if (fragment != null) {
                C1163970gHo c1163970gHo = (C1163970gHo) ViewModelProviders.of(fragment).get(C1163970gHo.class);
                this.h = c1163970gHo;
                if (c1163970gHo != null && (nextLiveData = c1163970gHo.a) != null) {
                    nextLiveData.observe(fragment, new C513790Jyg(new ALambdaS905S0100000_21(this, 111)));
                }
            }
            this.f = Intrinsics.areEqual(this.j, "live") ? "ui_fold" : "ui_spread";
            getSearchMutePresenter().getClass();
            if ((SearchMutePresenter.LIZ() && SearchMuteExperiment.LIZIZ()) || SearchMuteExperiment.LIZJ()) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3184, this, true);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xc__res_0x7f0a98f0);
                } else {
                    cardView = null;
                }
                this.c = cardView;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xc9);
                } else {
                    textView = null;
                }
                this.a = textView;
                this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xc8) : null;
                LIZIZ(this.f);
                String str3 = this.j;
                C899850ZBs.LIZIZ.getClass();
                if (SearchMutePresenter.LIZ()) {
                    str = "on";
                } else {
                    str = "off";
                }
                SearchMuteIconShowMobEvent searchMuteIconShowMobEvent = new SearchMuteIconShowMobEvent();
                searchMuteIconShowMobEvent.LJJIJIIJI("homepage_hot");
                searchMuteIconShowMobEvent.LJLIIIL(str3);
                searchMuteIconShowMobEvent.LJJI("mute_status", str);
                searchMuteIconShowMobEvent.post();
                CardView cardView2 = this.c;
                if (cardView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(cardView2, new ACListenerS58S0100000_21(this, 56));
                }
                MuteModeService muteModeService = MuteModeService.LIZIZ;
                IMuteModeChangeListener iMuteModeChangeListener = this.d;
                if (iMuteModeChangeListener == null) {
                    iMuteModeChangeListener = new IMuteModeChangeListener() { // from class: X.0ZBq
                        @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                        public final void onMuteModeHearVoiceStatusChanged(boolean z) {
                            IMuteModeChangeListener.DefaultImpls.onMuteModeHearVoiceStatusChanged(this, z);
                        }

                        @Override // com.ss.android.ugc.aweme.mute.api.IMuteModeChangeListener
                        public final void onMuteModeStatusChanged(int i) throws Resources.NotFoundException {
                            if (i != 0) {
                                if (i == 1) {
                                    C899850ZBs.LIZ = System.currentTimeMillis();
                                    this.a.getSearchMutePresenter().LIZIZ(this.a.getActivityContext());
                                    this.a.LIZJ();
                                    C899820ZBp.LIZLLL(this.a);
                                    return;
                                }
                                return;
                            }
                            C899850ZBs.LIZ = System.currentTimeMillis();
                            this.a.getSearchMutePresenter().LIZIZ(this.a.getActivityContext());
                            if (SearchMuteExperiment.LIZIZ()) {
                                CardView searchMuteViewContainer = this.a.getSearchMuteViewContainer();
                                if (searchMuteViewContainer != null) {
                                    searchMuteViewContainer.setVisibility(8);
                                }
                                this.a.setShouldHide(true);
                            }
                            this.a.LIZJ();
                            C899820ZBp.LIZLLL(this.a);
                        }
                    };
                    this.d = iMuteModeChangeListener;
                }
                muteModeService.addMuteStatusChangeListener(iMuteModeChangeListener);
                Activity activity = this.i;
                if ((activity instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity) != null) {
                    HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(componentActivity);
                    QmiHandler.setName2(handlerC276560Alv, "SearchMuteView_initHandler_handler");
                    this.k = handlerC276560Alv;
                }
                Runnable runnable = new Runnable() { // from class: X.0ZBr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C899820ZBp.LIZLLL(this.a);
                    }
                };
                HandlerC276560Alv handlerC276560Alv2 = this.k;
                if (handlerC276560Alv2 != null) {
                    handlerC276560Alv2.postDelayed(runnable, 8000L);
                }
                setVisibility(4);
            }
        }
    }
}
