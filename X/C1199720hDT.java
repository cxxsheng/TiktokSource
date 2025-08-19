package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS4S0300000_2;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS164S0100000_26;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.search.mob.PhotoSearchCancelMobEvent;
import com.ss.android.ugc.aweme.search.vision.loading.view.LoadingBgAnimationView;
import com.ss.android.ugc.aweme.search.vision.loading.view.LoadingLottieView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hDT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199720hDT extends AmeBaseFragment {
    public LoadingLottieView c;
    public TextView d;
    public boolean e;
    public String g;
    public String h;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public View f3055m;
    public boolean n;
    public final ValueAnimator p;
    public boolean f = true;
    public float o = 0.05f;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/loading/fragment/SearchLoadingFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchLoadingFragment";
    }

    public C1199720hDT() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.34f);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0100000_26(this, 0));
        this.p = valueAnimatorOfFloat;
    }

    public final void vV() {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        if (this.e && this.f && !this.n) {
            LoadingLottieView loadingLottieView = this.c;
            if (loadingLottieView != null && (lottieAnimationView2 = loadingLottieView.a) != null) {
                lottieAnimationView2.playAnimation();
            }
            LoadingLottieView loadingLottieView2 = this.c;
            if (loadingLottieView2 != null) {
                loadingLottieView2.setVisibility(0);
            }
            TextView textView = this.d;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            }
            return;
        }
        LoadingLottieView loadingLottieView3 = this.c;
        if (loadingLottieView3 != null && (lottieAnimationView = loadingLottieView3.a) != null) {
            lottieAnimationView.cancelAnimation();
        }
        LoadingLottieView loadingLottieView4 = this.c;
        if (loadingLottieView4 != null) {
            loadingLottieView4.setVisibility(8);
        }
        TextView textView2 = this.d;
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
    }

    public final boolean uV(Function0<Unit> retry) {
        Window window;
        Intrinsics.checkNotNullParameter(retry, "retry");
        if (!NetworkUtils.isNetworkAvailable(getContext())) {
            View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d3187, null);
            AlertDialog alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow = GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(getActivity()).setView(viewInflate).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0LmO
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    FragmentActivity activity = this.a.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }));
            Context context = getContext();
            if (context != null && (window = alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow.getWindow()) != null) {
                window.setBackgroundDrawable(new BitmapDrawable());
                window.setLayout(UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 96.0f)), window.getAttributes().height);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_cancel), new ACListenerS40S0100000_2(this, 3));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x73), new ACListenerS4S0300000_2(alertDialogCom_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow, this, retry, 0));
            this.o = 0.94f;
            View view = this.f3055m;
            if (view != null) {
                view.setAlpha(0.94f);
            }
            this.f = false;
        } else {
            this.o = 0.05f;
            View view2 = this.f3055m;
            if (view2 != null) {
                view2.setAlpha(0.05f);
            }
            this.f = true;
        }
        vV();
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.g = activity.getIntent().getStringExtra("enter_method");
            this.h = activity.getIntent().getStringExtra("enter_from");
            this.j = activity.getIntent().getStringExtra("enter_from_second");
            this.k = activity.getIntent().getStringExtra("search_channel");
            this.l = activity.getIntent().getStringExtra("search_entrance");
        }
        final LoadingLottieView loadingLottieView = (LoadingLottieView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lottie_view);
        this.c = loadingLottieView;
        if (loadingLottieView != null) {
            if (C1198550hBa.LIZ(this.k, this.l)) {
                LottieAnimationView lottieAnimationView2 = loadingLottieView.a;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setAnimation("lottie/commodity_photo_search_loading_v2.json");
                }
                LottieAnimationView lottieAnimationView3 = loadingLottieView.a;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.043A
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LoadingBgAnimationView loadingBgAnimationView = loadingLottieView.b;
                            if (loadingBgAnimationView != null) {
                                loadingBgAnimationView.LIZIZ();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LoadingBgAnimationView loadingBgAnimationView = loadingLottieView.b;
                            if (loadingBgAnimationView != null) {
                                ViewExtensionsKt.LJIIIIZZ(loadingBgAnimationView);
                            }
                            LoadingBgAnimationView loadingBgAnimationView2 = loadingLottieView.b;
                            if (loadingBgAnimationView2 != null) {
                                loadingBgAnimationView2.LIZIZ();
                            }
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            LoadingBgAnimationView loadingBgAnimationView = loadingLottieView.b;
                            if (loadingBgAnimationView != null) {
                                ViewExtensionsKt.makeGone(loadingBgAnimationView);
                            }
                            LoadingBgAnimationView loadingBgAnimationView2 = loadingLottieView.b;
                            if (loadingBgAnimationView2 != null) {
                                Animator animator = loadingBgAnimationView2.b;
                                if (animator != null) {
                                    animator.cancel();
                                }
                                Animator animator2 = loadingBgAnimationView2.c;
                                if (animator2 != null) {
                                    animator2.cancel();
                                }
                            }
                        }
                    });
                }
            } else {
                LottieAnimationView lottieAnimationView4 = loadingLottieView.a;
                if (lottieAnimationView4 != null) {
                    lottieAnimationView4.setAnimation("lottie/commodity_photo_search_loading.json");
                }
            }
        }
        LoadingLottieView loadingLottieView2 = this.c;
        if (loadingLottieView2 != null && (lottieAnimationView = loadingLottieView2.a) != null) {
            lottieAnimationView.playAnimation();
        }
        if (C1198550hBa.LIZ(this.k, this.l)) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1ul_res_0x7f0ab500);
        } else {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1uk_res_0x7f0ab4ff);
        }
        this.d = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tao);
        this.f3055m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(this.o);
        }
        String str = this.h;
        String str2 = this.j;
        String str3 = this.g;
        PhotoSearchCancelMobEvent.CancelTabShow cancelTabShow = new PhotoSearchCancelMobEvent.CancelTabShow();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        cancelTabShow.LJ("enter_from", str, c8398039t);
        if (Intrinsics.areEqual(str, "search_order_center")) {
            cancelTabShow.LIZLLL("enter_from_second", str2);
        }
        cancelTabShow.LJ("photo_source", str3, c8398039t);
        cancelTabShow.post();
        TextView textView2 = this.d;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS50S0100000_13(this, 0));
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            String str4 = this.l;
            if (str4 == null && (str4 = this.j) == null) {
                str4 = "";
            }
            if (C1200190hEE.LIZ(str4)) {
                C979103lS.LIZ(C1181570gkC.LIZ(activity2).f12183m, activity2, new AObjectS164S0100000_26(this, 2));
            } else {
                C979103lS.LIZ(C1181550gkA.LIZ(activity2).l, activity2, new AObjectS164S0100000_26(this, 3));
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff8, viewGroup, false);
    }
}
