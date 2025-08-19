package X;

import android.app.Activity;
import com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.152H, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C152H implements AppLifecycleCallback {
    public int a = 1;
    public final long b = System.currentTimeMillis();

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityBackground(Activity activity) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppLifecycleCallback
    public final void onEnterActivityForeground(Activity activity) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterForeground(Activity activity) {
    }

    @Override // com.bytedance.ug.sdk.tools.lifecycle.callback.AppStatusCallback
    public final void onEnterBackground(Activity activity) {
        if (System.currentTimeMillis() - this.b > Constants.ASSEMBLE_PUSH_RETRY_INTERVAL) {
            this.a = 2;
        }
    }
}
