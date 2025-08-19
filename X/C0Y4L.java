package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y4L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y4L {
    public View LIZ;
    public Fragment LIZIZ;
    public SearchBtmInfo LIZJ;
    public Map<String, ? extends Object> LIZLLL;

    public final Map<String, Object> LIZ() {
        String btm;
        Map<String, ? extends Object> map;
        SearchBtmInfo searchBtmInfo = this.LIZJ;
        if (searchBtmInfo != null && (btm = searchBtmInfo.getBtm()) != null && ((map = this.LIZLLL) == null || map.size() == 0)) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            Object obj = this.LIZIZ;
            if (obj == null) {
                obj = this.LIZ;
            }
            PageFinder pageFinderVia = PageFinder.via(obj);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            this.LIZLLL = btmSDK.createReportParams(btm, pageFinderVia);
        }
        return this.LIZLLL;
    }

    public final void LIZIZ(SearchBtmInfo searchBtmInfo) {
        this.LIZJ = searchBtmInfo;
        this.LIZLLL = null;
    }
}
