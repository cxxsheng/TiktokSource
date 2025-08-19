package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$RouteInfoType;

/* renamed from: X.160B, reason: invalid class name */
/* loaded from: classes38.dex */
public /* synthetic */ class C160B {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiMapConstants$RouteInfoType.values().length];
        try {
            iArr[PoiMapConstants$RouteInfoType.DRIVE_INFO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiMapOptHeaderViewHolder$bind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PoiMapConstants$RouteInfoType.MULTI_TAB.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.ada.vie.PoiMapOptHeaderViewHolder$bind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
