package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.system.idl_bridge.XOpenPermissionSettingsMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0pV6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1518170pV6 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[XOpenPermissionSettingsMethod.Permission.values().length];
        try {
            iArr[XOpenPermissionSettingsMethod.Permission.NOTIFICATION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.sys3.idl2.XOpenPermissionSettingsMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[XOpenPermissionSettingsMethod.Permission.LOCATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.xb.sys3.idl2.XOpenPermissionSettingsMethod$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
