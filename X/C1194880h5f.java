package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.visualsearch.model.BoxSuggestWord;
import com.ss.android.ugc.aweme.search.visualsearch.model.SuggestWord;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194880h5f extends C898510Z6o {

    @SerializedName("related_search_images")
    public List<C1194990h5q> A;
    public transient List<SuggestWord> B;
    public transient BoxSuggestWord C;
    public transient ChunkReadingReport D;

    @SerializedName("tos_id")
    public String v;

    @SerializedName("cur_box_detection")
    public C1195710h70 w;

    @SerializedName("mmod_list")
    public List<? extends C1195150h66> x;

    @SerializedName("ocr_info_list")
    public List<? extends C1195150h66> y;

    @SerializedName("vision_extra")
    public JsonObject z;

    public final List<C1195150h66> LJIILL() {
        return this.x;
    }

    public final List<C1195150h66> LJIILLIIL() {
        return this.y;
    }

    public final List<C1194990h5q> LJIIZILJ() {
        return this.A;
    }

    public final String LJIJ() {
        return this.v;
    }

    public final JsonObject LJIJI() {
        return this.z;
    }

    @Override // X.C898510Z6o, com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final ChunkReadingReport getChunkReadingReport() {
        return this.D;
    }

    @Override // X.C898510Z6o, X.C1IR8
    public final int size() {
        CopyOnWriteArrayList<BusinessDataItem> businessData = getBusinessData();
        if (businessData != null) {
            return businessData.size();
        }
        List<? extends C1195150h66> list = this.x;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // X.C898510Z6o
    public final void LJIIL() {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        super.LJIIL();
        try {
            JsonObject businessConfigJson = getBusinessConfigJson();
            if (businessConfigJson != null && (jsonElement2 = businessConfigJson.get(MiPushMessage.KEY_EXTRA)) != null) {
                asJsonObject = jsonElement2.getAsJsonObject();
                if (asJsonObject != null && (jsonElement3 = asJsonObject.get("suggest_word")) != null) {
                    this.B = (List) C898070Z4w.LIZ.fromJson(jsonElement3, new TypeToken<List<? extends SuggestWord>>() { // from class: X.0gy1
                    }.getType());
                }
            } else {
                asJsonObject = null;
            }
            if (C1194680h5L.LIZ() && asJsonObject != null && (jsonElement = asJsonObject.get("is_first_load")) != null && jsonElement.getAsBoolean()) {
                this.C = (BoxSuggestWord) C898070Z4w.LIZ.fromJson(asJsonObject.get("box_suggest_word"), BoxSuggestWord.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.n.mo.vis31", "ohd", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualSearchFeedModel(ack=");
        sb.append(LIZ());
        sb.append(", resultStatus=");
        sb.append(LJIIIZ());
        sb.append(", tosId=");
        sb.append(this.v);
        sb.append(", mmodObj=");
        sb.append(this.x);
        sb.append(", curBoxDetection=");
        sb.append(this.w);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C898510Z6o, com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public final void setChunkReadingReport(ChunkReadingReport o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.D = o.copy();
    }
}
