package X;

import com.bytedance.android.goldboxentrance.container.view.FloatStaySide;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0fOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public /* synthetic */ class C1129830fOk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FloatStaySide.values().length];
        try {
            iArr[FloatStaySide.SideLeft.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.gol16.con.v.GoldBoxFloatLayoutNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatStaySide.SideRight.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.gol16.con.v.GoldBoxFloatLayoutNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FloatStaySide.SideAuto.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.gol16.con.v.GoldBoxFloatLayoutNew$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
