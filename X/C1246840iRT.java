package X;

import com.bytedance.helios.statichook.config.ApiHookConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246840iRT {
    public static final C1246840iRT LJ = new C1246840iRT();
    public static final HashMap<String, Integer> LIZ = new HashMap<>(ApiHookConfig.LIZIZ.size());
    public static final HashMap<Integer, C1246360iQh> LIZIZ = new HashMap<>(ApiHookConfig.LIZIZ.size());
    public static final Set<Integer> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Integer[]{100106, 100205, 100404, 100405, 200000, 200001, 200002, 200004, 100496, 100497, 100498, 100499});
    public static final List<C1246360iQh> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new C1246360iQh[]{new C1246360iQh(200000, null, "Location", "loc", null, 0, CollectionsKt__CollectionsJVMKt.listOf("location"), null, 370), new C1246360iQh(200001, null, "Location", "loc", null, 0, CollectionsKt__CollectionsJVMKt.listOf("location"), null, 370), new C1246360iQh(200002, null, "Location", "loc", null, 0, CollectionsKt__CollectionsJVMKt.listOf("location"), null, 370), new C1246360iQh(200004, null, "Location", "loc", null, 0, CollectionsKt__CollectionsJVMKt.listOf("location"), null, 370), new C1246360iQh(100496, null, "NativeAudioRecord", "nar", null, 0, CollectionsKt__CollectionsJVMKt.listOf("audio"), null, 370), new C1246360iQh(100497, null, "NativeAudioRecord", "nar", null, 0, CollectionsKt__CollectionsJVMKt.listOf("audio"), null, 370), new C1246360iQh(100498, null, "NativeAudioRecord", "nar", null, 0, CollectionsKt__CollectionsJVMKt.listOf("audio"), null, 370), new C1246360iQh(100499, null, "NativeAudioRecord", "nar", null, 0, CollectionsKt__CollectionsJVMKt.listOf("audio"), null, 370)});

    static {
        for (C1246850iRU apiHookDef : ApiHookConfig.LIZIZ.values()) {
            Intrinsics.checkExpressionValueIsNotNull(apiHookDef, "apiHookDef");
            int i = apiHookDef.LIZ;
            if (!LIZJ.contains(Integer.valueOf(i))) {
                HashMap<Integer, C1246360iQh> map = LIZIZ;
                Integer numValueOf = Integer.valueOf(i);
                String str = apiHookDef.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(str, "apiHookDef.abstractOfApi");
                String str2 = apiHookDef.LIZLLL;
                Intrinsics.checkExpressionValueIsNotNull(str2, "apiHookDef.resourceName");
                String str3 = apiHookDef.LIZJ;
                Intrinsics.checkExpressionValueIsNotNull(str3, "apiHookDef.resourceId");
                int i2 = apiHookDef.LJFF;
                String[] strArr = apiHookDef.LJ;
                Intrinsics.checkExpressionValueIsNotNull(strArr, "apiHookDef.permissions");
                String[] strArr2 = apiHookDef.LJI;
                Intrinsics.checkExpressionValueIsNotNull(strArr2, "apiHookDef.dataTypes");
                List list = ArraysKt___ArraysKt.toList(strArr2);
                String str4 = apiHookDef.LJIIIZ;
                Intrinsics.checkExpressionValueIsNotNull(str4, "apiHookDef.invokeType");
                map.put(numValueOf, new C1246360iQh(i, str, str2, str3, strArr, i2, list, str4, 64));
                HashMap<String, Integer> map2 = LIZ;
                String str5 = apiHookDef.LIZIZ;
                Intrinsics.checkExpressionValueIsNotNull(str5, "apiHookDef.abstractOfApi");
                map2.put(str5, Integer.valueOf(i));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Sensitive API Monitor Business use ");
                sb.append(i);
                sb.append(" as a virtual API ID. Please reconfigure a new ID.");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        for (C1246360iQh c1246360iQh : LIZLLL) {
            LIZIZ.put(Integer.valueOf(c1246360iQh.LIZ), c1246360iQh);
        }
        for (Map.Entry<String, C1246860iRV> entry : C1248860iUj.LIZIZ.entrySet()) {
            entry.getKey();
            int i3 = entry.getValue().LIZIZ;
            String str6 = entry.getValue().LIZ;
            if (str6 != null) {
                String lowerCase = str6.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf(lowerCase);
                String str7 = entry.getValue().LIZ;
                String str8 = entry.getValue().LIZ;
                if (str8 != null) {
                    String lowerCase2 = str8.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "(this as java.lang.String).toLowerCase()");
                    C1246360iQh c1246360iQh2 = new C1246360iQh(i3, null, str7, lowerCase2, null, 0, listListOf, null, 370);
                    HashMap<Integer, C1246360iQh> map3 = LIZIZ;
                    map3.put(Integer.valueOf(entry.getValue().LIZIZ), c1246360iQh2);
                    int i4 = entry.getValue().LIZJ;
                    String str9 = entry.getValue().LIZ;
                    if (str9 != null) {
                        String lowerCase3 = str9.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase3, "(this as java.lang.String).toLowerCase()");
                        List listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(lowerCase3);
                        String str10 = entry.getValue().LIZ;
                        String str11 = entry.getValue().LIZ;
                        if (str11 != null) {
                            String lowerCase4 = str11.toLowerCase();
                            Intrinsics.checkNotNullExpressionValue(lowerCase4, "(this as java.lang.String).toLowerCase()");
                            map3.put(Integer.valueOf(entry.getValue().LIZJ), new C1246360iQh(i4, null, str10, lowerCase4, null, 0, listListOf2, null, 370));
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
            } else {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
        }
    }

    public static C1246360iQh LIZ(int i) {
        HashMap<Integer, C1246360iQh> map = LIZIZ;
        switch (i) {
            case 100106:
                i = 100101;
                break;
            case 100205:
                i = 100201;
                break;
            case 100404:
                i = 100401;
                break;
            case 100405:
                i = 100403;
                break;
        }
        return map.get(Integer.valueOf(i));
    }

    public static Integer LIZIZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 200000) {
                return 100000;
            }
            if (num.intValue() == 200001) {
                return 100001;
            }
            if (num.intValue() == 200002) {
                return 100002;
            }
            if (num.intValue() == 200004) {
                return 100004;
            }
            return num;
        }
        return num;
    }
}
