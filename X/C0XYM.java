package X;

import com.bytedance.locallife.poi.poidetail.screenshot.ui.PoiScreenshotPanelFragment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYM, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XYM {
    public static PoiScreenshotPanelFragment LIZ(String originImagePath, List channels, C207464160d screenshotMob, C207461160a env) {
        Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
        Intrinsics.checkNotNullParameter(channels, "channels");
        Intrinsics.checkNotNullParameter(screenshotMob, "screenshotMob");
        Intrinsics.checkNotNullParameter(env, "env");
        PoiScreenshotPanelFragment poiScreenshotPanelFragment = new PoiScreenshotPanelFragment();
        poiScreenshotPanelFragment.originImagePath = originImagePath;
        poiScreenshotPanelFragment.channels = channels;
        poiScreenshotPanelFragment.screenshotMob = screenshotMob;
        poiScreenshotPanelFragment.env = env;
        return poiScreenshotPanelFragment;
    }
}
