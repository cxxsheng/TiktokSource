package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.system.XOpenPermissionSettingsMethod;

/* renamed from: X.0pUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1518100pUz {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XOpenPermissionSettingsMethod.Permission.values().length];
        try {
            iArr[XOpenPermissionSettingsMethod.Permission.NOTIFICATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.sys3.XOpenPermissionSettingsMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XOpenPermissionSettingsMethod.Permission.LOCATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.sd.xb.cn.sys3.XOpenPermissionSettingsMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XOpenPermissionSettingsMethod.Permission.FINE_LOCATION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.sd.xb.cn.sys3.XOpenPermissionSettingsMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XOpenPermissionSettingsMethod.Permission.PHOTOALBUM.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.sd.xb.cn.sys3.XOpenPermissionSettingsMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
