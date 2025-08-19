package com.bytedance.android.ec.sdk.helper;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.host.api.router.IDialogListener;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECRouterService implements IECHostRouterManager {
    public static final ECRouterService INSTANCE = new ECRouterService();

    private final IECHostRouterManager getService() {
        return ECBaseHostService.INSTANCE.getIECHostRouterManager();
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void onFinish(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        getService().onFinish(activity);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openMainPage(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        getService().openMainPage(activity);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openDouyinSchema(Context context, String str) {
        getService().openDouyinSchema(context, str);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openSchema(Context context, String str) {
        getService().openSchema(context, str);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openAllSchema(String str, Activity fromAct) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        getService().openAllSchema(str, fromAct);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openSchemaWithAnimation(Context context, String str, Bundle animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        getService().openSchemaWithAnimation(context, str, animation);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openSchemaWithListener(Context context, String str, IDialogListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        getService().openSchemaWithListener(context, str, listener);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openSchemeWithAnimation(Context context, String str, int i, int i2) {
        getService().openSchemeWithAnimation(context, str, i, i2);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public void openWebUrl(String str, Activity fromAct, String str2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(fromAct, "fromAct");
        getService().openWebUrl(str, fromAct, str2, z, z2);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public boolean openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2) {
        return getService().openAdWebUrl(context, str, str2, z, map, z2);
    }
}
