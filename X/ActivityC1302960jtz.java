package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.logsdk.collect.data.ITrackData;
import com.bytedance.android.logsdk.collect.observer.LifecycleLogObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jtz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class ActivityC1302960jtz extends AmeActivity implements ICustomToast, InterfaceC307850BvI {
    public C0WNJ a;
    public InterfaceC1302640jtT b;
    public C937320aOF c;

    @Override // com.bytedance.common.utility.ICustomToast
    public final void dismissCustomToast() {
        C0WNJ c0wnj = this.a;
        if (c0wnj != null) {
            c0wnj.LIZ();
        }
    }

    static {
        Lazy lazy = ServiceCache.LIZ;
        ServiceCache.LIZJ(ILiveSDKService.class, true);
    }

    public final boolean checkIfCanShowToast() {
        if (!isViewValid()) {
            return false;
        }
        if (this.a == null) {
            C0WNJ c0wnj = new C0WNJ(this, false);
            this.a = c0wnj;
            c0wnj.LJI = false;
            return true;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C0WNJ c0wnj = this.a;
        if (c0wnj != null) {
            c0wnj.LIZIZ();
        }
        if (this.c != null) {
            LifecycleLogObserver.LIZIZ(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C0WNJ c0wnj = this.a;
        if (c0wnj != null) {
            c0wnj.LIZJ();
        }
        if (this.c != null && (this instanceof ITrackData)) {
            LifecycleLogObserver.LIZJ((ITrackData) this, LifecycleLogObserver.LIFECYCLESTATE.DISAPPEAR);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C0WNJ c0wnj = this.a;
        if (c0wnj != null) {
            c0wnj.LJFF = false;
        }
        if (this.c != null && (this instanceof ITrackData)) {
            LifecycleLogObserver.LIZJ((ITrackData) this, LifecycleLogObserver.LIFECYCLESTATE.APPEAR);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.BaseLiveSdkActivity", "com_ss_android_ugc_aweme_live_BaseLiveSdkActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC307850BvI
    public final void setOnLiveActivityResultListener(InterfaceC1302640jtT interfaceC1302640jtT) {
        this.b = interfaceC1302640jtT;
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.a.LIZLLL(0, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        Lazy lazy = ServiceCache.LIZ;
        if (!((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).isLiveValid()) {
            CrashlyticsWrapper.log(6, "BaseLiveSdkActivity", "livesdk not Initialized!!!");
            if (bundle != null) {
                C21634119eq.LIZ(bundle);
            }
        }
        super.onCreate(bundle);
        if (!((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).isLiveValid()) {
            String canonicalName = getClass().getCanonicalName();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk not Initialized:  ");
            sb.append(canonicalName);
            CrashlyticsWrapper.log(6, "BaseLiveSdkActivity", StringBuilderCache.release(sb));
            super.finish();
            return;
        }
        if (C912940Zkv.LIZJ() != null) {
            this.c = C912940Zkv.LIZJ().getLogObserver();
        }
        if (this.c == null) {
            return;
        }
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0ju0
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDestroyed(FragmentManager fm, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.onFragmentDestroyed(fm, fragment);
                LifecycleLogObserver.LIZIZ(fragment);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPaused(FragmentManager fm, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.onFragmentPaused(fm, fragment);
                if (fragment instanceof ITrackData) {
                    LifecycleLogObserver.LIZJ((ITrackData) fragment, LifecycleLogObserver.LIFECYCLESTATE.DISAPPEAR);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentResumed(FragmentManager fm, Fragment fragment) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.onFragmentResumed(fm, fragment);
                if (fragment instanceof ITrackData) {
                    LifecycleLogObserver.LIZJ((ITrackData) fragment, LifecycleLogObserver.LIFECYCLESTATE.APPEAR);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentCreated(FragmentManager fm, Fragment fragment, Bundle bundle2) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                super.onFragmentCreated(fm, fragment, bundle2);
                LifecycleLogObserver.LIZ(fragment);
            }
        }, true);
        getClass();
        LifecycleLogObserver.LIZ(this);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomLongToast(int i, String str) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.a.LIZLLL(i, str, 3500);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.a.LIZLLL(i, str, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        InterfaceC1302640jtT interfaceC1302640jtT = this.b;
        if (interfaceC1302640jtT != null) {
            interfaceC1302640jtT.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(String str, int i, int i2) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.a.LIZLLL(0, str, i);
    }

    @Override // com.bytedance.common.utility.ICustomToast
    public final void showCustomToast(int i, String str, int i2, int i3) {
        if (!checkIfCanShowToast()) {
            return;
        }
        this.a.LIZLLL(i, str, i2);
    }
}
