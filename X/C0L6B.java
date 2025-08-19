package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.aweme.creation.base.TextExtraType;

/* renamed from: X.0L6B, reason: invalid class name */
/* loaded from: classes5.dex */
public /* synthetic */ class C0L6B {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TextExtraType.values().length];
        try {
            iArr[TextExtraType.TextExtraTypeHashTag.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.mod2.PublishConfigParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextExtraType.TextExtraTypeUser.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.mod2.PublishConfigParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[TextExtraType.TextExtraTypeAwemeLink.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.so.mod2.PublishConfigParser$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
