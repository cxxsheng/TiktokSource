package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.common.utils.GsonUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C463110Hz8 {
    public static final C463110Hz8 LIZ = new C463110Hz8();
    public static C463210HzI LIZIZ;
    public static C463140HzB LIZJ;
    public static boolean LIZLLL;
    public static C463140HzB LJ;
    public static C463120Hz9 LJFF;
    public static WeakReference<Context> LJI;
    public static C455940HnZ LJII;

    public static C463120Hz9 LIZ() {
        C463210HzI c463210HzI = LIZIZ;
        Intrinsics.checkNotNull(c463210HzI);
        return c463210HzI.LIZIZ;
    }

    public static InterfaceC463320HzT LIZJ() {
        C463210HzI c463210HzI = LIZIZ;
        Intrinsics.checkNotNull(c463210HzI);
        return c463210HzI.LJFF;
    }

    public static C455940HnZ LIZLLL() {
        C455940HnZ c455940HnZ = LJII;
        if (c455940HnZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("networkAbility");
            return null;
        }
        return c455940HnZ;
    }

    public static Context LIZIZ() {
        WeakReference<Context> weakReference = LJI;
        if (weakReference != null) {
            Intrinsics.checkNotNull(weakReference);
            Context context = weakReference.get();
            if (context != null) {
                return context;
            }
        }
        C463210HzI c463210HzI = LIZIZ;
        Intrinsics.checkNotNull(c463210HzI);
        return c463210HzI.LIZ;
    }

    public final synchronized void LJI() {
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        SettingsServiceImpl settingsServiceImpl = SettingsServiceImpl.LIZ;
        String appInfo = settingsServiceImpl.LIZ().getAppInfo();
        if (!TextUtils.isEmpty(appInfo)) {
            LJFF = (C463120Hz9) GsonUtils.LIZ(C463120Hz9.class, appInfo);
        }
        String deviceInfo = settingsServiceImpl.LIZ().getDeviceInfo();
        if (!TextUtils.isEmpty(deviceInfo)) {
            LJ = (C463140HzB) GsonUtils.LIZ(C463140HzB.class, deviceInfo);
        }
    }

    public static void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJI == null) {
            LJI = new WeakReference<>(context);
        }
    }

    public final boolean LJFF(C463140HzB deviceInfo) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        if (TextUtils.isEmpty(deviceInfo.LIZ)) {
            C463080Hz5.LIZIZ("DeviceInfo", "DeviceInfo is invalid because did is empty");
            return false;
        }
        if (TextUtils.isEmpty(deviceInfo.LIZIZ)) {
            C463080Hz5.LIZIZ("DeviceInfo", "DeviceInfo is invalid because clientId is empty");
            return false;
        }
        if (TextUtils.isEmpty(deviceInfo.LIZJ)) {
            C463080Hz5.LIZIZ("DeviceInfo", "DeviceInfo is invalid because installId is empty");
            return false;
        }
        LIZJ = deviceInfo;
        try {
            if (!LIZLLL) {
                LJI();
            }
            String strLIZIZ = GsonUtils.LIZIZ(LIZJ);
            if (strLIZIZ != null) {
                SettingsServiceImpl.LIZ.LIZ().LJJLI(strLIZIZ);
            }
            C463210HzI c463210HzI = LIZIZ;
            Intrinsics.checkNotNull(c463210HzI);
            String strLIZIZ2 = GsonUtils.LIZIZ(c463210HzI.LIZIZ);
            if (strLIZIZ2 != null) {
                SettingsServiceImpl.LIZ.LIZ().LLLJIL(strLIZIZ2);
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.us.eng1.com.CommonAbility", "cacheDeviceAndAppInfo", "java/lang/Throwable", ProfileManager.VERSION);
            C463080Hz5.LJ("CommonAbility", "error when cacheDeviceAndAppInfo");
        }
        return true;
    }
}
