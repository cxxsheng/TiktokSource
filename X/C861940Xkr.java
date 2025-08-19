package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xkr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861940Xkr {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(Fragment fragment, String btm) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        if (fragment == null) {
            return null;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        return btmSDK.createReportParams(btm, pageFinderVia);
    }
}
