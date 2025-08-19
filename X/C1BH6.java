package X;

import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BH6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BH6 implements InterfaceC551120Lch {
    public String A;
    public HashMap<String, Object> B;
    public Object C;
    public Integer D;
    public Integer E;
    public int F;
    public Boolean G;
    public String H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public String f4598J;
    public Boolean K;
    public Boolean L;
    public HashMap<String, Object> M;
    public Boolean N;

    /* renamed from: O, reason: collision with root package name */
    public String f4599O;
    public final String P;
    public String Q;
    public String R;
    public final String S;
    public Boolean T;
    public final HashMap<String, Object> U;
    public int a;
    public String b;
    public String c;
    public Long d;
    public Long e;
    public Integer f;
    public final Integer g;
    public final String h;
    public Double i;
    public Integer j;
    public Integer k;
    public Integer l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f4600m;
    public Lazy<Integer> n;
    public Lazy<Integer> o;
    public Integer p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final Boolean f4601t;
    public int u;
    public String v;
    public String w;
    public Boolean x;
    public String y;
    public String z;

    public C1BH6() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BH6)) {
            return false;
        }
        C1BH6 c1bh6 = (C1BH6) obj;
        return this.a == c1bh6.a && Intrinsics.areEqual(this.b, c1bh6.b) && Intrinsics.areEqual(this.c, c1bh6.c) && Intrinsics.areEqual(this.d, c1bh6.d) && Intrinsics.areEqual(this.e, c1bh6.e) && Intrinsics.areEqual(this.f, c1bh6.f) && Intrinsics.areEqual(this.g, c1bh6.g) && Intrinsics.areEqual(this.h, c1bh6.h) && Intrinsics.areEqual((Object) this.i, (Object) c1bh6.i) && Intrinsics.areEqual(this.j, c1bh6.j) && Intrinsics.areEqual(this.k, c1bh6.k) && Intrinsics.areEqual(this.l, c1bh6.l) && Intrinsics.areEqual(this.f4600m, c1bh6.f4600m) && Intrinsics.areEqual(this.n, c1bh6.n) && Intrinsics.areEqual(this.o, c1bh6.o) && Intrinsics.areEqual(this.p, c1bh6.p) && Intrinsics.areEqual(this.q, c1bh6.q) && Intrinsics.areEqual(this.r, c1bh6.r) && Intrinsics.areEqual(this.s, c1bh6.s) && Intrinsics.areEqual(this.f4601t, c1bh6.f4601t) && this.u == c1bh6.u && Intrinsics.areEqual(this.v, c1bh6.v) && Intrinsics.areEqual(this.w, c1bh6.w) && Intrinsics.areEqual(this.x, c1bh6.x) && Intrinsics.areEqual(this.y, c1bh6.y) && Intrinsics.areEqual(this.z, c1bh6.z) && Intrinsics.areEqual(this.A, c1bh6.A) && Intrinsics.areEqual(this.B, c1bh6.B) && Intrinsics.areEqual(this.C, c1bh6.C) && Intrinsics.areEqual(this.D, c1bh6.D) && Intrinsics.areEqual(this.E, c1bh6.E) && this.F == c1bh6.F && Intrinsics.areEqual(this.G, c1bh6.G) && Intrinsics.areEqual(this.H, c1bh6.H) && Intrinsics.areEqual(this.I, c1bh6.I) && Intrinsics.areEqual(this.f4598J, c1bh6.f4598J) && Intrinsics.areEqual(this.K, c1bh6.K) && Intrinsics.areEqual(this.L, c1bh6.L) && Intrinsics.areEqual(this.M, c1bh6.M) && Intrinsics.areEqual(this.N, c1bh6.N) && Intrinsics.areEqual(this.f4599O, c1bh6.f4599O) && Intrinsics.areEqual(this.P, c1bh6.P) && Intrinsics.areEqual(this.Q, c1bh6.Q) && Intrinsics.areEqual(this.R, c1bh6.R) && Intrinsics.areEqual(this.S, c1bh6.S) && Intrinsics.areEqual(this.T, c1bh6.T);
    }

    public final int hashCode() {
        int iHashCode = ((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.f;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.g;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.h;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Double d = this.i;
        int iHashCode7 = (iHashCode6 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num3 = this.j;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.k;
        int iHashCode9 = (iHashCode8 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.l;
        int iHashCode10 = (iHashCode9 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f4600m;
        int iHashCode11 = (iHashCode10 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Lazy<Integer> lazy = this.n;
        int iHashCode12 = (iHashCode11 + (lazy == null ? 0 : lazy.hashCode())) * 31;
        Lazy<Integer> lazy2 = this.o;
        int iHashCode13 = (iHashCode12 + (lazy2 == null ? 0 : lazy2.hashCode())) * 31;
        Integer num7 = this.p;
        int iHashCode14 = (iHashCode13 + (num7 == null ? 0 : num7.hashCode())) * 31;
        String str2 = this.q;
        int iHashCode15 = (iHashCode14 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.r;
        int iHashCode16 = (iHashCode15 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.s;
        int iHashCode17 = (iHashCode16 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.f4601t;
        int iHashCode18 = (((iHashCode17 + (bool == null ? 0 : bool.hashCode())) * 31) + this.u) * 31;
        String str5 = this.v;
        int iHashCode19 = (iHashCode18 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.w;
        int iHashCode20 = (iHashCode19 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.x;
        int iHashCode21 = (iHashCode20 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.y;
        int iHashCode22 = (iHashCode21 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.z;
        int iHashCode23 = (iHashCode22 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.A;
        int iHashCode24 = (iHashCode23 + (str9 == null ? 0 : str9.hashCode())) * 31;
        HashMap<String, Object> map = this.B;
        int iHashCode25 = (iHashCode24 + (map == null ? 0 : map.hashCode())) * 31;
        Object obj = this.C;
        int iHashCode26 = (iHashCode25 + (obj == null ? 0 : obj.hashCode())) * 31;
        Integer num8 = this.D;
        int iHashCode27 = (iHashCode26 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.E;
        int iHashCode28 = (((iHashCode27 + (num9 == null ? 0 : num9.hashCode())) * 31) + this.F) * 31;
        Boolean bool3 = this.G;
        int iHashCode29 = (iHashCode28 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str10 = this.H;
        int iHashCode30 = (iHashCode29 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.I;
        int iHashCode31 = (iHashCode30 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f4598J;
        int iHashCode32 = (iHashCode31 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Boolean bool4 = this.K;
        int iHashCode33 = (iHashCode32 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.L;
        int iHashCode34 = (iHashCode33 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        HashMap<String, Object> map2 = this.M;
        int iHashCode35 = (iHashCode34 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Boolean bool6 = this.N;
        int iHashCode36 = (iHashCode35 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str13 = this.f4599O;
        int iHashCode37 = (iHashCode36 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.P;
        int iHashCode38 = (iHashCode37 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.Q;
        int iHashCode39 = (iHashCode38 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.R;
        int iHashCode40 = (iHashCode39 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.S;
        int iHashCode41 = (iHashCode40 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Boolean bool7 = this.T;
        return iHashCode41 + (bool7 != null ? bool7.hashCode() : 0);
    }

    public final String toString() {
        return "RequestParams(queryType=" + this.a + ", eventType=" + this.b + ", requestFrom=" + this.c + ", maxCursor=" + this.d + ", minCursor=" + this.e + ", count=" + this.f + ", feedStyle=" + this.g + ", awemeId=" + this.h + ", volume=" + this.i + ", refreshType=" + this.j + ", pullType=" + this.k + ", addressBookAccess=" + this.l + ", gpsAccess=" + this.f4600m + ", addressBookAccessLazy=" + this.n + ", gpsAccessLazy=" + this.o + ", screenType=" + this.p + ", feedRecentItems=" + this.q + ", cookieInfo=" + this.r + ", mockInfo=" + this.s + ", isPreload=" + this.f4601t + ", feedType=" + this.u + ", latestClickedIds=" + this.v + ", enterFromAwemeId=" + this.w + ", isLastFeedClicked=" + this.x + ", innerLatestFinishedIds=" + this.y + ", last2hDislikeIds=" + this.z + ", videoCoverShrink=" + this.A + ", extraParam=" + this.B + ", requestContext=" + this.C + ", innerReqIndex=" + this.D + ", innerLatestItemNum=" + this.E + ", useCacheType=" + this.F + ", isOuterFirstReq=" + this.G + ", cacheItemIds=" + this.H + ", needRelatedGid=" + this.I + ", searchIdList=" + this.f4598J + ", isOutOfTime=" + this.K + ", isClickPrefetch=" + this.L + ", extraInfo=" + this.M + ", isTidy=" + this.N + ", preLogId=" + this.f4599O + ", preItemIds=" + this.P + ", preItemFrom=" + this.Q + ", onlyItemId=" + this.R + ", prefetchFrom=" + this.S + ", isChunk=" + this.T + ')';
    }

    @Override // X.InterfaceC551120Lch
    public final String getRequestFrom() {
        return this.c;
    }

    @Override // X.InterfaceC551120Lch
    public final void setRequestFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.c = str;
    }

    public /* synthetic */ C1BH6(int i) {
        this(0, "", "", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void LIZIZ(HashMap<String, Object> map) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        String str;
        String str2;
        String str3;
        Boolean bool;
        Boolean bool2;
        String str4;
        Boolean bool3;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Object obj11 = null;
        if (map != null) {
            obj = map.get("pull_type");
        } else {
            obj = null;
        }
        if ((obj instanceof Integer) && (num4 = (Integer) obj) != null) {
            this.k = Integer.valueOf(num4.intValue());
        }
        if (map != null) {
            obj2 = map.get("request_count");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Integer) && (num3 = (Integer) obj2) != null) {
            this.f = Integer.valueOf(num3.intValue());
        }
        if (map != null) {
            obj3 = map.get("use_cache_type");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof Integer) && (num2 = (Integer) obj3) != null) {
            this.F = num2.intValue();
        }
        if (map != null) {
            obj4 = map.get("refresh_type");
        } else {
            obj4 = null;
        }
        if ((obj4 instanceof Integer) && (num = (Integer) obj4) != null) {
            this.j = Integer.valueOf(num.intValue());
        }
        if (map != null) {
            obj5 = map.get("is_outer_first_req");
        } else {
            obj5 = null;
        }
        if ((obj5 instanceof Boolean) && (bool3 = (Boolean) obj5) != null) {
            this.G = Boolean.valueOf(bool3.booleanValue());
        }
        if (map != null) {
            obj6 = map.get("cache_item_ids");
        } else {
            obj6 = null;
        }
        if ((obj6 instanceof String) && (str4 = (String) obj6) != null) {
            this.H = str4;
        }
        if (map != null) {
            obj7 = map.get("outoftime_refresh");
        } else {
            obj7 = null;
        }
        if ((obj7 instanceof Boolean) && (bool2 = (Boolean) obj7) != null) {
            this.K = Boolean.valueOf(bool2.booleanValue());
        }
        if (map != null) {
            obj8 = map.get("is_tidy");
        } else {
            obj8 = null;
        }
        if ((obj8 instanceof Boolean) && (bool = (Boolean) obj8) != null) {
            this.N = Boolean.valueOf(bool.booleanValue());
        }
        if (map != null) {
            obj9 = map.get("pre_log_id");
        } else {
            obj9 = null;
        }
        if ((obj9 instanceof String) && (str3 = (String) obj9) != null) {
            this.f4599O = str3;
        }
        if (map != null) {
            obj10 = map.get("pre_item_from");
        } else {
            obj10 = null;
        }
        if ((obj10 instanceof String) && (str2 = (String) obj10) != null) {
            this.Q = str2;
        }
        if (map != null) {
            obj11 = map.get("only_item_id");
        }
        if ((obj11 instanceof String) && (str = (String) obj11) != null) {
            this.R = str;
        }
        this.M = map;
    }

    @Override // X.InterfaceC551120Lch
    public final void addClientExtra(String str, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.U.put("unconsume_dual_feature_sequence", value);
    }

    public static C1BH6 LIZ(C1BH6 c1bh6, String str, String str2, String str3) {
        int i = c1bh6.a;
        String eventType = c1bh6.b;
        String requestFrom = c1bh6.c;
        Long l = c1bh6.d;
        Long l2 = c1bh6.e;
        Integer num = c1bh6.f;
        Integer num2 = c1bh6.g;
        String str4 = c1bh6.h;
        Double d = c1bh6.i;
        Integer num3 = c1bh6.j;
        Integer num4 = c1bh6.k;
        Integer num5 = c1bh6.l;
        Integer num6 = c1bh6.f4600m;
        Lazy<Integer> lazy = c1bh6.n;
        Lazy<Integer> lazy2 = c1bh6.o;
        Integer num7 = c1bh6.p;
        String str5 = c1bh6.q;
        String str6 = c1bh6.r;
        String str7 = c1bh6.s;
        Boolean bool = c1bh6.f4601t;
        int i2 = c1bh6.u;
        String str8 = c1bh6.v;
        String str9 = c1bh6.w;
        Boolean bool2 = c1bh6.x;
        String str10 = c1bh6.y;
        String str11 = c1bh6.z;
        String str12 = c1bh6.A;
        HashMap<String, Object> map = c1bh6.B;
        Object obj = c1bh6.C;
        Integer num8 = c1bh6.D;
        Integer num9 = c1bh6.E;
        int i3 = c1bh6.F;
        String str13 = c1bh6.H;
        String str14 = c1bh6.I;
        String str15 = c1bh6.f4598J;
        Boolean bool3 = c1bh6.K;
        Boolean bool4 = c1bh6.L;
        HashMap<String, Object> map2 = c1bh6.M;
        Boolean bool5 = c1bh6.N;
        String str16 = c1bh6.R;
        String str17 = c1bh6.S;
        Boolean bool6 = c1bh6.T;
        c1bh6.getClass();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        return new C1BH6(i, eventType, requestFrom, l, l2, num, num2, str4, d, num3, num4, num5, num6, lazy, lazy2, num7, str5, str6, str7, bool, i2, str8, str9, bool2, str10, str11, str12, map, obj, num8, num9, i3, null, str13, str14, str15, bool3, bool4, map2, bool5, str, str2, str3, str16, str17, bool6);
    }

    public C1BH6(int i, String eventType, String requestFrom, Long l, Long l2, Integer num, Integer num2, String str, Double d, Integer num3, Integer num4, Integer num5, Integer num6, Lazy<Integer> lazy, Lazy<Integer> lazy2, Integer num7, String str2, String str3, String str4, Boolean bool, int i2, String str5, String str6, Boolean bool2, String str7, String str8, String str9, HashMap<String, Object> map, Object obj, Integer num8, Integer num9, int i3, Boolean bool3, String str10, String str11, String str12, Boolean bool4, Boolean bool5, HashMap<String, Object> map2, Boolean bool6, String str13, String str14, String str15, String str16, String str17, Boolean bool7) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        this.a = i;
        this.b = eventType;
        this.c = requestFrom;
        this.d = l;
        this.e = l2;
        this.f = num;
        this.g = num2;
        this.h = str;
        this.i = d;
        this.j = num3;
        this.k = num4;
        this.l = num5;
        this.f4600m = num6;
        this.n = lazy;
        this.o = lazy2;
        this.p = num7;
        this.q = str2;
        this.r = str3;
        this.s = str4;
        this.f4601t = bool;
        this.u = i2;
        this.v = str5;
        this.w = str6;
        this.x = bool2;
        this.y = str7;
        this.z = str8;
        this.A = str9;
        this.B = map;
        this.C = obj;
        this.D = num8;
        this.E = num9;
        this.F = i3;
        this.G = bool3;
        this.H = str10;
        this.I = str11;
        this.f4598J = str12;
        this.K = bool4;
        this.L = bool5;
        this.M = map2;
        this.N = bool6;
        this.f4599O = str13;
        this.P = str14;
        this.Q = str15;
        this.R = str16;
        this.S = str17;
        this.T = bool7;
        this.U = new HashMap<>();
    }
}
