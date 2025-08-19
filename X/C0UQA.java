package X;

import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0UQA, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UQA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EXTERNAL_CONFIG_TYPE.values().length];
        try {
            iArr[EXTERNAL_CONFIG_TYPE.Gesture.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.con1.externalconfigjudger.ExternalConfigInRoomSetting$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EXTERNAL_CONFIG_TYPE.Component.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.con1.externalconfigjudger.ExternalConfigInRoomSetting$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EXTERNAL_CONFIG_TYPE.OrientationChange.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.con1.externalconfigjudger.ExternalConfigInRoomSetting$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EXTERNAL_CONFIG_TYPE.LongPressPanel.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.con1.externalconfigjudger.ExternalConfigInRoomSetting$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EXTERNAL_CONFIG_TYPE.Service.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.con1.externalconfigjudger.ExternalConfigInRoomSetting$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
