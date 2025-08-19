package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BasicInfo;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BizData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.LoadMoreConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hA0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1197570hA0 extends ViewModel implements InterfaceC1195610h6q {
    public String a;
    public String b;
    public List<String> c;

    public final void Yk1(SearchPhotoRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.setEcomSearchPassThrough(this.a);
        request.setEcomSearchAllPassThrough(this.b);
    }

    public final void Zk1(C1197730hAG request) {
        Intrinsics.checkNotNullParameter(request, "request");
        request.LJIIL = this.a;
        request.LJIILIIL = this.b;
    }

    public final void bl1(C1197550h9y c1197550h9y) {
        String ecomSearchAllPassThrough;
        PhotoSearchBusinessConfig photoSearchBusinessConfig;
        if (c1197550h9y != null && (photoSearchBusinessConfig = c1197550h9y.D) != null) {
            ecomSearchAllPassThrough = photoSearchBusinessConfig.getEcomSearchAllPassThrough();
        } else {
            ecomSearchAllPassThrough = null;
        }
        this.b = ecomSearchAllPassThrough;
    }

    public final void dl1(C1197550h9y c1197550h9y) {
        String ecomSearchPassThrough;
        PhotoSearchBusinessConfig photoSearchBusinessConfig;
        if (c1197550h9y != null && (photoSearchBusinessConfig = c1197550h9y.D) != null) {
            ecomSearchPassThrough = photoSearchBusinessConfig.getEcomSearchPassThrough();
        } else {
            ecomSearchPassThrough = null;
        }
        this.a = ecomSearchPassThrough;
    }

    public final void al1(ECSearchCommodityResponse eCSearchCommodityResponse) {
        String ecomSearchAllPassThrough;
        BizData bizDataLJJLIIIJLJLI;
        BasicInfo basicInfo;
        if (eCSearchCommodityResponse != null && (bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI()) != null && (basicInfo = bizDataLJJLIIIJLJLI.getBasicInfo()) != null) {
            ecomSearchAllPassThrough = basicInfo.getEcomSearchAllPassThrough();
        } else {
            ecomSearchAllPassThrough = null;
        }
        this.b = ecomSearchAllPassThrough;
    }

    public final void cl1(ECSearchCommodityResponse eCSearchCommodityResponse) {
        String ecomSearchPassThrough;
        BizData bizDataLJJLIIIJLJLI;
        LoadMoreConfig loadMoreConfig;
        if (eCSearchCommodityResponse != null && (bizDataLJJLIIIJLJLI = eCSearchCommodityResponse.LJJLIIIJLJLI()) != null && (loadMoreConfig = bizDataLJJLIIIJLJLI.getLoadMoreConfig()) != null) {
            ecomSearchPassThrough = loadMoreConfig.getEcomSearchPassThrough();
        } else {
            ecomSearchPassThrough = null;
        }
        this.a = ecomSearchPassThrough;
    }
}
