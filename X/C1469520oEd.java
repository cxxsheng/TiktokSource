package X;

import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0oEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public /* synthetic */ class C1469520oEd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MountedMiniGameSource.values().length];
        try {
            iArr[MountedMiniGameSource.Toolbar.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min39.to.MiniGameDetailPageDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MountedMiniGameSource.ExplainCard.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.min39.to.MiniGameDetailPageDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
