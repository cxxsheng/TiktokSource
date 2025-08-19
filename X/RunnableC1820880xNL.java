package X;

import com.bytedance.android.xr.business.floatwindow.permission.PermissionRequestDialogActivity;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0xNL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class RunnableC1820880xNL implements Runnable {
    public static final RunnableC1820880xNL a = new RunnableC1820880xNL();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        PermissionRequestCallback permissionRequestCallback;
        WeakReference<PermissionRequestCallback> weakReference = PermissionRequestDialogActivity.g;
        if (weakReference != null && (permissionRequestCallback = weakReference.get()) != null) {
            permissionRequestCallback.onGranted();
        }
    }
}
