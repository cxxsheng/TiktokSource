package X;

import com.bytedance.bdp.app.miniapp.se.video.anchor.AnchorType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0x26, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1807710x26 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AnchorType.values().length];
        try {
            iArr[AnchorType.INVALID.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.vi.pu.pro13.VideoAnchorProcessor$processBeforeVideoMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnchorType.APP.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.vi.pu.pro13.VideoAnchorProcessor$processBeforeVideoMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AnchorType.POI.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.vi.pu.pro13.VideoAnchorProcessor$processBeforeVideoMessage$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
