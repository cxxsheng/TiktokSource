package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IMixStreamTypeEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P6D, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P6D {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMixStreamTypeEnumParam.values().length];
        try {
            iArr[IMixStreamTypeEnumParam.CLIENT_MIX.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainMixStreamType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMixStreamTypeEnumParam.SERVER_MIX.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.rev1.se.livecore.MainMixStreamType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IMixStreamTypeEnumParam.RTC_CLIENT_MIX.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.rev1.se.livecore.MainMixStreamType$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
