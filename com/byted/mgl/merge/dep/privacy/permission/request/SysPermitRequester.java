package com.byted.mgl.merge.dep.privacy.permission.request;

import android.app.Activity;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SysPermitRequester {
    public static final SysPermitRequester INSTANCE = new SysPermitRequester();
    public static final CopyOnWriteArrayList<IPermissionProxy> sPendingProxy = new CopyOnWriteArrayList<>();

    public static abstract class ResultCallback {
        public abstract void onPermissionResult(String[] strArr, int[] iArr);
    }

    public final void removeAllProxy() {
        CopyOnWriteArrayList<IPermissionProxy> copyOnWriteArrayList = sPendingProxy;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<IPermissionProxy> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().removePermissionProxy();
            }
        }
    }

    private final IPermissionProxy createProxy(Activity activity) {
        return new PermissionProxyImpl();
    }

    public final void removeProxy(IPermissionProxy proxy) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        sPendingProxy.remove(proxy);
    }

    public final void requestPermissions(Activity activity, String[] permissions, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IPermissionProxy iPermissionProxyCreateProxy = createProxy(activity);
        sPendingProxy.add(iPermissionProxyCreateProxy);
        iPermissionProxyCreateProxy.requestSystemPermission(activity, 32765, permissions, callback);
    }
}
