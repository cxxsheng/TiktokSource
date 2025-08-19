package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.interaction.api.mention.AllowMentionToMeScope;

/* renamed from: X.0W2M, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0W2M {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AllowMentionToMeScope.values().length];
        try {
            iArr[AllowMentionToMeScope.ALLOW_EVERYONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.MentionToMeControlItemAction$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AllowMentionToMeScope.ALLOW_FOLLOWING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.set.ui.act1.MentionToMeControlItemAction$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AllowMentionToMeScope.ALLOW_MUTUAL_FOLLOWED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.set.ui.act1.MentionToMeControlItemAction$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AllowMentionToMeScope.ALLOW_MATE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.set.ui.act1.MentionToMeControlItemAction$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AllowMentionToMeScope.UNKNOWN.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.set.ui.act1.MentionToMeControlItemAction$1$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
