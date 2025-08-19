package X;

import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.switchmode.KtvSingModeProcessor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0CGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public /* synthetic */ class C315040CGl {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[KtvSingMode.values().length];
        try {
            iArr[KtvSingMode.AUDIO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.switchmode.KtvSingModeProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KtvSingMode.DIGIT_AVATAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ktv.ktv1.switchmode.KtvSingModeProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KtvSingMode.VIDEO.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.li.ktv.ktv1.switchmode.KtvSingModeProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[KtvSingModeProcessor.SingModeStartType.values().length];
        try {
            iArr2[KtvSingModeProcessor.SingModeStartType.BeSinger.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.li.ktv.ktv1.switchmode.KtvSingModeProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[KtvSingModeProcessor.SingModeStartType.SingModeChange.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.li.ktv.ktv1.switchmode.KtvSingModeProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
