package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0OuM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public /* synthetic */ class C638510OuM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ILiveEffectComposerManager.EffectInstanceType.values().length];
        try {
            iArr[ILiveEffectComposerManager.EffectInstanceType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.lin.ef.LinkComposerHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ILiveEffectComposerManager.EffectInstanceType.RENDER_FILTER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro.lin.ef.LinkComposerHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
