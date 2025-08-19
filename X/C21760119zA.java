package X;

import com.bytedance.api.location.ByteLocationClientOption;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19zA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21760119zA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ByteLocationClientOption.LocationMode.values().length];
        LIZ = iArr;
        try {
            iArr[ByteLocationClientOption.LocationMode.Battery_Saving.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.api.loc2.se.ByteLocationManagerImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ByteLocationClientOption.LocationMode.Device_Sensors.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.api.loc2.se.ByteLocationManagerImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[ByteLocationClientOption.LocationMode.Hight_Accuracy.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.api.loc2.se.ByteLocationManagerImpl$1", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
