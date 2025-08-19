package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0HVD, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0HVD {
    public final int PROFILE_STATUS_SETTINGS_NOT_ENABLE;
    public final int SYS_ALERT_STYLE_ORIGIN;
    public boolean hasCallbackClickResult;
    public boolean hasCallbackShowResult;
    public String mCurScenes;
    public RequestResultCallback mRequestResultCallback;
    public final int PROFILE_STATUS_UNKNOWN = -1;
    public final int PROFILE_STATUS_SUCCESS = 1;
    public final int PROFILE_STATUS_PROFILE_ID_IS_EMPTY = 2;
    public final int PROFILE_STATUS_NOT_SUPPORT = 3;
    public final int PROFILE_STATUS_TIMEOUT = 4;
    public final int PROFILE_STATUS_EXCEPTION = 5;
    public final int PROFILE_STATUS_SYS_FAILED = 6;
    public final int SYS_ALERT_STYLE_CUSTOM = 1;
    public final long PROFILE_ID_OPERATE_TIMEOUT = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    public boolean requestOpNotificationPermission(int i) {
        C0HZA.LIZIZ(getClass().getName(), "[requestOpNotificationPermission]default implement");
        return false;
    }

    public void addCommonEventParams(JSONObject jSONObject) {
        Object obj;
        try {
            if (C0HI4.LJIIIIZZ()) {
                obj = "harmony";
            } else {
                obj = "android";
            }
            jSONObject.put("os_detail_type", obj);
            String strLIZ = C0HI4.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                jSONObject.put("extra_rom_version", strLIZ);
            }
            jSONObject.put("device_manufacturer", Build.MANUFACTURER.toLowerCase());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.thi2.BasePushAdapter", "addCommonEventParams", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ(getClass().getName(), O.C("[addCommonEventParams]exception:", th.getLocalizedMessage()));
        }
    }

    public boolean deleteProfileId(Context context, String str) {
        C0HZA.LIZIZ(getClass().getName(), "[deleteProfileId]default implement");
        return false;
    }

    public boolean setProfileId(Context context, String str) {
        C0HZA.LIZIZ(getClass().getName(), "[setProfileId]default implement");
        return false;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        C0HZA.LIZIZ(getClass().getName(), "[onActivityResult]default implement");
    }

    public void onDeleteProfileIdResult(final int i, long j, final int i2, final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HVF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onProfileIdOperateResult(2, i, i2, jCurrentTimeMillis, str);
            }
        });
    }

    public void onSetProfileIdResult(final int i, long j, final int i2, final String str) {
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HVE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PushServiceManager.get().getPushExternalService().getPushSdkMonitorService().onProfileIdOperateResult(1, i, i2, jCurrentTimeMillis, str);
            }
        });
    }

    public boolean requestNotificationPermission(String str, int i, View view, boolean z, RequestResultCallback requestResultCallback) {
        C0HZA.LIZIZ(getClass().getName(), "[requestNotificationPermission]default implement");
        return false;
    }

    public synchronized void onGuideRequestResult(String str, int i, String str2, boolean z, String str3, RequestResultCallback requestResultCallback) {
        onGuideRequestResult(str, i, str2, z, str3, 0, requestResultCallback);
    }

    public synchronized void onGuideRequestResult(String str, int i, String str2, boolean z, String str3, int i2, RequestResultCallback requestResultCallback) {
        String name = getClass().getName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onGuideRequestResult]hasCallbackShowResult:");
        sb.append(this.hasCallbackShowResult);
        C0HZA.LIZIZ(name, StringBuilderCache.release(sb));
        if (this.hasCallbackShowResult) {
            return;
        }
        this.hasCallbackShowResult = true;
        PushServiceManager.get().getIPermissionBootExternalService().onNotificationPermissionDialogRequestResultEvent(str, str2, i2, i, z, str3);
        if (requestResultCallback != null) {
            requestResultCallback.onRequestResult(z, str3);
        }
    }
}
