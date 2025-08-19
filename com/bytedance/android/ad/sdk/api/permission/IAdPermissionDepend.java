package com.bytedance.android.ad.sdk.api.permission;

import X.C0KY8;
import android.app.Activity;
import android.content.Context;
import java.util.List;

/* loaded from: classes5.dex */
public interface IAdPermissionDepend {
    boolean hasPermissions(Context context, List<String> list);

    boolean requestPermission(Activity activity, List<String> list, C0KY8 c0ky8);
}
