package X;

import com.bytedance.android.xr.group.room.UpdateAction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xAA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1812710xAA {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[UpdateAction.values().length];
        try {
            iArr[UpdateAction.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.w.di.XrParticipantListDialog$fetchParticipantListData$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[UpdateAction.DELETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.x.w.di.XrParticipantListDialog$fetchParticipantListData$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
