package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.service.manager.permission.boot.ISysPermissionPageCallback;
import com.bytedance.android.service.manager.permission.boot.LottieAnimatorModel;
import com.bytedance.android.service.manager.permission.boot.PermissionBootRequestParam;
import com.bytedance.android.service.manager.permission.boot.PushPermissionBootShowResult;

/* renamed from: X.0Hce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public interface InterfaceC449170Hce {
    void initOnApplication();

    boolean openSysPushSettingsPageWithGif(String str, Activity activity, ISysPermissionPageCallback iSysPermissionPageCallback);

    boolean openSysPushSettingsPageWithGif(String str, Activity activity, LottieAnimatorModel lottieAnimatorModel, ISysPermissionPageCallback iSysPermissionPageCallback);

    void release();

    boolean sdkNeedRequestSettings();

    boolean shouldOpenSysPushSettingsByPushSdk(Context context);

    PushPermissionBootShowResult tryShowPushPermissionBoot(PermissionBootRequestParam permissionBootRequestParam);
}
