package X;

import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622810OOe {
    @JvmStatic
    public static boolean LIZIZ(C0OJP c0ojp) {
        String str = c0ojp.LIZJ;
        if (str != null) {
            if (str.length() == 0 || Intrinsics.areEqual(c0ojp.LIZJ, "{}") || Intrinsics.areEqual(c0ojp.LIZJ, "[]") || Intrinsics.areEqual(c0ojp.LIZJ, "null")) {
                return true;
            }
            return false;
        }
        List<C0OJO> list = c0ojp.LIZ;
        if (list == null || list.isEmpty()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static Map LIZJ(Map map, boolean z) {
        C0OJP c0ojpLIZ;
        if (map == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            ECBlockTagsDTO eCBlockTagsDTO = (ECBlockTagsDTO) entry.getValue();
            if (eCBlockTagsDTO != null && (c0ojpLIZ = LIZ(eCBlockTagsDTO, z)) != null) {
                linkedHashMap.put(entry.getKey(), c0ojpLIZ);
            }
        }
        return MapsKt__MapsKt.toMap(linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0OJP LIZ(com.bytedance.android.ec.model.response.ECBlockTagsDTO r12, boolean r13) {
        /*
            r7 = 0
            if (r12 != 0) goto L4
            return r7
        L4:
            com.bytedance.android.ec.model.response.ECETagsDTO r0 = r12.getETags()
            if (r0 == 0) goto L75
            java.lang.String r6 = r0.getETagListSplitter()
        Le:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            com.bytedance.android.ec.model.response.ECETagsDTO r0 = r12.getETags()
            java.lang.String r11 = ""
            if (r0 == 0) goto L77
            java.util.List r0 = r0.getETagList()
            if (r0 == 0) goto L77
            java.util.Iterator r10 = r0.iterator()
            r9 = 0
        L26:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto L77
            java.lang.Object r8 = r10.next()
            int r4 = r9 + 1
            if (r9 >= 0) goto L37
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L37:
            java.util.Map r8 = (java.util.Map) r8
            X.0OJO r3 = new X.0OJO
            if (r8 != 0) goto L41
            java.util.Map r8 = kotlin.collections.MapsKt.emptyMap()
        L41:
            java.util.List r0 = r12.getLabelNames()
            if (r0 == 0) goto L4f
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r0, r9)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L50
        L4f:
            r2 = r11
        L50:
            java.util.List r0 = r12.getTrackTags()
            if (r0 == 0) goto L5e
            java.lang.Object r1 = kotlin.collections.CollectionsKt.getOrNull(r0, r9)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L5f
        L5e:
            r1 = r11
        L5f:
            java.util.List r0 = r12.getEventParams()
            if (r0 == 0) goto L73
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r9)
            java.util.Map r0 = (java.util.Map) r0
        L6b:
            r3.<init>(r8, r2, r1, r0)
            r5.add(r3)
            r9 = r4
            goto L26
        L73:
            r0 = r7
            goto L6b
        L75:
            r6 = r7
            goto Le
        L77:
            if (r13 == 0) goto L8e
            com.bytedance.android.ec.model.response.ECETagsDTO r0 = r12.getETags()     // Catch: java.lang.Exception -> L82
            java.lang.String r4 = com.bytedance.android.shopping.anchorv3.utils.GsonUtil.toJson(r0)     // Catch: java.lang.Exception -> L82
            goto L91
        L82:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.e.mo.res4.ECBlockTagsVO$Companion"
            java.lang.String r2 = "convertToVO"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L8e:
            r4 = r7
            if (r13 == 0) goto Ld5
        L91:
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.util.List r0 = r12.getEventParams()
            if (r0 == 0) goto Ld1
            java.util.Iterator r3 = r0.iterator()
        La0:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Ld1
            java.lang.Object r0 = r3.next()
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto La0
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        Lb6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            if (r0 != 0) goto Lcd
            r0 = r11
        Lcd:
            r7.put(r1, r0)
            goto Lb6
        Ld1:
            java.util.Map r7 = kotlin.collections.MapsKt.toMap(r7)
        Ld5:
            X.0OJP r0 = new X.0OJP
            r0.<init>(r6, r4, r5, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C622810OOe.LIZ(com.bytedance.android.ec.model.response.ECBlockTagsDTO, boolean):X.0OJP");
    }
}
