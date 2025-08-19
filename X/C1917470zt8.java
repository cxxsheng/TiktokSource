package X;

import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0zt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917470zt8 {
    public static final Map<String, String> LIZLLL(DitoViewModel ditoViewModel) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        Object obj = ditoViewModel.z.get("dito_user_router_map");
        if (!TypeIntrinsics.isMutableMap(obj) || (map = (Map) obj) == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ditoViewModel.z.put("dito_user_router_map", linkedHashMap);
            return linkedHashMap;
        }
        return map;
    }

    public static final Map<String, String> LIZJ(DitoViewModel ditoViewModel) {
        Map map;
        Intrinsics.checkNotNullParameter(ditoViewModel, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = ditoViewModel.z.get("loading_mob_params");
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

    public static final C1917650ztQ<Object> LIZIZ(String str, Map<String, Object> map) {
        Map map2;
        C1917650ztQ<Object> c1917650ztQ = new C1917650ztQ<>(1, null, new LinkedHashMap(), false);
        Map map3 = (Map) c1917650ztQ.LIZJ();
        if (map3 != null) {
            if (str == null) {
                str = "";
            }
            map3.put("node_tag", str);
        }
        if (map != null && (map2 = (Map) c1917650ztQ.LIZJ()) != null) {
            map2.putAll(map);
        }
        Intrinsics.checkNotNull(c1917650ztQ, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.dito.provider.DitoActionResult<kotlin.Any?>");
        return c1917650ztQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01f8 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:14:0x00d9, B:16:0x00ea, B:18:0x00ee, B:19:0x00f4, B:21:0x00f8, B:28:0x0104, B:29:0x010a, B:31:0x010e, B:35:0x0116, B:37:0x0120, B:38:0x0126, B:40:0x012a, B:45:0x0134, B:46:0x013c, B:50:0x0144, B:51:0x014a, B:53:0x014e, B:55:0x0152, B:56:0x015a, B:61:0x0165, B:62:0x016b, B:64:0x016f, B:66:0x0173, B:67:0x017b, B:72:0x0186, B:73:0x018c, B:75:0x0190, B:77:0x0194, B:78:0x019c, B:85:0x01af, B:86:0x01b5, B:88:0x01b9, B:90:0x01bd, B:91:0x01c1, B:92:0x01c4, B:99:0x01dd, B:100:0x01e3, B:102:0x01e7, B:104:0x01eb, B:105:0x01ef, B:108:0x01f8, B:110:0x0202, B:112:0x0206, B:113:0x020e, B:115:0x0219, B:117:0x0223, B:119:0x0227, B:120:0x022b, B:121:0x022e, B:123:0x0236, B:125:0x0240, B:127:0x0244, B:128:0x0248, B:129:0x024b, B:130:0x024d), top: B:139:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00f8 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:14:0x00d9, B:16:0x00ea, B:18:0x00ee, B:19:0x00f4, B:21:0x00f8, B:28:0x0104, B:29:0x010a, B:31:0x010e, B:35:0x0116, B:37:0x0120, B:38:0x0126, B:40:0x012a, B:45:0x0134, B:46:0x013c, B:50:0x0144, B:51:0x014a, B:53:0x014e, B:55:0x0152, B:56:0x015a, B:61:0x0165, B:62:0x016b, B:64:0x016f, B:66:0x0173, B:67:0x017b, B:72:0x0186, B:73:0x018c, B:75:0x0190, B:77:0x0194, B:78:0x019c, B:85:0x01af, B:86:0x01b5, B:88:0x01b9, B:90:0x01bd, B:91:0x01c1, B:92:0x01c4, B:99:0x01dd, B:100:0x01e3, B:102:0x01e7, B:104:0x01eb, B:105:0x01ef, B:108:0x01f8, B:110:0x0202, B:112:0x0206, B:113:0x020e, B:115:0x0219, B:117:0x0223, B:119:0x0227, B:120:0x022b, B:121:0x022e, B:123:0x0236, B:125:0x0240, B:127:0x0244, B:128:0x0248, B:129:0x024b, B:130:0x024d), top: B:139:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010e A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:14:0x00d9, B:16:0x00ea, B:18:0x00ee, B:19:0x00f4, B:21:0x00f8, B:28:0x0104, B:29:0x010a, B:31:0x010e, B:35:0x0116, B:37:0x0120, B:38:0x0126, B:40:0x012a, B:45:0x0134, B:46:0x013c, B:50:0x0144, B:51:0x014a, B:53:0x014e, B:55:0x0152, B:56:0x015a, B:61:0x0165, B:62:0x016b, B:64:0x016f, B:66:0x0173, B:67:0x017b, B:72:0x0186, B:73:0x018c, B:75:0x0190, B:77:0x0194, B:78:0x019c, B:85:0x01af, B:86:0x01b5, B:88:0x01b9, B:90:0x01bd, B:91:0x01c1, B:92:0x01c4, B:99:0x01dd, B:100:0x01e3, B:102:0x01e7, B:104:0x01eb, B:105:0x01ef, B:108:0x01f8, B:110:0x0202, B:112:0x0206, B:113:0x020e, B:115:0x0219, B:117:0x0223, B:119:0x0227, B:120:0x022b, B:121:0x022e, B:123:0x0236, B:125:0x0240, B:127:0x0244, B:128:0x0248, B:129:0x024b, B:130:0x024d), top: B:139:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[Catch: all -> 0x0254, TryCatch #0 {all -> 0x0254, blocks: (B:14:0x00d9, B:16:0x00ea, B:18:0x00ee, B:19:0x00f4, B:21:0x00f8, B:28:0x0104, B:29:0x010a, B:31:0x010e, B:35:0x0116, B:37:0x0120, B:38:0x0126, B:40:0x012a, B:45:0x0134, B:46:0x013c, B:50:0x0144, B:51:0x014a, B:53:0x014e, B:55:0x0152, B:56:0x015a, B:61:0x0165, B:62:0x016b, B:64:0x016f, B:66:0x0173, B:67:0x017b, B:72:0x0186, B:73:0x018c, B:75:0x0190, B:77:0x0194, B:78:0x019c, B:85:0x01af, B:86:0x01b5, B:88:0x01b9, B:90:0x01bd, B:91:0x01c1, B:92:0x01c4, B:99:0x01dd, B:100:0x01e3, B:102:0x01e7, B:104:0x01eb, B:105:0x01ef, B:108:0x01f8, B:110:0x0202, B:112:0x0206, B:113:0x020e, B:115:0x0219, B:117:0x0223, B:119:0x0227, B:120:0x022b, B:121:0x022e, B:123:0x0236, B:125:0x0240, B:127:0x0244, B:128:0x0248, B:129:0x024b, B:130:0x024d), top: B:139:0x00d9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C1914680zod LIZ(com.bytedance.retrofit2.SsResponse<?> r39, com.bytedance.ies.ugc.aweme.dito.data.DitoPage r40) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1917470zt8.LIZ(com.bytedance.retrofit2.SsResponse, com.bytedance.ies.ugc.aweme.dito.data.DitoPage):X.0zod");
    }
}
