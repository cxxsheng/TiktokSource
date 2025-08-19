package X;

import Y.ACallableS398S0100000_11;
import Y.ACallableS49S0300000_11;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.ui.container.InnerInteractAppView;
import com.bytedance.bdp.app.interactgame.core.InteractGameContext;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tt.SafeBundle;
import com.tt.miniapp.container.BaseContainerActivity;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.util.Trick4MoneyUtil;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J1U, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0J1U extends BaseContainerActivity {
    public InteractGameContext a;
    public int b = -1;
    public InnerInteractAppView c;
    public C485060ItR d;

    public final InteractGameContext W3() {
        InteractGameContext interactGameContext = this.a;
        if (interactGameContext != null) {
            return interactGameContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
        return null;
    }

    @Override // android.app.Activity
    public final boolean isDestroyed() {
        if (Trick4MoneyUtil.isDouYinHooKReleaseImage()) {
            return false;
        }
        return super.isDestroyed();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        BdpPool.directRun("InteractGameXProcessActivity onBackPressed", new ACallableS398S0100000_11(this, 9));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        BdpPool.directRun("InteractGameXProcessActivity onActivityResult", new ACallableS398S0100000_11(this, 11));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BdpPool.directRun("InteractGameXProcessActivity onResume", new ACallableS398S0100000_11(this, 12));
    }

    @Override // com.tt.miniapphost.view.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        BdpPool.directRun("InteractGameXProcessActivity onStart", new ACallableS398S0100000_11(this, 13));
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BdpLogger.i("InteractGameXProcessActivity", "onDestroy isFinishing: ", Boolean.valueOf(isFinishing()));
        BdpPool.directRun("BaseContainerActivity onDestroy", new ACallableS398S0100000_11(this, 10));
    }

    @Override // com.tt.miniapp.container.BaseContainerActivity, com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        BdpPool.directRun("InteractGameXProcessActivity onActivityResult", new ACallableS398S0100000_11(this, 14));
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.pla20.int94", "com_bytedance_bdp_app_interactgame_placeholder_InteractBaseContainerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.tt.miniapphost.view.BaseActivity, com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(final Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(null);
        BdpPool.directRun("InteractGameXProcessActivity onCreate", new Callable() { // from class: X.0Isi
            /* JADX WARN: Can't wrap try/catch for region: R(15:18|(14:20|(0)(1:24)|25|(1:27)|28|(1:30)|31|(1:33)|34|48|37|40|(1:42)(1:44)|43)(1:35)|36|25|(0)|28|(0)|31|(0)|34|48|37|40|(0)(0)|43) */
            /* JADX WARN: Code restructure failed: missing block: B:38:0x019f, code lost:
            
                r6 = move-exception;
             */
            /* JADX WARN: Code restructure failed: missing block: B:39:0x01a0, code lost:
            
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.bd.ap.int4.pla20.int94", "refuandtra13scr", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
                com.bytedance.bdp.appbase.base.log.BdpLogger.e("InteractGameXProcessActivity", "requestFullScreen error", r6);
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0136  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0151  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x015e  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x0210  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x022f  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    Method dump skipped, instructions count: 681
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.CallableC484610Isi.call():java.lang.Object");
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        super.onTrimMemory(i);
        if (i >= 80) {
            BdpLogger.w("InteractGameXProcessActivity", "low memory, finish activity. level: ", Integer.valueOf(i));
            AppContextManager.finishAppContext(W3(), 1);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        SchemaInfo fromUriWithoutCheck;
        setIntent(intent);
        super.onNewIntent(intent);
        Uri uri = (Uri) getIntent().getParcelableExtra("schema_entity");
        if (uri != null) {
            fromUriWithoutCheck = SchemaInfo.Companion.parseFromUriWithoutCheck(uri);
        } else {
            fromUriWithoutCheck = null;
        }
        SafeBundle safeBundle = new SafeBundle((Bundle) getIntent().getParcelableExtra("mp_launch_extra"));
        String string = safeBundle.getString("bdp_open_route_id", null);
        if (string != null && fromUriWithoutCheck != null) {
            if (!Intrinsics.areEqual(AppContextManager.getAppContextByAppId(fromUriWithoutCheck.getAppId()), W3())) {
                BdpLogger.e("InteractGameXProcessActivity", "#onNewIntent(start up error null) get cache context error!");
                return;
            } else {
                if (!AppContextManager.checkStartupValid(fromUriWithoutCheck, safeBundle)) {
                    return;
                }
                BdpPool.directRun("InteractGameXProcessActivity onNewIntent", new ACallableS49S0300000_11(fromUriWithoutCheck, this, LaunchData.Companion.createLaunchData(false, safeBundle), 6));
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onNewIntent(start up error null) routeId routeId=");
        sb.append(string);
        sb.append(" schema=");
        sb.append(fromUriWithoutCheck);
        BdpLogger.e("InteractGameXProcessActivity", StringBuilderCache.release(sb));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.startActivityForResult(intent, i);
        } else {
            if (C0J1W.LIZ) {
                ScenePageContainerNew.tryActiveSceneDialogSupplementAbility(intent, this);
            } else {
                ScenePageContainer.tryActiveSceneDialogSupplementAbility(intent, this);
            }
            if (EnableUIActionAddFeMsgSetting.enable) {
                UIActionUtil.INSTANCE.LIZLLL(this, intent);
            }
            super.startActivityForResult(intent, i);
        }
        ((ForeBackgroundService) W3().getService(ForeBackgroundService.class)).pauseBackgroundOverLimitTimeStrategy();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        BdpPool.directRun("InteractGameXProcessActivity onActivityResult", new ACallableS398S0100000_11(this, i, i2, intent, 8));
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x006f  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRequestPermissionsResult(int r15, java.lang.String[] r16, int[] r17) {
        /*
            r14 = this;
            boolean r0 = com.ss.android.ugc.aweme.experiment.LocationStateOptAB.isCacheEnable()
            if (r0 == 0) goto Lb
            java.lang.String r0 = "permission-activity"
            com.ss.android.ugc.aweme.utils.LocationStateHelper.dispatchStateChanged(r0)
        Lb:
            java.lang.String r0 = "permissions"
            r11 = r16
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "grantResults"
            r12 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r2 = 102611(0x190d3, float:1.43789E-40)
            r6 = r14
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            r10 = r15
            if (r0 != 0) goto L6f
            r0 = 3
            java.lang.Object[] r7 = new java.lang.Object[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r1 = 0
            r7[r1] = r0
            r0 = 1
            r7[r0] = r11
            r0 = 2
            r7[r0] = r12
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L6f
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I[Ljava/lang/String;[I)V"
            r9.<init>(r1, r0)
            r0 = -1076108630(0xffffffffbfdbe2aa, float:-1.7178547)
            r9.setHashTokenValue(r0)
            r9.psm = r1
            r3 = 102611(0x190d3, float:1.43789E-40)
            java.lang.String r4 = "com/tt/miniapp/container/BaseContainerActivity"
            java.lang.String r5 = "onRequestPermissionsResult"
            java.lang.String r8 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto L6f
        L62:
            Y.ACallableS49S0300000_11 r8 = new Y.ACallableS49S0300000_11
            r13 = 5
            r9 = r6
            r8.<init>(r9, r10, r11, r12, r13)
            java.lang.String r0 = "InteractGameXProcessActivity onRequestPermissionsResult"
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.directRun(r0, r8)
            return
        L6f:
            super.onRequestPermissionsResult(r10, r11, r12)
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J1U.onRequestPermissionsResult(int, java.lang.String[], int[]):void");
    }
}
