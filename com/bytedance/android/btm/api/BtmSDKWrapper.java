package com.bytedance.android.btm.api;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class BtmSDKWrapper {
    public static final BtmSDKWrapper INSTANCE = new BtmSDKWrapper();
    public static final Lazy enableV2Api$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(8));

    private final boolean getEnableV2Api() {
        return ((Boolean) enableV2Api$delegate.getValue()).booleanValue();
    }

    public final void registerBtmPageOnCreate(FragmentPageInstance fragmentPageInstance) {
        if (!getEnableV2Api()) {
            return;
        }
        BtmSDK.INSTANCE.getDepend().registerBtmPageOnCreate(fragmentPageInstance);
    }

    public final void registerPageClass(BtmPageClass btmPageClass) {
        if (getEnableV2Api()) {
            return;
        }
        BtmSDK.INSTANCE.getDepend().registerPageClass(btmPageClass);
    }

    public final void registerBtmPageOnCreate(Activity activity, String str, String str2) {
        if (!getEnableV2Api()) {
            return;
        }
        BtmSDK.INSTANCE.registerBtmPageOnCreate(activity, str, str2);
    }

    public final void registerPageClass(Class<?> cls, String str, boolean z) {
        if (getEnableV2Api()) {
            return;
        }
        BtmSDK.INSTANCE.registerPageClass(cls, str, z);
    }

    public final void registerBtmPageOnCreate(Fragment fragment, String str, String str2) {
        if (!getEnableV2Api()) {
            return;
        }
        BtmSDK.INSTANCE.registerBtmPageOnCreate(new FragmentPageInstance(fragment, str, true, false, false, str2));
    }

    public final void registerPageClass(Class<?> cls, String str, boolean z, boolean z2) {
        if (getEnableV2Api()) {
            return;
        }
        BtmSDK.INSTANCE.registerPageClass(cls, str, z, z2);
    }
}
