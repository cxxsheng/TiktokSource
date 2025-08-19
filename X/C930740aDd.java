package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.profile.utils.VSItemType;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public /* synthetic */ class C930740aDd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VSItemType.values().length];
        try {
            iArr[VSItemType.VS_LIVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.li.pr.ut.VsProfileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VSItemType.FIRST_SHOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.li.pr.ut.VsProfileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VSItemType.REPLAY.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.li.pr.ut.VsProfileUtils$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
