package com.byted.mgl.merge.service.api.privacy.permission;

import android.app.Activity;
import android.content.Context;
import java.util.Set;

/* loaded from: classes30.dex */
public interface IPrivacyPermission {
    void addPermissionResultListener(OnGlobalPermitListener onGlobalPermitListener);

    boolean hasPermission(Context context, String str);

    boolean hasPermissions(Context context, String[] strArr);

    void removePermissionResultListener(OnGlobalPermitListener onGlobalPermitListener);

    void requestPermissions(Activity activity, String str, Set<String> set, AbsPermitListener absPermitListener);

    void requestPermissions(Activity activity, String str, String[] strArr, AbsPermitListener absPermitListener);
}
