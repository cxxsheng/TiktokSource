package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.perf.EffectMemoryPreloader;

/* renamed from: X.0RU2, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RU2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[EffectMemoryPreloader.ConditionCheckResult.values().length];
        try {
            iArr[EffectMemoryPreloader.ConditionCheckResult.ALLOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.per1.EffectMemoryPreloader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[EffectMemoryPreloader.ConditionCheckResult.BLOCK_MEMORY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.st.per1.EffectMemoryPreloader$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
