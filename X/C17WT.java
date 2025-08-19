package X;

import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.17WT, reason: invalid class name */
/* loaded from: classes39.dex */
public /* synthetic */ class C17WT {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FansClubEntranceParams.Page.values().length];
        try {
            iArr[FansClubEntranceParams.Page.VIP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.fan1.pa.FansClubLynxConfigService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FansClubEntranceParams.Page.FansClub.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.pro9.fan1.pa.FansClubLynxConfigService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FansClubEntranceParams.Page.Default.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.pro9.fan1.pa.FansClubLynxConfigService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FansClubEntranceParams.Page.FansGroup.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.pro9.fan1.pa.FansClubLynxConfigService$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
