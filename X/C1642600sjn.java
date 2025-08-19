package X;

import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayActionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0sjn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public /* synthetic */ class C1642600sjn {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TrayActionType.values().length];
        try {
            iArr[TrayActionType.Enter.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.pkTray.CrossRoomTrayView$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
