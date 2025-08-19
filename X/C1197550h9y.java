package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.BannerData;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ResultSectionConfig;
import com.ss.android.ugc.aweme.search.vision.model.data.CardItemList;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchBusinessConfig;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h9y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197550h9y extends C898570Z6u {

    @SerializedName("top_card_section")
    public CardItemList A;

    @SerializedName("sort_filter_section")
    public CardItemList B;

    @SerializedName("card_section_list")
    public List<ResultSectionConfig> C;
    public transient PhotoSearchBusinessConfig D;
    public transient ChunkReadingReport E;

    @SerializedName("box_detection")
    public List<String> y;

    @SerializedName("banner_data")
    public BannerData z;

    public final BannerData LJIILLIIL() {
        return this.z;
    }

    public final List<String> LJIIZILJ() {
        return this.y;
    }

    public final List<ResultSectionConfig> LJIJ() {
        return this.C;
    }

    public final CardItemList LJIJI() {
        return this.B;
    }

    public final CardItemList LJIJJ() {
        return this.A;
    }

    @Override // X.C898510Z6o, com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final ChunkReadingReport getChunkReadingReport() {
        return this.E;
    }

    @Override // X.C898510Z6o, X.C1IR8
    public final int ack() {
        return LIZ();
    }

    @Override // X.C898510Z6o, X.C1IR8
    public final int resultStatus() {
        return LJIIIZ();
    }

    @Override // X.C898510Z6o, X.C1IR8
    public final int size() {
        CopyOnWriteArrayList<BusinessDataItem> businessData = getBusinessData();
        if (businessData != null) {
            return businessData.size();
        }
        return 0;
    }

    @Override // X.C898570Z6u, X.C898510Z6o
    public final void LJIIL() {
        super.LJIIL();
        this.D = (PhotoSearchBusinessConfig) GsonProtectorUtils.fromJson(C898070Z4w.LIZ, (JsonElement) getBusinessConfigJson(), PhotoSearchBusinessConfig.class);
    }

    @Override // X.C898570Z6u
    /* renamed from: LJIILL */
    public final C898570Z6u copy() {
        C1197550h9y c1197550h9y = new C1197550h9y();
        copyInto(c1197550h9y);
        c1197550h9y.v = this.v;
        c1197550h9y.w = this.w;
        c1197550h9y.D = this.D;
        return c1197550h9y;
    }

    @Override // X.C898570Z6u, X.C898510Z6o, com.ss.ugc.android.cachalot.core.model.FeedModel
    public final FeedModel copy() {
        C1197550h9y c1197550h9y = new C1197550h9y();
        copyInto(c1197550h9y);
        c1197550h9y.v = this.v;
        c1197550h9y.w = this.w;
        c1197550h9y.D = this.D;
        return c1197550h9y;
    }

    @Override // X.C898510Z6o, com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final void setChunkReadingReport(ChunkReadingReport o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.E = o.copy();
    }
}
