package X;

import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayActionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1642590sjm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrayActionType.values().length];
        try {
            iArr[TrayActionType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.pkTray.CrossRoomTrayViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TrayActionType.Enter.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.gi.pla.bu.pkTray.CrossRoomTrayViewModel$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
