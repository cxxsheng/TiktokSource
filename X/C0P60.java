package X;

import com.bytedance.android.livesdk.revenue.service.livecore.main.IRTCStreamIndexEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P60, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P60 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IRTCStreamIndexEnumParam.values().length];
        try {
            iArr[IRTCStreamIndexEnumParam.STREAM_INDEX_MAIN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainRTCStreamIndex$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
