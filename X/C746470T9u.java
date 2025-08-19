package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;

/* renamed from: X.0T9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public /* synthetic */ class C746470T9u {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[IAVPublishService.QuickPublishFrom.values().length];
        try {
            iArr[IAVPublishService.QuickPublishFrom.EDIT_PAGE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.cam1.pu.bas1.InfiniShortCutPublishEntrance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[IAVPublishService.QuickPublishFrom.PUBLISH_PAGE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.so.cam1.pu.bas1.InfiniShortCutPublishEntrance$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
