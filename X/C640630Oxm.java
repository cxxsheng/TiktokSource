package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Oxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C640630Oxm {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;
    public static final /* synthetic */ int[] LIZLLL;

    static {
        int[] iArr = new int[Config.VideoCodec.values().length];
        LIZLLL = iArr;
        try {
            iArr[Config.VideoCodec.H264.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZLLL[Config.VideoCodec.BYTEVC1.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr2 = new int[Config.AudioProfile.values().length];
        LIZJ = iArr2;
        try {
            iArr2[Config.AudioProfile.LC.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZJ[Config.AudioProfile.HE.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr3 = new int[Config.Type.values().length];
        LIZIZ = iArr3;
        try {
            iArr3[Config.Type.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZIZ[Config.Type.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        int[] iArr4 = new int[Config.Character.values().length];
        LIZ = iArr4;
        try {
            iArr4[Config.Character.ANCHOR.ordinal()] = 1;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[Config.Character.GUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.a.liv6.sta4.InteractLogService$40", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
