package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.PostLayoutType;

/* renamed from: X.1DXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public /* synthetic */ class C2261761DXv {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PostLayoutType.values().length];
        try {
            iArr[PostLayoutType.single.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.vh.com7.VideoCoverAccessibilityComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PostLayoutType.waterfall.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab2.vh.com7.VideoCoverAccessibilityComponent$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
