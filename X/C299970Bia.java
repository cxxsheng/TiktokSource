package X;

import com.bytedance.android.live.liveinteract.revenue.guestlink.model.GuestLinkJsbType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Bia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C299970Bia {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GuestLinkJsbType.values().length];
        try {
            iArr[GuestLinkJsbType.ENTER_CHANNEL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gue4.GuestLinkWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GuestLinkJsbType.HANDLE_SERVER_EXCEPTION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.liv1.rev1.gue4.GuestLinkWidget$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
