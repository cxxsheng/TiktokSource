package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$BusinessCloseType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$CenterBackType;
import com.ss.android.ugc.campaign.api.coin.alienation.BusinessUICreatorConstants$ExtendBackType;

/* renamed from: X.03uE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public /* synthetic */ class C1033503uE {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[BusinessUICreatorConstants$CenterBackType.values().length];
        try {
            iArr[BusinessUICreatorConstants$CenterBackType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BusinessUICreatorConstants$CenterBackType.BLACK_WITH_STROKE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BusinessUICreatorConstants$CenterBackType.WHITE_WITH_STROKE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[BusinessUICreatorConstants$ExtendBackType.values().length];
        try {
            iArr2[BusinessUICreatorConstants$ExtendBackType.NONE.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BusinessUICreatorConstants$ExtendBackType.BLACK_WITH_STROKE.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[BusinessUICreatorConstants$ExtendBackType.WHITE_WITH_STROKE.ordinal()] = 3;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[BusinessUICreatorConstants$BusinessCloseType.values().length];
        try {
            iArr3[BusinessUICreatorConstants$BusinessCloseType.BLACK_WITH_STROKE.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[BusinessUICreatorConstants$BusinessCloseType.WHITE_WITH_STROKE.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.s.a.u.cam.coi.ali1.co.h.AlienationPendantHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
    }
}
