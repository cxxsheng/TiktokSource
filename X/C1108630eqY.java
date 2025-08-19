package X;

import com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeBizServerDataFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.task.core.model.UGUndertakeBizServerResponse;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eqY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108630eqY {
    public static int LIZIZ;
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final List<String> LIZJ = new ArrayList();

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(X.C1104770ekK r11) {
        /*
            java.lang.String r0 = "bizInitData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "canRequestNormalJudge() called with: bizId = "
            r1.append(r0)
            java.lang.String r0 = r11.LIZ()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "UgUndertakeTrigListener"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            java.util.List<java.lang.String> r1 = X.C1108630eqY.LIZJ
            java.lang.String r0 = r11.LIZ()
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            r10 = 0
            if (r0 != 0) goto Lee
            java.lang.String r1 = r11.LIZ()
            if (r1 != 0) goto L34
            java.lang.String r1 = ""
        L34:
            java.util.Map<java.lang.String, X.0eqj> r0 = X.C1108740eqj.LIZJ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r9 = r0.get(r1)
            X.0eqj r9 = (X.C1108740eqj) r9
            if (r9 != 0) goto L48
            X.0eqj r9 = new X.0eqj
            r9.<init>(r1)
            r0.put(r1, r9)
        L48:
            java.util.Map<java.lang.String, X.0ekK> r0 = com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeBizServerDataFetcher.LIZ
            java.lang.String r1 = r9.LIZ
            java.lang.String r0 = "bizId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.Map r0 = com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeBizServerDataFetcher.LIZ()
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r1 = r0.get(r1)
            X.0ekK r1 = (X.C1104770ekK) r1
            if (r1 == 0) goto Lf4
            java.util.List<X.0eqf> r0 = r9.LIZIZ
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf4
            X.0eqc r5 = r1.LIZIZ()
            if (r5 == 0) goto Lf4
            X.0eqg r2 = r5.LIZ()
            r8 = 1000(0x3e8, float:1.401E-42)
            if (r2 == 0) goto Lf2
            java.util.List<X.0eqf> r0 = r9.LIZIZ
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf2
            java.util.List<X.0eqf> r0 = r9.LIZIZ
            java.lang.Object r0 = kotlin.collections.CollectionsKt.last(r0)
            X.0eqf r0 = (X.C1108700eqf) r0
            long r0 = r0.LIZ()
            long r3 = X.C1108740eqj.LIZ()
            long r3 = r3 - r0
            long r0 = (long) r8
            long r3 = r3 / r0
            long r1 = r2.LIZ()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto Lf2
            r0 = 0
        L99:
            java.util.List r7 = r5.LIZIZ()
            if (r0 == 0) goto Lee
            if (r7 == 0) goto Lf4
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Lf4
            boolean r0 = r7.isEmpty()
            if (r0 != 0) goto Lf4
            java.util.List<X.0eqf> r0 = r9.LIZIZ
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lf4
            int r6 = r7.size()
            r5 = 0
        Lba:
            if (r5 >= r6) goto Lf4
            java.lang.Object r2 = r7.get(r5)
            X.0eqd r2 = (X.C1108680eqd) r2
            int r3 = r2.LIZ()
            java.util.List<X.0eqf> r0 = r9.LIZIZ
            int r0 = r0.size()
            if (r0 < r3) goto Lef
            java.util.List<X.0eqf> r1 = r9.LIZIZ
            int r0 = r1.size()
            int r0 = r0 - r3
            java.lang.Object r0 = r1.get(r0)
            X.0eqf r0 = (X.C1108700eqf) r0
            long r3 = X.C1108740eqj.LIZ()
            long r0 = r0.LIZ()
            long r3 = r3 - r0
            long r0 = (long) r8
            long r3 = r3 / r0
            long r1 = r2.LIZIZ()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto Lef
        Lee:
            return r10
        Lef:
            int r5 = r5 + 1
            goto Lba
        Lf2:
            r0 = 1
            goto L99
        Lf4:
            r10 = 1
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1108630eqY.LIZ(X.0ekK):boolean");
    }

    /* JADX WARN: Type inference failed for: r6v1, types: [X.0ekL, java.lang.Object] */
    public static void LIZIZ(List undertakeBizInitDataRequestList) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestTrigBiz() called with: bizInitDataList = ");
        sb.append(undertakeBizInitDataRequestList);
        CrashlyticsWrapper.log(4, "UgUndertakeTrigListener", StringBuilderCache.release(sb));
        ArrayList arrayList = (ArrayList) undertakeBizInitDataRequestList;
        if (arrayList.isEmpty()) {
            return;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("undertake_frame_event", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "biz_request_start"), TuplesKt.to("msg", "")), "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "com.bytedance.android.ug.legacy.undertake_frame.UndertakeFrameReporter", "bizRequestStart", "()V", "0");
        Map<String, C1104770ekK> map = UGUndertakeBizServerDataFetcher.LIZ;
        Callback<UGUndertakeBizServerResponse> callback = new Callback<UGUndertakeBizServerResponse>() { // from class: X.0eqa
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<UGUndertakeBizServerResponse> call, Throwable t2) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFailure() called with: call = ");
                sb2.append(call);
                sb2.append(", t = ");
                sb2.append(t2);
                CrashlyticsWrapper.log(4, "UgUndertakeTrigListener", StringBuilderCache.release(sb2));
                C1108660eqb.LIZ(-10001);
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<UGUndertakeBizServerResponse> call, SsResponse<UGUndertakeBizServerResponse> response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResponse() called with: call = ");
                sb2.append(call);
                sb2.append(", response = ");
                sb2.append(response);
                CrashlyticsWrapper.log(4, "UgUndertakeTrigListener", StringBuilderCache.release(sb2));
                if (response.isSuccessful()) {
                    C1108660eqb.LIZ(0);
                    UGUndertakeBizServerResponse uGUndertakeBizServerResponseBody = response.body();
                    Intrinsics.checkNotNull(uGUndertakeBizServerResponseBody);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryShowUndertakeBiz() called with: undertakeBiz = ");
                    sb3.append(uGUndertakeBizServerResponseBody);
                    CrashlyticsWrapper.log(4, "UgUndertakeTrigListener", StringBuilderCache.release(sb3));
                    C1109260erZ c1109260erZLJJLIIIJLJLI = uGUndertakeBizServerResponseBody.LJJLIIIJLJLI();
                    if (c1109260erZLJJLIIIJLJLI == null) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("tryShowUndertakeBiz() return with: undertakeBizData = ");
                        sb4.append(c1109260erZLJJLIIIJLJLI);
                        CrashlyticsWrapper.log(4, "UgUndertakeTrigListener", StringBuilderCache.release(sb4));
                        return;
                    }
                    C1109240erX.LIZ.getClass();
                    C1109240erX.LIZIZ(c1109260erZLJJLIIIJLJLI, true);
                    return;
                }
                C1108660eqb.LIZ(response.code());
            }
        };
        Intrinsics.checkNotNullParameter(undertakeBizInitDataRequestList, "undertakeBizInitDataRequestList");
        if (!arrayList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = undertakeBizInitDataRequestList.iterator();
            while (it.hasNext()) {
                C1104770ekK c1104770ekK = (C1104770ekK) it.next();
                ?? r6 = new Object() { // from class: X.0ekL

                    @SerializedName("business_id")
                    public String LIZ = "";

                    @SerializedName("extra_data")
                    public final Map<String, Object> LIZIZ = new LinkedHashMap();

                    public final Map<String, Object> LIZ() {
                        return this.LIZIZ;
                    }

                    public final String toString() {
                        return FormatExtensionKtKt.toJSONString(this);
                    }

                    public final void LIZIZ(String str) {
                        this.LIZ = str;
                    }
                };
                r6.LIZIZ(c1104770ekK.LIZ());
                Map<String, Object> mapLIZ = r6.LIZ();
                if (mapLIZ != null) {
                    Map<String, Object> mapEmptyMap = c1104770ekK.LIZLLL;
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    mapLIZ.putAll(mapEmptyMap);
                }
                arrayList2.add(r6);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestUndertakeBiz() called with: requestBizDataList = ");
            sb2.append(arrayList2);
            CrashlyticsWrapper.log(4, "UndertakeBizServerDataFetcher", StringBuilderCache.release(sb2));
            String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.ug.legacy.undertake_frame.UGUndertakeBizServerDataFetcher$requestUndertakeBiz$provider$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second;
            UGUndertakeBizServerDataFetcher.API api = UGUndertakeBizServerDataFetcher.LIZIZ;
            if (api != null) {
                Intrinsics.checkNotNull(str);
                Call<UGUndertakeBizServerResponse> callRequestUndertakeBiz = api.requestUndertakeBiz(str, FormatExtensionKtKt.toJSONString(arrayList2));
                if (callRequestUndertakeBiz != null) {
                    callRequestUndertakeBiz.enqueue(callback);
                }
            }
        }
        Iterator it2 = undertakeBizInitDataRequestList.iterator();
        while (it2.hasNext()) {
            C1104770ekK c1104770ekK2 = (C1104770ekK) it2.next();
            List<String> list = LIZJ;
            String strLIZ = c1104770ekK2.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            ((ArrayList) list).add(strLIZ);
        }
    }
}
