package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.model.SchemaAckType;

/* renamed from: X.14yX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20482214yX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SchemaAckType.values().length];
        LIZ = iArr;
        try {
            iArr[SchemaAckType.ACK_TIME.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.TimerTaskHelper$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[SchemaAckType.ACK_COUNT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.ta.TimerTaskHelper$2", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
