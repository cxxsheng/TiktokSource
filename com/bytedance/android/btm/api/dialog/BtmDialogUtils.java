package com.bytedance.android.btm.api.dialog;

import android.app.Dialog;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.BtmSDK;

/* loaded from: classes47.dex */
public final class BtmDialogUtils {
    public static final BtmDialogUtils INSTANCE = new BtmDialogUtils();

    public final void unregisterPage(Dialog dialog) {
        BtmSDK.INSTANCE.getDepend().unregisterPageInstance(dialog);
    }

    public final void dismiss(Dialog dialog) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        btmSDK.getPageLifecycle().setNativeState(dialog, BtmPageLifecycle.State.DESTROYED);
        BtmPageLifecycle.DefaultImpls.onPageHide$default(btmSDK.getPageLifecycle(), dialog, null, null, 6, null);
        btmSDK.getPageLifecycle().onPageDestroy(dialog);
    }

    public final void hide(Dialog dialog) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        btmSDK.getPageLifecycle().setNativeState(dialog, BtmPageLifecycle.State.PAUSED);
        BtmPageLifecycle.DefaultImpls.onPageHide$default(btmSDK.getPageLifecycle(), dialog, null, null, 6, null);
    }

    public final void show(Dialog dialog) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        btmSDK.getPageLifecycle().setNativeState(dialog, BtmPageLifecycle.State.RESUMED);
        BtmPageLifecycle.DefaultImpls.onPageShow$default(btmSDK.getPageLifecycle(), dialog, null, null, 6, null);
    }

    public final void registerPage(Dialog dialog, String str) {
        BtmSDK.INSTANCE.getDepend().registerPageInstance((Object) dialog, str, false);
    }
}
