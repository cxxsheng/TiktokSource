package com.byted.mgl.merge.dep.privacy.permission.request;

import android.app.Activity;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.dep.privacy.permission.request.SysPermitRequester;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PermissionProxyCompat implements IPermissionProxy {
    @Override // com.byted.mgl.merge.dep.privacy.permission.request.IPermissionProxy
    public void removePermissionProxy() {
    }

    @Override // com.byted.mgl.merge.dep.privacy.permission.request.IPermissionProxy
    public void requestSystemPermission(final Activity activity, int i, final String[] permissions, final SysPermitRequester.ResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity.isFinishing()) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PermissionProxyCompat_requestSystemPermission_handler");
        transmitHandler.post(new Runnable() { // from class: com.byted.mgl.merge.dep.privacy.permission.request.PermissionProxyCompat.requestSystemPermission.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[permissions.length];
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = permissions.length;
                for (int i2 = 0; i2 < length; i2++) {
                    iArr[i2] = packageManager.checkPermission(permissions[i2], packageName);
                }
                SysPermitRequester.ResultCallback resultCallback = callback;
                if (resultCallback != null) {
                    resultCallback.onPermissionResult(permissions, iArr);
                }
                SysPermitRequester.INSTANCE.removeProxy(this);
            }
        });
    }
}
