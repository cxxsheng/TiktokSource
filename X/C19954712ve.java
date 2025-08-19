package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.VideoTagStruct;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19954712ve {
    public static final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Integer> LIZJ = new ConcurrentHashMap<>();
    public static final LinkedHashSet<Long> LIZLLL = SetsKt__SetsKt.linkedSetOf(2011002L, 2011003L, 2024006L, 2024004L, 2029004L, 2009001L, 2019001002L, 2019001001L, 2029003L);
    public static final LinkedHashSet<String> LJ = SetsKt__SetsKt.linkedSetOf("others_homepage", "general_search");
    public static LinkedHashMap<String, Integer> LJFF = new LinkedHashMap<>();
    public static LinkedHashMap<String, Integer> LJI = new LinkedHashMap<>();
    public static LinkedHashMap<String, Integer> LJII = new LinkedHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:21:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.LinkedHashMap LIZIZ(java.lang.String r5) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            int r1 = r5.hashCode()
            r0 = 96673(0x179a1, float:1.35468E-40)
            if (r1 == r0) goto L70
            r0 = 747805177(0x2c9299f9, float:4.166664E-12)
            if (r1 == r0) goto L65
            r0 = 921111605(0x36e70c35, float:6.8857576E-6)
            if (r1 != r0) goto L7b
            java.lang.String r0 = "negative"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L7b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = X.C19954712ve.LIZJ
        L22:
            java.util.Set r1 = r0.entrySet()
            java.lang.String r0 = "<get-entries>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.02C3 r0 = new X.02C3
            r0.<init>()
            java.util.List r2 = kotlin.collections.CollectionsKt.sortedWith(r1, r0)
            r5 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r5)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>(r0)
            java.util.Iterator r2 = r2.iterator()
        L4d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L81
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r3.put(r1, r0)
            goto L4d
        L65:
            java.lang.String r0 = "positive"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L7b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = X.C19954712ve.LIZIZ
            goto L22
        L70:
            java.lang.String r0 = "all"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L7b
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Integer> r0 = X.C19954712ve.LIZ
            goto L22
        L7b:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L22
        L81:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L8f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Laa
            java.lang.Object r0 = r3.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            r4.put(r1, r0)
            int r2 = r2 + 1
            if (r2 < r5) goto L8f
        Laa:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19954712ve.LIZIZ(java.lang.String):java.util.LinkedHashMap");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.LinkedHashMap LIZJ(java.lang.String r13) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.LinkedHashMap r12 = LIZIZ(r13)
            int r0 = r13.hashCode()
            java.lang.String r7 = "negative"
            java.lang.String r6 = "positive"
            java.lang.String r5 = "all"
            r4 = 921111605(0x36e70c35, float:6.8857576E-6)
            r3 = 747805177(0x2c9299f9, float:4.166664E-12)
            r2 = 96673(0x179a1, float:1.35468E-40)
            if (r0 == r2) goto L8d
            if (r0 == r3) goto L84
            if (r0 != r4) goto L96
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto L96
            java.util.LinkedHashMap<java.lang.String, java.lang.Integer> r9 = X.C19954712ve.LJII
        L2a:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            boolean r0 = r9.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L9c
            java.util.Set r0 = r12.entrySet()
            java.util.Iterator r11 = r0.iterator()
        L3f:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r11.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r8 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r10 = r0.intValue()
            java.util.Set r0 = r9.keySet()
            boolean r0 = r0.contains(r8)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r9.get(r8)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L7a
            int r0 = r0.intValue()
        L6f:
            int r10 = r10 - r0
            if (r10 <= 0) goto L3f
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r1.put(r8, r0)
            goto L3f
        L7a:
            r0 = 0
            goto L6f
        L7c:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r1.put(r8, r0)
            goto L3f
        L84:
            boolean r0 = r13.equals(r6)
            if (r0 == 0) goto L96
            java.util.LinkedHashMap<java.lang.String, java.lang.Integer> r9 = X.C19954712ve.LJI
            goto L2a
        L8d:
            boolean r0 = r13.equals(r5)
            if (r0 == 0) goto L96
            java.util.LinkedHashMap<java.lang.String, java.lang.Integer> r9 = X.C19954712ve.LJFF
            goto L2a
        L96:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            goto L2a
        L9c:
            r1 = r12
        L9d:
            int r0 = r13.hashCode()
            if (r0 == r2) goto Lb9
            if (r0 == r3) goto Lb0
            if (r0 != r4) goto Lc2
            boolean r0 = r13.equals(r7)
            if (r0 == 0) goto Lc2
            X.C19954712ve.LJII = r12
            return r1
        Lb0:
            boolean r0 = r13.equals(r6)
            if (r0 == 0) goto Lc2
            X.C19954712ve.LJI = r12
            return r1
        Lb9:
            boolean r0 = r13.equals(r5)
            if (r0 == 0) goto Lc2
            X.C19954712ve.LJFF = r12
            return r1
        Lc2:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19954712ve.LIZJ(java.lang.String):java.util.LinkedHashMap");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String LJ(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1449182198) {
            if (iHashCode != 1537245) {
                switch (iHashCode) {
                    case -2127710522:
                        if (!str.equals("2019001001")) {
                            return "";
                        }
                        return "605";
                    case -2127710521:
                        if (!str.equals("2019001002")) {
                            return "";
                        }
                        return "604";
                    default:
                        switch (iHashCode) {
                            case -1448497004:
                                if (!str.equals("2011002")) {
                                    return "";
                                }
                                return "625";
                            case -1448497003:
                                if (!str.equals("2011003")) {
                                    return "";
                                }
                                return "623";
                            default:
                                switch (iHashCode) {
                                    case -1447484108:
                                        if (!str.equals("2024004")) {
                                            return "";
                                        }
                                        return "618";
                                    case -1447484107:
                                        if (!str.equals("2024005")) {
                                            return "";
                                        }
                                        return "618";
                                    case -1447484106:
                                        if (!str.equals("2024006")) {
                                            return "";
                                        }
                                        return "617";
                                    default:
                                        switch (iHashCode) {
                                            case -1447335154:
                                                if (!str.equals("2029003")) {
                                                    return "";
                                                }
                                                return "636";
                                            case -1447335153:
                                                if (!str.equals("2029004")) {
                                                    return "";
                                                }
                                                return "627";
                                            default:
                                                switch (iHashCode) {
                                                    case 1537215:
                                                        if (!str.equals("2001")) {
                                                            return "";
                                                        }
                                                        return "628";
                                                    case 1537216:
                                                        if (!str.equals("2002")) {
                                                            return "";
                                                        }
                                                        return "635";
                                                    case 1537217:
                                                        if (!str.equals("2003")) {
                                                            return "";
                                                        }
                                                        return "631";
                                                    case 1537218:
                                                        if (!str.equals("2004")) {
                                                            return "";
                                                        }
                                                        return "63301";
                                                    case 1537219:
                                                        if (!str.equals("2005")) {
                                                            return "";
                                                        }
                                                        return "614";
                                                    case 1537220:
                                                        if (!str.equals("2006")) {
                                                            return "";
                                                        }
                                                        return "611";
                                                    case 1537221:
                                                        if (!str.equals("2007")) {
                                                            return "";
                                                        }
                                                        return "626";
                                                    case 1537222:
                                                        if (!str.equals("2008")) {
                                                            return "";
                                                        }
                                                        return "634";
                                                    case 1537223:
                                                        if (!str.equals("2009")) {
                                                            return "";
                                                        }
                                                        return "638";
                                                    default:
                                                        switch (iHashCode) {
                                                            case 1537247:
                                                                if (!str.equals("2012")) {
                                                                    return "";
                                                                }
                                                                return "619";
                                                            case 1537248:
                                                                if (!str.equals("2013")) {
                                                                    return "";
                                                                }
                                                                return "633";
                                                            case 1537249:
                                                                if (!str.equals("2014")) {
                                                                    return "";
                                                                }
                                                                return "607";
                                                            case 1537250:
                                                                if (!str.equals("2015")) {
                                                                    return "";
                                                                }
                                                                return "608";
                                                            case 1537251:
                                                                if (!str.equals("2016")) {
                                                                    return "";
                                                                }
                                                                return "621";
                                                            case 1537252:
                                                                if (!str.equals("2017")) {
                                                                    return "";
                                                                }
                                                                return "616";
                                                            case 1537253:
                                                                if (!str.equals("2018")) {
                                                                    return "";
                                                                }
                                                                return "609";
                                                            default:
                                                                switch (iHashCode) {
                                                                    case 1537276:
                                                                        if (!str.equals("2020")) {
                                                                            return "";
                                                                        }
                                                                        return "603";
                                                                    case 1537277:
                                                                        if (!str.equals("2021")) {
                                                                            return "";
                                                                        }
                                                                        return "602";
                                                                    case 1537278:
                                                                        if (!str.equals("2022")) {
                                                                            return "";
                                                                        }
                                                                        return "612";
                                                                    case 1537279:
                                                                        if (!str.equals("2023")) {
                                                                            return "";
                                                                        }
                                                                        return "606";
                                                                    default:
                                                                        switch (iHashCode) {
                                                                            case 1537281:
                                                                                if (!str.equals("2025")) {
                                                                                    return "";
                                                                                }
                                                                                return "601";
                                                                            case 1537282:
                                                                                if (!str.equals("2026")) {
                                                                                    return "";
                                                                                }
                                                                                return "615";
                                                                            case 1537283:
                                                                                if (!str.equals("2027")) {
                                                                                    return "";
                                                                                }
                                                                                return "613";
                                                                            case 1537284:
                                                                                if (!str.equals("2028")) {
                                                                                    return "";
                                                                                }
                                                                                return "629";
                                                                            case 1537285:
                                                                                if (!str.equals("2029")) {
                                                                                    return "";
                                                                                }
                                                                                return "611";
                                                                            default:
                                                                                return "";
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                }
                        }
                }
            }
            if (!str.equals("2010")) {
                return "";
            }
            return "622";
        }
        if (!str.equals("2009001")) {
            return "";
        }
        return "624";
    }

    public static void LIZLLL(String str, String str2) {
        int iHashCode = str.hashCode();
        int iIntValue = 0;
        if (iHashCode != 96673) {
            if (iHashCode != 747805177) {
                if (iHashCode == 921111605 && str.equals("negative")) {
                    ConcurrentHashMap<String, Integer> concurrentHashMap = LIZJ;
                    Integer num = concurrentHashMap.get(str2);
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    concurrentHashMap.put(str2, Integer.valueOf(iIntValue + 1));
                    return;
                }
                return;
            }
            if (!str.equals("positive")) {
                return;
            }
            ConcurrentHashMap<String, Integer> concurrentHashMap2 = LIZIZ;
            Integer num2 = concurrentHashMap2.get(str2);
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            concurrentHashMap2.put(str2, Integer.valueOf(iIntValue + 1));
            return;
        }
        if (!str.equals("all")) {
            return;
        }
        ConcurrentHashMap<String, Integer> concurrentHashMap3 = LIZ;
        Integer num3 = concurrentHashMap3.get(str2);
        if (num3 != null) {
            iIntValue = num3.intValue();
        }
        concurrentHashMap3.put(str2, Integer.valueOf(iIntValue + 1));
    }

    public static void LIZ(Aweme aweme, String type, String str) {
        String strLJ;
        JSONObject jSONObjectOptJSONObject;
        Long lValueOf;
        JSONObject jSONObjectOptJSONObject2;
        Long lValueOf2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (aweme.getAid() != null) {
            if (Intrinsics.areEqual(str, "homepage_hot")) {
                JSONObject videoTagsV2Json = aweme.getVideoTagsV2Json();
                if (videoTagsV2Json != null && (jSONObjectOptJSONObject = videoTagsV2Json.optJSONObject("level1")) != null && (lValueOf = Long.valueOf(jSONObjectOptJSONObject.optLong("tag_id"))) != null && lValueOf.longValue() > 0) {
                    if (lValueOf.longValue() == 618) {
                        JSONObject videoTagsV2Json2 = aweme.getVideoTagsV2Json();
                        if (videoTagsV2Json2 != null && (jSONObjectOptJSONObject2 = videoTagsV2Json2.optJSONObject("level2")) != null && (lValueOf2 = Long.valueOf(jSONObjectOptJSONObject2.optLong("tag_id"))) != null && lValueOf2.longValue() > 0) {
                            LIZLLL(type, lValueOf2.toString());
                            return;
                        } else {
                            LIZLLL(type, "618");
                            return;
                        }
                    }
                    LIZLLL(type, lValueOf.toString());
                    return;
                }
                return;
            }
            List<VideoTagStruct> list = aweme.videoTag;
            if (list == null) {
                return;
            }
            long j = list.get(0).tagId;
            long j2 = list.get(1).tagId;
            long j3 = list.get(2).tagId;
            LinkedHashSet<Long> linkedHashSet = LIZLLL;
            if (linkedHashSet.contains(Long.valueOf(j2))) {
                strLJ = LJ(String.valueOf(j2));
            } else if (linkedHashSet.contains(Long.valueOf(j3))) {
                strLJ = LJ(String.valueOf(j3));
            } else if (j <= 0) {
                return;
            } else {
                strLJ = LJ(String.valueOf(j));
            }
            if (CollectionsKt___CollectionsKt.contains(LJ, str)) {
                LIZLLL("positive", strLJ);
            } else {
                LIZLLL(type, strLJ);
            }
        }
    }
}
