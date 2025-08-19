package com.bytedance.android.btm.api.view;

import android.view.View;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS12S1010000_7;
import kotlin.jvm.internal.ALambdaS137S1000000_50;

/* loaded from: classes47.dex */
public final class BtmViewUtils {
    public static final BtmViewUtils INSTANCE = new BtmViewUtils();
    public static final String TAG_CLASS_PREFIX = "BtmViewUtils_";
    public static final String TAG_HIDE;
    public static final String TAG_SHOW;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmViewUtils_");
        sb.append("show");
        TAG_SHOW = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("BtmViewUtils_");
        sb2.append("hide");
        TAG_HIDE = StringBuilderCache.release(sb2);
    }

    public final void unregisterPage(View view) {
        BtmSDK.INSTANCE.getDepend().unregisterPageInstance(view);
    }

    public final void show(View view) {
        ALogger.INSTANCE.btmUtils(TAG_SHOW, false, new ALambdaS137S1000000_50(view.getClass().getName(), 7));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmPageLifecycle.DefaultImpls.onPageShow$default(btmSDK.getPageLifecycle(), view, null, null, 6, null);
        btmSDK.getPageLifecycle().setNativeState(view, BtmPageLifecycle.State.RESUMED);
    }

    public final void hide(View view) {
        ALogger.INSTANCE.btmUtils(TAG_HIDE, false, new ALambdaS137S1000000_50(view.getClass().getName(), 6));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmPageLifecycle.DefaultImpls.onPageHide$default(btmSDK.getPageLifecycle(), view, null, null, 6, null);
        btmSDK.getPageLifecycle().setNativeState(view, BtmPageLifecycle.State.PAUSED);
    }

    public final void registerPage(View view, String str) {
        BtmSDK.INSTANCE.getDepend().registerPageInstance((Object) view, str, false);
    }

    public final void hide(View view, boolean z) {
        ALogger.INSTANCE.btmUtils(TAG_HIDE, false, new ALambdaS12S1010000_7(view.getClass().getName(), z, 0));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        BtmPageLifecycle.DefaultImpls.onPageHide$default(btmSDK.getPageLifecycle(), view, Boolean.valueOf(z), null, 4, null);
        btmSDK.getPageLifecycle().setNativeState(view, BtmPageLifecycle.State.PAUSED);
    }
}
