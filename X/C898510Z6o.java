package X;

import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReport;
import com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchDynamicTabResponse;
import com.ss.android.ugc.aweme.discover.model.JsonNullToJsonObjectAdapter;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.GlobalConfig;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedModelPatchOp;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Z6o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C898510Z6o extends FeedModel implements InterfaceC1331780keT, InterfaceC1167540gNZ, InterfaceC898550Z6s, C1IR8, ChunkReadingReportSensitive, InterfaceC19877412jB {
    public transient String a;
    public transient GlobalConfig b;
    public transient BusinessConfig c;
    public transient ChunkMetrics d;
    public transient Map<String, ? extends Object> f;
    public transient BaseHttpRequestInfo<?> g;

    @SerializedName("time_cost")
    @JsonAdapter(JsonNullToJsonObjectAdapter.class)
    public JsonObject h;

    @SerializedName("result_status")
    public int j;
    public transient long k;
    public transient boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("patch")
    public C898520Z6p f2646m;

    @SerializedName("is_brief")
    public boolean n;

    @SerializedName("ops")
    public final List<FeedModelPatchOp> o;

    @SerializedName("global_update")
    public final boolean p;

    @SerializedName("chunk_ver")
    public int q;

    @SerializedName("dynamic_tab_v2")
    public final SearchDynamicTabResponse r;

    @SerializedName("loading_copywriting")
    public final JsonObject s;

    /* renamed from: t, reason: collision with root package name */
    public transient ChunkReadingReport f2647t;
    public transient C898540Z6r u;
    public transient String e = "pre";

    @SerializedName("ack")
    public int i = -2;

    public final int LIZ() {
        return this.i;
    }

    @Override // X.InterfaceC898550Z6s
    public final JsonObject LIZJ() {
        return this.h;
    }

    public final int LIZLLL() {
        return this.q;
    }

    public final SearchDynamicTabResponse LJ() {
        return this.r;
    }

    public final boolean LJFF() {
        return this.p;
    }

    public final JsonObject LJI() {
        return this.s;
    }

    public final C898520Z6p LJII() {
        return this.f2646m;
    }

    public final List<FeedModelPatchOp> LJIIIIZZ() {
        return this.o;
    }

    public final int LJIIIZ() {
        return this.j;
    }

    public final boolean LJIIJ() {
        return this.n;
    }

    @Override // X.C1IR8
    public int ack() {
        return this.i;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public ChunkReadingReport getChunkReadingReport() {
        return this.f2647t;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.a;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo<?> getRequestInfo() {
        return this.g;
    }

    @Override // X.C1IR8
    public int resultStatus() {
        return this.j;
    }

    public final ChunkMetrics LIZIZ() {
        ChunkMetrics chunkMetrics = this.d;
        if (chunkMetrics != null) {
            return chunkMetrics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("chunkMetrics");
        return null;
    }

    public final boolean LJIIJJI() {
        if (this.j == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.FeedModel
    public FeedModel copy() {
        C898510Z6o c898510Z6o = new C898510Z6o();
        copyInto(c898510Z6o);
        return c898510Z6o;
    }

    @Override // X.C1IR8
    public int size() {
        CopyOnWriteArrayList<BusinessDataItem> businessData = getBusinessData();
        if (businessData != null) {
            return businessData.size();
        }
        return 0;
    }

    @Override // X.InterfaceC1167540gNZ
    public final C1167510gNW getRequestLog() {
        BaseHttpRequestInfo<?> baseHttpRequestInfo = this.g;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, baseHttpRequestInfo.requestLog, C1167510gNW.class);
    }

    public void LJIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHandleData, this(FeedModel): ");
        sb.append(System.identityHashCode(this));
        CachalotALog.LJ("SearchFeedModel", StringBuilderCache.release(sb));
        LJIILJJIL(getStruct());
        try {
            if (getBusinessConfigJson() != null) {
                this.c = (BusinessConfig) GsonProtectorUtils.fromJson(C898070Z4w.LIZ, (JsonElement) getBusinessConfigJson(), BusinessConfig.class);
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.sea196", "hbuscon", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            CachalotALog.LIZJ("SearchFeedModel", "handleBusinessConfig: data error", e);
        }
        try {
            if (getGlobalConfigJson() != null) {
                this.b = (GlobalConfig) GsonProtectorUtils.fromJson(C898070Z4w.LIZ, getGlobalConfigJson(), GlobalConfig.class);
            }
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.sea196", "hglcon", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            CachalotALog.LIZJ("SearchFeedModel", "handleGlobalConfig: data error", e2);
        }
    }

    public final void LJIILIIL(int i) {
        this.j = i;
    }

    @Override // X.InterfaceC19877412jB
    public final void LJIJJLI(C898540Z6r c898540Z6r) {
        this.u = c898540Z6r;
    }

    @Override // X.C1IR8
    public final void setReceivedTimeStamp(long j) {
        this.k = j;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.a = str;
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo<?> baseHttpRequestInfo) {
        this.g = baseHttpRequestInfo;
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkReadingReportSensitive
    public void setChunkReadingReport(ChunkReadingReport o) {
        Intrinsics.checkNotNullParameter(o, "o");
        this.f2647t = o.copy();
    }

    public static void LJIILJJIL(FeedStructModel feedStructModel) {
        CopyOnWriteArrayList<FeedStructModel> children;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        Integer intOrNull4;
        Integer intOrNull5;
        if (feedStructModel != null && (children = feedStructModel.getChildren()) != null) {
            Iterator<FeedStructModel> it = children.iterator();
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                LJIILJJIL(next);
                Map<String, String> layoutInfo = next.getLayoutInfo();
                if (layoutInfo != null) {
                    HashMap map = new HashMap(layoutInfo);
                    String str = (String) map.get("padding_start");
                    if (str != null && (intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                        map.put("padding_start", String.valueOf(intOrNull5.intValue()));
                    }
                    String str2 = (String) map.get("padding_end");
                    if (str2 != null && (intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                        map.put("padding_end", String.valueOf(intOrNull4.intValue()));
                    }
                    String str3 = (String) map.get("padding_top");
                    if (str3 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3)) != null) {
                        map.put("padding_top", String.valueOf(intOrNull3.intValue()));
                    }
                    String str4 = (String) map.get("padding_bottom");
                    if (str4 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
                        map.put("padding_bottom", String.valueOf(intOrNull2.intValue()));
                    }
                    String str5 = (String) map.get("item_gap");
                    if (str5 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str5)) != null) {
                        map.put("item_gap", String.valueOf(intOrNull.intValue()));
                    }
                    next.setLayoutInfo(map);
                }
            }
        }
    }
}
