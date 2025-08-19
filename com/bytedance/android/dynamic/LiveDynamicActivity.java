package com.bytedance.android.dynamic;

import X.C071K;
import X.C0QIM;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1505605oB;
import X.C947600aep;
import X.C949280ahX;
import X.C949970aie;
import X.InterfaceC948580agP;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.dynamic.LiveDynamicActivity;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.relax.RelaxView;
import com.relax.relaxframework.RelaxInstance;
import com.relax.relaxframework.RxPageImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes35.dex */
public final class LiveDynamicActivity extends AmeActivity {
    public C947600aep<C949280ahX> a;
    public LiveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass b;
    public boolean c = true;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final boolean useNewActivityInOutAnimation() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        C949970aie c949970aie;
        super.onDestroy();
        C947600aep<C949280ahX> c947600aep = this.a;
        if (c947600aep != null && (c949970aie = c947600aep.LIZIZ) != null) {
            c949970aie.LIZ.destroy();
            c949970aie.LIZIZ.getRendererFunction().LJJJJJL();
            c949970aie.LIZIZ.getMediaQuery().LIZ();
        }
        LiveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass liveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass = this.b;
        if (liveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass != null) {
            liveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass.LIZ = null;
        }
        this.b = null;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        Function1<? super Boolean, Unit> function1;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (this.c) {
            this.c = false;
            return;
        }
        LiveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass liveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass = this.b;
        if (liveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass == null || (function1 = liveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass.LIZ) == null) {
            return;
        }
        function1.invoke(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.dy.LiveDynamicActivity", "com_bytedance_android_dynamic_LiveDynamicActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.dy.LiveDynamicActivity", "com_bytedance_android_dynamic_LiveDynamicActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0oTF] */
    /* JADX WARN: Type inference failed for: r2v4, types: [X.12XA] */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final String stringExtra;
        final String stringExtra2;
        final String stringExtra3;
        final String stringExtra4;
        final String stringExtra5;
        final String stringExtra6;
        final String stringExtra7;
        final String userId;
        final String stringExtra8;
        RelaxView relaxView;
        String stringExtra9;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        String name = LiveDynamicActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3798);
        Intent intent = getIntent();
        final String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("anchor_id")) == null) {
            stringExtra = "";
        }
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra2 = intent2.getStringExtra("sec_anchor_id")) == null) {
            stringExtra2 = "";
        }
        Intent intent3 = getIntent();
        if (intent3 == null || (stringExtra3 = intent3.getStringExtra("enter_from_merge")) == null) {
            stringExtra3 = "";
        }
        Intent intent4 = getIntent();
        if (intent4 == null || (stringExtra4 = intent4.getStringExtra("enter_method")) == null) {
            stringExtra4 = "";
        }
        Intent intent5 = getIntent();
        if (intent5 == null || (stringExtra5 = intent5.getStringExtra("make_appoint_id")) == null) {
            stringExtra5 = "";
        }
        Intent intent6 = getIntent();
        if (intent6 == null || (stringExtra6 = intent6.getStringExtra("source")) == null) {
            stringExtra6 = "";
        }
        Intent intent7 = getIntent();
        if (intent7 == null || (stringExtra7 = intent7.getStringExtra("show_column")) == null) {
            stringExtra7 = "";
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (userId = currentUser.getUserId()) == null) {
            userId = "";
        }
        Intent intent8 = getIntent();
        if (intent8 == null || (stringExtra8 = intent8.getStringExtra("orientation_order")) == null) {
            stringExtra8 = "";
        }
        Intent intent9 = getIntent();
        if (intent9 != null && (stringExtra9 = intent9.getStringExtra("share_from_user_id")) != null) {
            str = stringExtra9;
        }
        this.b = new LiveDynamicActivity$initRelax$LiveDynamicGlobalServiceClass(this);
        this.a = new C947600aep<>(this, new C949280ahX(new InterfaceC948580agP(userId, stringExtra, stringExtra2, stringExtra3, stringExtra4, stringExtra5, stringExtra6, this, stringExtra7, stringExtra8, str) { // from class: X.0oTF
            public final String LIZ;
            public final String LIZIZ;
            public final String LIZJ;
            public final String LIZLLL;
            public final String LJ;
            public final String LJFF = LiveCoinConfigUtils.INSTANCE.getCurrencyDesc();
            public final String LJI;
            public final String LJII;
            public final LiveDynamicActivity LJIIIIZZ;
            public final String LJIIIZ;
            public final String LJIIJ;
            public final boolean LJIIJJI;
            public final int LJIIL;
            public final float LJIILIIL;
            public final String LJIILJJIL;
            public final String LJIILL;

            @Override // X.InterfaceC948580agP
            public final String LIZ() {
                return this.LJIILL;
            }

            @Override // X.InterfaceC948580agP
            public final String LIZIZ() {
                return this.LJI;
            }

            @Override // X.InterfaceC948580agP
            public final String LIZJ() {
                return this.LJIIIZ;
            }

            @Override // X.InterfaceC948580agP
            public final String LIZLLL() {
                return this.LJIILJJIL;
            }

            @Override // X.InterfaceC948580agP
            public final int getAid() {
                return this.LJIIL;
            }

            @Override // X.InterfaceC948580agP
            public final String getAnchorId() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC948580agP
            public final LiveDynamicActivity getContext() {
                return this.LJIIIIZZ;
            }

            @Override // X.InterfaceC948580agP
            public final String getCurrencyName() {
                return this.LJFF;
            }

            @Override // X.InterfaceC948580agP
            public final String getEnterFromMerge() {
                return this.LIZLLL;
            }

            @Override // X.InterfaceC948580agP
            public final String getEnterMethod() {
                return this.LJ;
            }

            @Override // X.InterfaceC948580agP
            public final String getSecAnchorId() {
                return this.LIZJ;
            }

            @Override // X.InterfaceC948580agP
            public final String getSource() {
                return this.LJII;
            }

            @Override // X.InterfaceC948580agP
            public final float getStatusBarHeight() {
                return this.LJIILIIL;
            }

            @Override // X.InterfaceC948580agP
            public final String getTheme() {
                return this.LJIIJ;
            }

            @Override // X.InterfaceC948580agP
            public final String getUserId() {
                return this.LIZ;
            }

            @Override // X.InterfaceC948580agP
            public final boolean isPad() {
                return this.LJIIJJI;
            }

            {
                String str2;
                int iHostAppId;
                this.LIZ = userId;
                this.LIZIZ = stringExtra;
                this.LIZJ = stringExtra2;
                this.LIZLLL = stringExtra3;
                this.LJ = stringExtra4;
                this.LJI = stringExtra5;
                this.LJII = stringExtra6;
                this.LJIIIIZZ = this;
                this.LJIIIZ = stringExtra7;
                if (C0DT6.LIZ()) {
                    str2 = "light";
                } else {
                    str2 = "dark";
                }
                this.LJIIJ = str2;
                this.LJIIJJI = PadConfigUtils.LIZJ();
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                if (iMiddleWareHostContext != null) {
                    iHostAppId = iMiddleWareHostContext.hostAppId();
                } else {
                    iHostAppId = 1128;
                }
                this.LJIIL = iHostAppId;
                this.LJIILIIL = C1621630sBy.LJJIJ(ScreenUtils.LIZJ());
                this.LJIILJJIL = stringExtra8;
                this.LJIILL = str;
            }
        }, this.b));
        ViewGroup container = (ViewGroup) findViewById(R.id.o44);
        C947600aep<C949280ahX> c947600aep = this.a;
        if (c947600aep != null) {
            Function2<C949280ahX, RelaxInstance, RxPageImpl> renderPage = IndexKt.LIZIZ;
            Intrinsics.checkNotNull(container);
            Intrinsics.checkNotNullParameter(renderPage, "renderPage");
            Intrinsics.checkNotNullParameter(container, "container");
            C949970aie c949970aie = c947600aep.LIZIZ;
            if (c949970aie != null) {
                relaxView = c949970aie.LIZ;
            } else {
                relaxView = null;
            }
            container.addView(relaxView, new RelativeLayout.LayoutParams(-1, -1));
            C949970aie c949970aie2 = c947600aep.LIZIZ;
            if (c949970aie2 != null) {
                TypeIntrinsics.beforeCheckcastToFunctionOfArity(renderPage, 2);
                final Function2<C949280ahX, RelaxInstance, RxPageImpl> function2 = renderPage;
                new Object(function2) { // from class: X.12XA
                    public final /* synthetic */ Function2 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(function2, "function");
                        this.LIZ = function2;
                    }

                    public final /* synthetic */ void LIZ(Object obj, RelaxInstance relaxInstance) {
                        this.LIZ.invoke(obj, relaxInstance);
                    }
                }.LIZ(c947600aep.LIZ, c949970aie2.LIZIZ);
            }
        }
        C1505605oB.LIZ(getWindow());
        Window window = getWindow();
        if (window != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null) {
            C071K.LIZJ.LIZ();
            C0QIM.LIZ(window, 9216);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LiveDynamicActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
