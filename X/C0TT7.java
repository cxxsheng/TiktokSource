package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleSnackBarType;

/* renamed from: X.0TT7, reason: invalid class name */
/* loaded from: classes11.dex */
public /* synthetic */ class C0TT7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[CreativeStyleSnackBarType.values().length];
        try {
            iArr[CreativeStyleSnackBarType.DELETE_POST.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uik.im.CreativeStyleSnackBarServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
