package X;

import Y.AConsumerS101S0100000_14;
import android.app.Activity;
import android.view.View;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.home.entity.FansClubBubbleConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC600370NZw extends PopupWindow implements View.OnClickListener, InterfaceC601020Naz {
    public final Activity a;
    public String b;
    public FansClubBubbleConfig c;
    public View d;
    public Function0<Unit> e;
    public Function0<Unit> f;
    public View g;
    public C599000NUp h;

    @Override // X.InterfaceC601020Naz
    public final void LJIIL() {
        int i;
        int iLIZIZ;
        View view = this.g;
        if (view != null && view.getApplicationWindowToken() != null) {
            C599000NUp c599000NUp = this.h;
            if (c599000NUp != null) {
                i = c599000NUp.LIZ;
                iLIZIZ = c599000NUp.LIZIZ;
            } else {
                i = 0;
                iLIZIZ = C357840Dtj.LIZIZ(11);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, view, i, iLIZIZ, 8388613);
            FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(this.a);
            if (fragmentActivityFindFragmentActivity != null) {
                C600710NaU.LIZ.LIZ(fragmentActivityFindFragmentActivity).LIZLLL();
                final Disposable disposableSubscribe = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS888S0100000_4(new ALambdaS539S0200000_14(this, (ViewOnClickListenerC600370NZw) new ALambdaS838S0100000_7(fragmentActivityFindFragmentActivity, 1024), (Function0<Unit>) 99), (Function0<Unit>) 80), 58), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(161), 58), new Action() { // from class: X.0Na0
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
                FragmentActivity fragmentActivityFindFragmentActivity2 = ECUIExtensionsKt.findFragmentActivity(this.a);
                if (fragmentActivityFindFragmentActivity2 != null) {
                    fragmentActivityFindFragmentActivity2.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.03Vt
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
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC600370NZw(Activity activity) {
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
            OperateMonitor.onClick(view, ViewOnClickListenerC600370NZw.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(ViewOnClickListenerC600370NZw viewOnClickListenerC600370NZw, View v) {
        viewOnClickListenerC600370NZw.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (!C362780E4b.LIZ(v.getId())) {
            String str = viewOnClickListenerC600370NZw.b;
            if (str != null) {
                ECRouterService.INSTANCE.openSchema(viewOnClickListenerC600370NZw.a, str);
            }
            Function0<Unit> function0 = viewOnClickListenerC600370NZw.e;
            if (function0 != null) {
                function0.invoke();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(viewOnClickListenerC600370NZw);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC600370NZw.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.v.ECStoreBubblePrompt", "com_bytedance_android_shopping_store_home_view_ECStoreBubblePrompt_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
