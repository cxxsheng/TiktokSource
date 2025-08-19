package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897670Z3i {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(String btm, SearchAiViewModel searchAiViewModel) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(btm, "btm");
        if (searchAiViewModel != null) {
            fragment = searchAiViewModel.b;
        } else {
            fragment = null;
        }
        return LIZ(fragment, btm);
    }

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
