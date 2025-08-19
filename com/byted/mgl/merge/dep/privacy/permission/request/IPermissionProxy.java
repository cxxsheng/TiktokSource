package com.byted.mgl.merge.dep.privacy.permission.request;

import android.app.Activity;
import com.byted.mgl.merge.dep.privacy.permission.request.SysPermitRequester;

/* loaded from: classes5.dex */
public interface IPermissionProxy {
    void removePermissionProxy();

    void requestSystemPermission(Activity activity, int i, String[] strArr, SysPermitRequester.ResultCallback resultCallback);
}
