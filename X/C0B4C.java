package X;

import com.bytedance.android.livesdkapi.service.ILiveRoomPreloadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0B4C, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0B4C {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILiveRoomPreloadService.TriggerState.values().length];
        try {
            iArr[ILiveRoomPreloadService.TriggerState.UNSELECT_TRIGGER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.pre1.LiveSplitEnterRoomUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILiveRoomPreloadService.TriggerState.SELECTED_TRIGGER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.r.pre1.LiveSplitEnterRoomUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
