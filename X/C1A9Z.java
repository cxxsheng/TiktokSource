package X;

import com.bytedance.android.format.live.rips.interaction.nocleanscreen.player.video.SwitchType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1A9Z, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1A9Z {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SwitchType.values().length];
        try {
            iArr[SwitchType.FROM_VIDEO_TO_IMAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.for.l.ri.int1.nocleanscreen.pl.vi.FormatLiveVideoContentPlayerUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SwitchType.FROM_NONE_TO_IMAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.for.l.ri.int1.nocleanscreen.pl.vi.FormatLiveVideoContentPlayerUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SwitchType.FROM_IMAGE_TO_IMAGE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.for.l.ri.int1.nocleanscreen.pl.vi.FormatLiveVideoContentPlayerUI$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
