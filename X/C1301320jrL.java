package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;

/* renamed from: X.0jrL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public /* synthetic */ class C1301320jrL {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentPageFloorFloorType.values().length];
        try {
            iArr[MomentPageFloorFloorType.FEED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPullWidgetComponent$listenerFloorContentChange$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentPageFloorFloorType.AGGREGATION.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom1.pag.com3.MomentPullWidgetComponent$listenerFloorContentChange$3$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
