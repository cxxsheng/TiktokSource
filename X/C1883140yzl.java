package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;

/* renamed from: X.0yzl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public /* synthetic */ class C1883140yzl {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CreativeStyleProgressBuilder.CancelType.values().length];
        try {
            iArr[CreativeStyleProgressBuilder.CancelType.GONE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uik.im.CreativeStyleProgressServiceImpl$CreativeProgressDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CreativeStyleProgressBuilder.CancelType.VISIBLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.uik.im.CreativeStyleProgressServiceImpl$CreativeProgressDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_5S.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.sho.uik.im.CreativeStyleProgressServiceImpl$CreativeProgressDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[CreativeStyleProgressBuilder.CancelType.VISIBLE_AFTER_15S.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.sho.uik.im.CreativeStyleProgressServiceImpl$CreativeProgressDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
