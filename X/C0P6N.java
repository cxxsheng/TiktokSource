package X;

import com.bytedance.android.livesdk.revenue.service.livecore.IMessageConfigEnumParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0P6N, reason: invalid class name */
/* loaded from: classes8.dex */
public /* synthetic */ class C0P6N {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IMessageConfigEnumParam.values().length];
        try {
            iArr[IMessageConfigEnumParam.MessageConfigReliableOrdered.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.rev1.se.livecore.MainMessageConfig$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
