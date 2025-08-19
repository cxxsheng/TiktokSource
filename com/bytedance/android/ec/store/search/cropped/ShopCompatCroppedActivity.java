package com.bytedance.android.ec.store.search.cropped;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C604190Ng6;
import X.C614320NwR;
import X.C614350NwU;
import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopCompatCroppedActivity extends FragmentActivity {
    public final C614320NwR a = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0NwR
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fm, Fragment f) {
            Intrinsics.checkNotNullParameter(fm, "fm");
            Intrinsics.checkNotNullParameter(f, "f");
            super.onFragmentDestroyed(fm, f);
            List<Fragment> fragments = fm.getFragments();
            if (fragments == null || fragments.isEmpty()) {
                this.a.finish();
            }
        }
    };
    public ShopCroppedContainerFragment b;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.sto.sea.cropped.ShopCompatCroppedActivity", "com_bytedance_android_ec_store_search_cropped_ShopCompatCroppedActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.e.sto.sea.cropped.ShopCompatCroppedActivity", "com_bytedance_android_ec_store_search_cropped_ShopCompatCroppedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ShopCroppedContainerFragment shopCroppedContainerFragment;
        String name = ShopCompatCroppedActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C604190Ng6.LIZ(this);
        super.onCreate(bundle);
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) | 8192);
        getWindow().setBackgroundDrawableResource(R.color.transparent);
        Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("shop_cropped_fragment");
        if (fragmentFindFragmentByTag instanceof ShopCroppedContainerFragment) {
            shopCroppedContainerFragment = (ShopCroppedContainerFragment) fragmentFindFragmentByTag;
        } else {
            shopCroppedContainerFragment = null;
        }
        this.b = shopCroppedContainerFragment;
        if (shopCroppedContainerFragment == null) {
            Serializable serializableExtra = getIntent().getSerializableExtra("shop_cropped_fragment_clazz");
            if ((serializableExtra instanceof Class) && serializableExtra != null) {
                C614350NwU c614350NwU = ShopCroppedContainerFragment.Companion;
                Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(getIntent(), "shop_cropped_fragment_arguments");
                c614350NwU.getClass();
                ShopCroppedContainerFragment shopCroppedContainerFragment2 = new ShopCroppedContainerFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putSerializable("shop_cropped_fragment_clazz", serializableExtra);
                bundle2.putBundle("shop_cropped_fragment_arguments", bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
                shopCroppedContainerFragment2.setArguments(bundle2);
                this.b = shopCroppedContainerFragment2;
            }
            ShopCroppedContainerFragment shopCroppedContainerFragment3 = this.b;
            if (shopCroppedContainerFragment3 != null) {
                shopCroppedContainerFragment3.show(getSupportFragmentManager(), "shop_cropped_fragment");
            }
        }
        getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.a, false);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ShopCompatCroppedActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
