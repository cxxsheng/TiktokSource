package X;

import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Al9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C276080Al9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RoomParamsConsumeStage.values().length];
        try {
            iArr[RoomParamsConsumeStage.SEND_ENTER_REQUEST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.par16.EnterApiLiveParamsConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
