package X;

import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0zt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917460zt7 {
    public static final boolean LJ(DitoPage ditoPage) {
        Object obj;
        DitoPageInfo pageInfo;
        Map<String, Object> data;
        Object obj2 = null;
        if (ditoPage != null && (pageInfo = ditoPage.getPageInfo()) != null && (data = pageInfo.getData()) != null) {
            obj = data.get("end_chunk_for_FMP");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            obj2 = obj;
        }
        return Intrinsics.areEqual(obj2, Boolean.TRUE);
    }

    public static final Map<String, String> LIZLLL(DitoViewModel ditoViewModel) {
        Map map;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = ditoViewModel.A.get("loading_mob_params");
        if ((obj instanceof Map) && (map = (Map) obj) != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    key = null;
                }
                Object value = entry.getValue();
                if (!(value instanceof String)) {
                    value = null;
                }
                if (key != null && value != null) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c4 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:14:0x00a5, B:16:0x00b6, B:18:0x00ba, B:19:0x00c0, B:21:0x00c4, B:28:0x00d0, B:29:0x00d6, B:31:0x00da, B:35:0x00e2, B:37:0x00ec, B:38:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0108, B:50:0x0110, B:51:0x0116, B:53:0x011a, B:55:0x011e, B:56:0x0126, B:61:0x0131, B:62:0x0137, B:64:0x013b, B:66:0x013f, B:67:0x0147, B:72:0x0152, B:73:0x0158, B:75:0x015c, B:77:0x0160, B:78:0x0168, B:85:0x017b, B:86:0x0181, B:88:0x0185, B:90:0x0189, B:91:0x018d, B:92:0x0190, B:99:0x01a9, B:100:0x01af, B:102:0x01b3, B:104:0x01b7, B:105:0x01bb, B:108:0x01c4, B:110:0x01ce, B:112:0x01d2, B:113:0x01da, B:115:0x01e5, B:117:0x01ef, B:119:0x01f3, B:120:0x01f7, B:121:0x01fa, B:123:0x0202, B:125:0x020c, B:127:0x0210, B:128:0x0214, B:129:0x0217, B:130:0x0219), top: B:138:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00c4 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:14:0x00a5, B:16:0x00b6, B:18:0x00ba, B:19:0x00c0, B:21:0x00c4, B:28:0x00d0, B:29:0x00d6, B:31:0x00da, B:35:0x00e2, B:37:0x00ec, B:38:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0108, B:50:0x0110, B:51:0x0116, B:53:0x011a, B:55:0x011e, B:56:0x0126, B:61:0x0131, B:62:0x0137, B:64:0x013b, B:66:0x013f, B:67:0x0147, B:72:0x0152, B:73:0x0158, B:75:0x015c, B:77:0x0160, B:78:0x0168, B:85:0x017b, B:86:0x0181, B:88:0x0185, B:90:0x0189, B:91:0x018d, B:92:0x0190, B:99:0x01a9, B:100:0x01af, B:102:0x01b3, B:104:0x01b7, B:105:0x01bb, B:108:0x01c4, B:110:0x01ce, B:112:0x01d2, B:113:0x01da, B:115:0x01e5, B:117:0x01ef, B:119:0x01f3, B:120:0x01f7, B:121:0x01fa, B:123:0x0202, B:125:0x020c, B:127:0x0210, B:128:0x0214, B:129:0x0217, B:130:0x0219), top: B:138:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00da A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:14:0x00a5, B:16:0x00b6, B:18:0x00ba, B:19:0x00c0, B:21:0x00c4, B:28:0x00d0, B:29:0x00d6, B:31:0x00da, B:35:0x00e2, B:37:0x00ec, B:38:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0108, B:50:0x0110, B:51:0x0116, B:53:0x011a, B:55:0x011e, B:56:0x0126, B:61:0x0131, B:62:0x0137, B:64:0x013b, B:66:0x013f, B:67:0x0147, B:72:0x0152, B:73:0x0158, B:75:0x015c, B:77:0x0160, B:78:0x0168, B:85:0x017b, B:86:0x0181, B:88:0x0185, B:90:0x0189, B:91:0x018d, B:92:0x0190, B:99:0x01a9, B:100:0x01af, B:102:0x01b3, B:104:0x01b7, B:105:0x01bb, B:108:0x01c4, B:110:0x01ce, B:112:0x01d2, B:113:0x01da, B:115:0x01e5, B:117:0x01ef, B:119:0x01f3, B:120:0x01f7, B:121:0x01fa, B:123:0x0202, B:125:0x020c, B:127:0x0210, B:128:0x0214, B:129:0x0217, B:130:0x0219), top: B:138:0x00a5 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2 A[Catch: all -> 0x0220, TryCatch #0 {all -> 0x0220, blocks: (B:14:0x00a5, B:16:0x00b6, B:18:0x00ba, B:19:0x00c0, B:21:0x00c4, B:28:0x00d0, B:29:0x00d6, B:31:0x00da, B:35:0x00e2, B:37:0x00ec, B:38:0x00f2, B:40:0x00f6, B:45:0x0100, B:46:0x0108, B:50:0x0110, B:51:0x0116, B:53:0x011a, B:55:0x011e, B:56:0x0126, B:61:0x0131, B:62:0x0137, B:64:0x013b, B:66:0x013f, B:67:0x0147, B:72:0x0152, B:73:0x0158, B:75:0x015c, B:77:0x0160, B:78:0x0168, B:85:0x017b, B:86:0x0181, B:88:0x0185, B:90:0x0189, B:91:0x018d, B:92:0x0190, B:99:0x01a9, B:100:0x01af, B:102:0x01b3, B:104:0x01b7, B:105:0x01bb, B:108:0x01c4, B:110:0x01ce, B:112:0x01d2, B:113:0x01da, B:115:0x01e5, B:117:0x01ef, B:119:0x01f3, B:120:0x01f7, B:121:0x01fa, B:123:0x0202, B:125:0x020c, B:127:0x0210, B:128:0x0214, B:129:0x0217, B:130:0x0219), top: B:138:0x00a5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C2400691Irg LIZJ(com.bytedance.retrofit2.SsResponse<?> r41) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1917460zt7.LIZJ(com.bytedance.retrofit2.SsResponse):X.1Irg");
    }

    public static final C1917600ztL<Object> LIZIZ(String str, Map<String, Object> map) {
        Map map2;
        C1917600ztL<Object> c1917600ztL = new C1917600ztL<>(1, null, new LinkedHashMap(), false);
        Map map3 = (Map) c1917600ztL.LIZLLL();
        if (map3 != null) {
            if (str == null) {
                str = "";
            }
            map3.put("node_tag", str);
        }
        if (map != null && (map2 = (Map) c1917600ztL.LIZLLL()) != null) {
            map2.putAll(map);
        }
        Intrinsics.checkNotNull(c1917600ztL, "null cannot be cast to non-null type com.bytedance.locallife.dito.provider.DitoActionResult<kotlin.Any?>");
        return c1917600ztL;
    }

    public static final C1914690zoe LIZ(SsResponse<?> ssResponse, DitoPage ditoPage) {
        Intrinsics.checkNotNullParameter(ssResponse, "<this>");
        List<Header> listHeaders = ssResponse.headers();
        Intrinsics.checkNotNullExpressionValue(listHeaders, "this.headers()");
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10)), 16));
        for (Header header : listHeaders) {
            Pair pair = TuplesKt.to(header.getName(), header.getValue());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        C1914690zoe c1914690zoe = new C1914690zoe(ditoPage, linkedHashMap, 4);
        boolean z = c1914690zoe.LIZJ.put("DITO_HTTP_REQUEST_INFO", LIZJ(ssResponse)) instanceof C2400691Irg;
        return c1914690zoe;
    }
}
