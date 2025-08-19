package com.bytedance.android.ec.window.base.shop;

import X.C06TT;
import X.C0XNL;
import X.C357840Dtj;
import X.C602900Ne1;
import X.C602920Ne3;
import X.C612510NtW;
import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.window.base.common.bubble.WindowBubbleShowStrategy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECWindowBubblePrompt extends PopupWindow implements View.OnClickListener {
    public final Activity a;
    public String b;
    public WindowFansClubBubbleConfig c;
    public View d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public View g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowBubblePrompt(Activity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ECWindowBubblePrompt.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(View view) {
        if (view != null && view.getApplicationWindowToken() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, view, 0, C357840Dtj.LIZIZ(11), 8388613);
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(this.a);
            if (fragmentActivityFindFragmentActivity == null) {
                return;
            }
            C602900Ne1 c602900Ne1LIZ = C602920Ne3.LIZ.LIZ(fragmentActivityFindFragmentActivity);
            if (!((ArrayList) c602900Ne1LIZ.LIZIZ).isEmpty() && c602900Ne1LIZ.LIZ != WindowBubbleShowStrategy.ALL_ONCE) {
                TypeIntrinsics.asMutableCollection(c602900Ne1LIZ.LIZIZ).remove(CollectionsKt___CollectionsKt.firstOrNull((List) c602900Ne1LIZ.LIZIZ));
            }
            final Disposable disposableSubscribe = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(new ALambdaS539S0200000_14(this, (ECWindowBubblePrompt) new ALambdaS845S0100000_14(fragmentActivityFindFragmentActivity, 94), (Function0<Unit>) 20), (Function0<Unit>) 17), 14), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(28), 14), new Action() { // from class: X.0Ne5
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
            FragmentActivity fragmentActivityFindFragmentActivity2 = ECUIExtensionsKt.findFragmentActivity(this.a);
            if (fragmentActivityFindFragmentActivity2 != null) {
                fragmentActivityFindFragmentActivity2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Vs
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestory();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestory() {
                        Disposable disposable = disposableSubscribe;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                    }
                });
            }
        }
    }

    public static void LIZ(ECWindowBubblePrompt eCWindowBubblePrompt, View v) {
        eCWindowBubblePrompt.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C06TT.LIZ(v.getId())) {
            String str = eCWindowBubblePrompt.b;
            if (str != null) {
                ECRouterService.INSTANCE.openSchema(eCWindowBubblePrompt.a, str);
            }
            Function0<Unit> function0 = eCWindowBubblePrompt.e;
            if (function0 != null) {
                function0.invoke();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(eCWindowBubblePrompt);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + eCWindowBubblePrompt.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.sho1.ECWindowBubblePrompt", "com_bytedance_android_ec_window_base_shop_ECWindowBubblePrompt_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZJ(String str, WindowFansClubBubbleConfig windowFansClubBubbleConfig, View view, Function0 function0) {
        String jumpText;
        String jumpTextColor;
        String promptText;
        String promptTextColor;
        String bubbleColor;
        this.b = str;
        this.c = windowFansClubBubbleConfig;
        this.g = view;
        boolean z = true;
        setOutsideTouchable(true);
        setFocusable(true);
        setBackgroundDrawable(new ColorDrawable());
        final Context contextPluginContext = PluginResourcesKt.pluginContext(this.a, true);
        View viewInflate = PluginResourcesKt.inflate(contextPluginContext, R.layout.__res_0x7f0d0f01, null, false);
        WindowFansClubBubbleConfig windowFansClubBubbleConfig2 = this.c;
        if (windowFansClubBubbleConfig2 != null && (bubbleColor = windowFansClubBubbleConfig2.getBubbleColor()) != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            C612510NtW.LJFF(gradientDrawable, GradientDrawable.Orientation.TL_BR);
            gradientDrawable.setCornerRadius(DimensUtilKt.getDpFloat(8));
            setElevation(DimensUtilKt.getDpFloat(8));
            ECColorUtils.INSTANCE.getClass();
            C612510NtW.LJ(gradientDrawable, new int[]{ECColorUtils.LIZ(bubbleColor, -432456892), ECColorUtils.LIZ(bubbleColor, -432456892)});
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h_j_res_0x7f0a3977);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C612510NtW.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, gradientDrawable);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setCornerRadius(DimensUtilKt.getDpFloat(4));
            setElevation(DimensUtilKt.getDpFloat(4));
            C612510NtW.LJ(gradientDrawable2, new int[]{ECColorUtils.LIZ(bubbleColor, -432456892), ECColorUtils.LIZ(bubbleColor, -432456892)});
            final CardView cardView = (CardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h_i_res_0x7f0a3976);
            Intrinsics.checkNotNull(cardView);
            C612510NtW.LIZLLL(cardView, gradientDrawable2);
            cardView.setRotation(45.0f);
            View view2 = this.g;
            if (view2 != null) {
                TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0Ne2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewGroup.MarginLayoutParams marginLayoutParams;
                        View view3 = this.a.g;
                        if (view3 != null) {
                            Context context = contextPluginContext;
                            CardView cardView2 = cardView;
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view3, iArr);
                            int screenWidth = ((ScreenUtils.getScreenWidth(context) - iArr[0]) - view3.getWidth()) + ((view3.getWidth() - C357840Dtj.LIZ(20)) / 2);
                            if (cardView2 != null) {
                                int i = C612510NtW.LIZ;
                                ViewGroup.LayoutParams layoutParams = cardView2.getLayoutParams();
                                if ((layoutParams instanceof FrameLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                    marginLayoutParams.setMarginEnd(screenWidth);
                                }
                            }
                        }
                    }
                });
            }
        }
        WindowFansClubBubbleConfig windowFansClubBubbleConfig3 = this.c;
        if (windowFansClubBubbleConfig3 != null && (promptText = windowFansClubBubbleConfig3.getPromptText()) != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h_f_res_0x7f0a3973);
            textView.setText(promptText);
            WindowFansClubBubbleConfig windowFansClubBubbleConfig4 = this.c;
            if (windowFansClubBubbleConfig4 != null && (promptTextColor = windowFansClubBubbleConfig4.getPromptTextColor()) != null && StringUtilsKt.isNonNullOrEmpty(promptTextColor)) {
                ECColorUtils.INSTANCE.getClass();
                textView.setTextColor(ECColorUtils.LIZ(promptTextColor, ViewCompat.MEASURED_SIZE_MASK));
            }
        }
        WindowFansClubBubbleConfig windowFansClubBubbleConfig5 = this.c;
        if (windowFansClubBubbleConfig5 != null) {
            jumpText = windowFansClubBubbleConfig5.getJumpText();
            if (jumpText != null && !StringsKt__StringsKt.isBlank(jumpText)) {
                z = false;
            }
        } else {
            jumpText = null;
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h_h_res_0x7f0a3975).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h_g_res_0x7f0a3974).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h_e_res_0x7f0a3972).setVisibility(8);
        } else {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.h_g_res_0x7f0a3974);
            textView2.setText(jumpText);
            WindowFansClubBubbleConfig windowFansClubBubbleConfig6 = this.c;
            if (windowFansClubBubbleConfig6 != null && (jumpTextColor = windowFansClubBubbleConfig6.getJumpTextColor()) != null && StringUtilsKt.isNonNullOrEmpty(jumpTextColor)) {
                ECColorUtils.INSTANCE.getClass();
                textView2.setTextColor(ECColorUtils.LIZ(jumpTextColor, 16436757));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, this);
        this.d = viewInflate;
        if (viewInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            viewInflate = null;
        }
        setContentView(viewInflate);
        this.f = null;
        this.e = function0;
    }
}
