package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.permission.guide.GuideAnimUtil;

/* renamed from: X.15Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public /* synthetic */ class C20547015Ll {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[GuideAnimUtil.AnimType.values().length];
        try {
            iArr[GuideAnimUtil.AnimType.PERMISSION.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.gu.GuideAnimUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[GuideAnimUtil.AnimType.SERVICE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.loc2.per.gu.GuideAnimUtil$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
