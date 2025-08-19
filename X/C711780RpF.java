package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.nlepro.operate.effect.RewindParams;

/* renamed from: X.0RpF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public /* synthetic */ class C711780RpF {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RewindParams.Type.values().length];
        try {
            iArr[RewindParams.Type.VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.as.ed.nle1.NLEEffectManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[RewindParams.Type.AUDIO.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.as.ed.nle1.NLEEffectManagerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
