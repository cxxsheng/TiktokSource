package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.screenshot.PoiScreenshotType;

/* renamed from: X.0osa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public /* synthetic */ class C1494290osa {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PoiScreenshotType.values().length];
        try {
            iArr[PoiScreenshotType.POI.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.scr.PoiScreenshotShareManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
