package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSLGameShowOrClick;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightOpenMethod;

/* renamed from: X.0ULG, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0ULG {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[PadGameSkyLightOpenMethod.values().length];
        try {
            iArr[PadGameSkyLightOpenMethod.MANUAL_CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.gam.sky.mob.PadGameSkyLightMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadGameSkyLightOpenMethod.AUTO_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.cha1.gam.sky.mob.PadGameSkyLightMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[PadGameSLGameShowOrClick.values().length];
        try {
            iArr2[PadGameSLGameShowOrClick.MP_CLICK.ordinal()] = 1;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pad.cha1.gam.sky.mob.PadGameSkyLightMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[PadGameSLGameShowOrClick.MP_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.pad.cha1.gam.sky.mob.PadGameSkyLightMobHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
