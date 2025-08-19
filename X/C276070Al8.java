package X;

import com.bytedance.android.livesdk.paramtransfer.RoomParamsConsumeStage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Al8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C276070Al8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RoomParamsConsumeStage.values().length];
        try {
            iArr[RoomParamsConsumeStage.CREATE_ROOM_FRAGMENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.par16.BusinessLiveParamsConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RoomParamsConsumeStage.ROOM_FRAGMENT_HANDLE_INTENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.par16.BusinessLiveParamsConsumer$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
