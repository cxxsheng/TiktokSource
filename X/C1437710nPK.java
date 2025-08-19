package X;

import com.bytedance.android.live.effect.soundeffect.SoundRepelContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0nPK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1437710nPK {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SoundRepelContext.SoundEffectState.values().length];
        try {
            iArr[SoundRepelContext.SoundEffectState.DISABLE_CAUSE_SOUNDSTICKER.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ToolbarSoundEffectBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SoundRepelContext.SoundEffectState.ENABLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.ToolbarSoundEffectBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SoundRepelContext.SoundEffectState.DISABLE_CAUSE_KTV.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.l.bro.ToolbarSoundEffectBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SoundRepelContext.SoundEffectState.USING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.a.l.bro.ToolbarSoundEffectBehavior$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
