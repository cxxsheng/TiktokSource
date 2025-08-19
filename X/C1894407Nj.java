package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.07Nj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public /* synthetic */ class C1894407Nj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PaidInteractEntry.values().length];
        try {
            iArr[PaidInteractEntry.CONTROL_ENTRY_DANMAKU.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.abl.int3.PaidReplayInteractAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PaidInteractEntry.CONTROL_ENTRY_GRAVITY_ORIENTATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.vsc.pai.abl.int3.PaidReplayInteractAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PaidInteractEntry.CONTROL_ENTRY_GESTURE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.vsc.pai.abl.int3.PaidReplayInteractAbility$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
