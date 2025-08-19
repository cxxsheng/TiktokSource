package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.business.homepage.grid.PadHomepageGridStyle;

/* renamed from: X.0ULa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774870ULa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PadHomepageGridStyle.values().length];
        try {
            iArr[PadHomepageGridStyle.MESSAGE_TRANSFER_BUTTON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ho.gri.PadHomepageGridStyleController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PadHomepageGridStyle.MESSAGE_TITLE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pad.ho.gri.PadHomepageGridStyleController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
