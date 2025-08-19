package com.byted.mgl.merge.dep.privacy.permission.request;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.dep.privacy.permission.request.SysPermitRequester;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PermissionProxyImpl extends Fragment implements IPermissionProxy {
    public SysPermitRequester.ResultCallback mCallback;
    public Integer mRequestCode;
    public String[] mRequestPermissions;

    public static void com_byted_mgl_merge_dep_privacy_permission_request_PermissionProxyImpl_2042794699_android_app_Fragment_onRequestPermissionsResult_super(Fragment fragment, int i, String[] strArr, int[] iArr) {
        if (HeliosOptimize.shouldSkip(102612, fragment)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        Object[] objArr = {Integer.valueOf(i), strArr, iArr};
        if (HeliosOptimize.shouldSkip(102612, fragment, objArr)) {
            super.onRequestPermissionsResult(i, strArr, iArr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I[Ljava/lang/String;[I)V");
        extraInfo.setHashTokenValue(2042794699);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102612, "android/app/Fragment", "onRequestPermissionsResult", fragment, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Fragment
    public void onAttach(Context context) {
        boolean zPush = SceneContextTracker.push(this, "onAttach", "fragment");
        com_byted_mgl_merge_dep_privacy_permission_request_PermissionProxyImpl_fork_by_sceneContext_onAttach(context);
        SceneContextTracker.pop(zPush);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        com_byted_mgl_merge_dep_privacy_permission_request_PermissionProxyImpl_fork_by_sceneContext_onCreate(bundle);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.byted.mgl.merge.dep.privacy.permission.request.IPermissionProxy
    public void removePermissionProxy() {
        unbindActivity();
    }

    private final void unbindActivity() {
        try {
            Activity activity = getActivity();
            if (activity == null) {
                return;
            }
            activity.getFragmentManager().beginTransaction().remove(this).commitAllowingStateLoss();
        } catch (Exception e) {
            AppBrandLogger.i("BdpPermissionProxy", e);
        }
    }

    public void com_byted_mgl_merge_dep_privacy_permission_request_PermissionProxyImpl_fork_by_sceneContext_onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
    }

    private final void bindActivity(Activity activity) {
        try {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity.getFragmentManager().beginTransaction(), 0, this).commitAllowingStateLoss();
        } catch (Exception e) {
            AppBrandLogger.i("BdpPermissionProxy", e);
        }
    }

    public void com_byted_mgl_merge_dep_privacy_permission_request_PermissionProxyImpl_fork_by_sceneContext_onAttach(Context context) {
        super.onAttach(context);
        String[] strArr = this.mRequestPermissions;
        if (strArr != null) {
            Intrinsics.checkNotNull(strArr);
            Integer num = this.mRequestCode;
            Intrinsics.checkNotNull(num);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsFragment(this, strArr, num.intValue());
            return;
        }
        unbindActivity();
    }

    @Override // android.app.Fragment
    public void onRequestPermissionsResult(int i, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        com_byted_mgl_merge_dep_privacy_permission_request_PermissionProxyImpl_2042794699_android_app_Fragment_onRequestPermissionsResult_super(this, i, permissions, grantResults);
        SysPermitRequester.ResultCallback resultCallback = this.mCallback;
        if (resultCallback != null) {
            resultCallback.onPermissionResult(permissions, grantResults);
        }
        SysPermitRequester.INSTANCE.removeProxy(this);
        unbindActivity();
    }

    @Override // com.byted.mgl.merge.dep.privacy.permission.request.IPermissionProxy
    public void requestSystemPermission(Activity activity, int i, String[] permissions, SysPermitRequester.ResultCallback callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (activity.isFinishing()) {
            return;
        }
        this.mCallback = callback;
        this.mRequestPermissions = permissions;
        this.mRequestCode = Integer.valueOf(i);
        bindActivity(activity);
    }
}
