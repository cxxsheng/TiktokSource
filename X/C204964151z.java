package X;

import android.app.Activity;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.tokenunion.TokenUnionSDK;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;

/* renamed from: X.151z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204964151z extends EmptyLifecycleCallback {
    public volatile boolean a;

    public C204964151z() {
        if (LifecycleSDK.isAppForeground()) {
            TokenUnionSDK.notifyFocusEvent();
        }
        LifecycleSDK.registerAppLifecycleCallback(this);
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback, com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
        super.onEnterForeground(activity);
        LuckyDogLogger.i("LuckyDogDeviceManager", "onEnterForeground() on call;");
        TokenUnionSDK.notifyFocusEvent();
    }
}
