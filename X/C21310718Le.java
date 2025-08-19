package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;

/* renamed from: X.18Le, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public /* synthetic */ class C21310718Le {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SDKResultCode.values().length];
        LIZ = iArr;
        try {
            iArr[SDKResultCode.NoAccount.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCalendarBridge$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SDKResultCode.ArgumentError.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCalendarBridge$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SDKResultCode.NoPermission.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.lu.im.bro1.br.LuckyCatCalendarBridge$7", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
