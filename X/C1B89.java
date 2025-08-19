package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PageStyleConfig;

/* renamed from: X.1B89, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1B89 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PageStyleConfig.Theme.values().length];
        try {
            iArr[PageStyleConfig.Theme.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.C2ComposerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PageStyleConfig.Theme.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.im.new8.C2ComposerImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
