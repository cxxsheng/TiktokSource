package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.mensa.behavior.transform.MensaTransformPhase;

/* renamed from: X.100r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public /* synthetic */ class C192190100r {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MensaTransformPhase.values().length];
        try {
            iArr[MensaTransformPhase.BEFORE_LAYOUT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.co.MensaTransformEngine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MensaTransformPhase.INVOKE_LAYOUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.men1.co.MensaTransformEngine$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
