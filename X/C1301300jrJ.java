package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;

/* renamed from: X.0jrJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1301300jrJ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentPageFloorFloorType.values().length];
        try {
            iArr[MomentPageFloorFloorType.CAMERA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPageFloorComponent$observeVM$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentPageFloorFloorType.FEED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPageFloorComponent$observeVM$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentPageFloorFloorType.AGGREGATION.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPageFloorComponent$observeVM$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
