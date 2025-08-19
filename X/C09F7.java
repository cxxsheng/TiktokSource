package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09F7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09F7 {
    public static final void LIZ(Fragment fragment, Map map) {
        String string;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams("c841571.d0", pageFinderVia).entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && (string = value.toString()) != null) {
                ((HashMap) map).put(key, string);
            }
        }
    }

    public static final void LIZIZ(EventMapBuilder eventMapBuilder, Fragment fragment) {
        String string;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        for (Map.Entry<String, Object> entry : btmSDK.createReportParams("a1128.b876950.c0.d0", pageFinderVia).entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value != null && (string = value.toString()) != null) {
                eventMapBuilder.appendParam(key, string);
            }
        }
    }
}
