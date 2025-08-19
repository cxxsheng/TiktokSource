package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0q1M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1538170q1M {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BulletMixSwitch.ContainerType.values().length];
        try {
            iArr[BulletMixSwitch.ContainerType.CARD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.AnnieBusinessUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletMixSwitch.ContainerType.POPUP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ann.bu.AnnieBusinessUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BulletMixSwitch.ContainerType.FULLSCREEN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.ann.bu.AnnieBusinessUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
