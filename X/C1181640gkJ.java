package X;

import Y.AContinuationS189S0300000_26;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataStream;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.model.RealTimePushTriggerInfo;
import com.ss.android.ugc.aweme.discover.model.request.SearchCommodityChunkListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchCommodityListRequest;
import com.ss.android.ugc.aweme.discover.model.request.SearchCommodityRealTimePushRequest;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.standard.SearchToken;
import com.ss.android.ugc.aweme.settings.ECPredictPrefetchOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181640gkJ implements InterfaceC897260Z1t, ISearchCommodityRequest {
    public static final /* synthetic */ int P = 0;
    public String A;
    public RealTimePushTriggerInfo B;
    public Integer C;
    public boolean D;
    public String E;
    public Integer F;
    public Integer G;
    public Integer H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f3005J;
    public Integer K;
    public boolean L;
    public int M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public String f3006O;
    public boolean a;
    public SearchResultParam b;
    public int d;
    public String f;
    public int g;
    public String i;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f3007m;
    public int n;
    public int o;
    public String p;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f3008t;
    public String u;
    public String v;
    public String w;
    public String x;
    public String z;
    public String c = "";
    public int e = 1;
    public String h = "";
    public String j = "";
    public String q = "";
    public final int y = 1;

    public final Task<SearchCommodityAggregateResponse> LIZLLL() {
        SearchCommodityRealTimePushRequest searchCommodityRealTimePushRequest = new SearchCommodityRealTimePushRequest(this.c);
        LIZIZ(searchCommodityRealTimePushRequest, "goods");
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            return iSearchBusinessServiceLIZIZ.LJJJLL(SearchToken.LIZJ, searchCommodityRealTimePushRequest);
        }
        return null;
    }

    @Override // X.InterfaceC897260Z1t
    public final void cancel() {
        this.a = true;
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.b);
        searchResultShowEventLJIIIIZZ.LJIJ();
        searchResultShowEventLJIIIIZZ.LJIILIIL("CancelableRequest#cancel");
        searchResultShowEventLJIIIIZZ.LJI();
    }

    public final Task<ChunkDataStream<BaseResponse>> LIZJ() {
        if (this.d == 0) {
            C1182980gmT c1182980gmT = C1182980gmT.LIZ;
            C1182980gmT.LJIIIIZZ(this.b).LJIJJ();
        }
        SearchCommodityChunkListRequest searchCommodityChunkListRequest = new SearchCommodityChunkListRequest(this.c);
        LIZIZ(searchCommodityChunkListRequest, "goods");
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            return iSearchBusinessServiceLIZIZ.LJJJLL(SearchToken.LIZJ, searchCommodityChunkListRequest);
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iIntValue;
        int iIntValue2;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16 = ((((this.c.hashCode() * 31) + this.d) * 31) + this.e) * 31;
        int iHashCode17 = 0;
        if (!TextUtils.isEmpty(this.f)) {
            String str = this.f;
            Intrinsics.checkNotNull(str);
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int iHashCode18 = (((((iHashCode16 + iHashCode) * 31) + this.g) * 31) + this.h.hashCode()) * 31;
        if (!TextUtils.isEmpty(this.i)) {
            String str2 = this.i;
            Intrinsics.checkNotNull(str2);
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i = (iHashCode18 + iHashCode2) * 31;
        if (!TextUtils.isEmpty(this.j)) {
            String str3 = this.j;
            Intrinsics.checkNotNull(str3);
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i2 = (i + iHashCode3) * 31;
        if (!TextUtils.isEmpty(this.k)) {
            String str4 = this.k;
            Intrinsics.checkNotNull(str4);
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i3 = i2 + iHashCode4;
        if (!ECPredictPrefetchOptAB.isOpen()) {
            int i4 = i3 * 31;
            if (!TextUtils.isEmpty(this.l)) {
                String str5 = this.l;
                Intrinsics.checkNotNull(str5);
                iHashCode15 = str5.hashCode();
            } else {
                iHashCode15 = 0;
            }
            i3 = i4 + iHashCode15;
        }
        int i5 = i3 * 31;
        if (!TextUtils.isEmpty(this.f3007m)) {
            String str6 = this.f3007m;
            Intrinsics.checkNotNull(str6);
            iHashCode5 = str6.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i6 = (((((i5 + iHashCode5) * 31) + this.n) * 31) + this.o) * 31;
        if (!TextUtils.isEmpty(this.p)) {
            String str7 = this.p;
            Intrinsics.checkNotNull(str7);
            iHashCode6 = str7.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (i6 + iHashCode6) * 31;
        if (!TextUtils.isEmpty(this.q)) {
            String str8 = this.q;
            Intrinsics.checkNotNull(str8);
            iHashCode7 = str8.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i8 = (i7 + iHashCode7) * 31;
        if (!TextUtils.isEmpty(this.r)) {
            String str9 = this.r;
            Intrinsics.checkNotNull(str9);
            iHashCode8 = str9.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i9 = (i8 + iHashCode8) * 31;
        if (TextUtils.isEmpty(null)) {
            int i10 = i9 * 31;
            if (!TextUtils.isEmpty(this.s)) {
                String str10 = this.s;
                Intrinsics.checkNotNull(str10);
                iHashCode9 = str10.hashCode();
            } else {
                iHashCode9 = 0;
            }
            int i11 = (i10 + iHashCode9) * 31;
            if (!TextUtils.isEmpty(this.f3008t)) {
                String str11 = this.f3008t;
                Intrinsics.checkNotNull(str11);
                iHashCode10 = str11.hashCode();
            } else {
                iHashCode10 = 0;
            }
            int i12 = (i11 + iHashCode10) * 31;
            if (!TextUtils.isEmpty(this.u)) {
                String str12 = this.u;
                Intrinsics.checkNotNull(str12);
                iHashCode11 = str12.hashCode();
            } else {
                iHashCode11 = 0;
            }
            int i13 = (i12 + iHashCode11) * 31;
            if (!TextUtils.isEmpty(this.w)) {
                String str13 = this.w;
                Intrinsics.checkNotNull(str13);
                iHashCode12 = str13.hashCode();
            } else {
                iHashCode12 = 0;
            }
            int i14 = (i13 + iHashCode12) * 31;
            if (!TextUtils.isEmpty(this.v)) {
                String str14 = this.v;
                Intrinsics.checkNotNull(str14);
                iHashCode13 = str14.hashCode();
            } else {
                iHashCode13 = 0;
            }
            int i15 = (((i14 + iHashCode13) * 31) + this.y) * 31;
            Integer num = this.G;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i16 = (i15 + iIntValue) * 31;
            Integer num2 = this.H;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            int i17 = (i16 + iIntValue2) * 31;
            if (!TextUtils.isEmpty(this.x)) {
                String str15 = this.x;
                Intrinsics.checkNotNull(str15);
                iHashCode14 = str15.hashCode();
            } else {
                iHashCode14 = 0;
            }
            int i18 = (i17 + iHashCode14) * 31;
            if (!TextUtils.isEmpty(this.z)) {
                String str16 = this.z;
                Intrinsics.checkNotNull(str16);
                iHashCode17 = str16.hashCode();
            }
            return i18 + iHashCode17;
        }
        Intrinsics.checkNotNull(null);
        throw null;
    }

    public final String toString() {
        return "SearchCommodityRequest(canceled=" + this.a + ", searchResultParam=" + this.b + ", keyword='" + this.c + "', cursor=" + this.d + ", requestType=" + this.e + ", searchId=" + this.f + ", correctType=" + this.g + ", searchSource='" + this.h + "', channel=" + this.i + ", enterFrom='" + this.j + "', enterFromSecond=" + this.k + ", format=" + this.l + ", level=" + this.f3007m + ", shownCount=" + this.n + ", count=" + this.o + ", extra=" + this.p + ", fromGroupId=" + this.q + ", ecomSceneId=" + this.r + ", preTab=null, ecomMarketAddress=" + this.s + ", currentPage=" + this.f3008t + ", entranceTab=" + this.u + ", containerParam=null, niceSearchType=null, clientEngineExtra=" + this.v + ", ecomSearchPassThrough=" + this.w + ", showGuideSearchWords=" + this.y + ", searchForceInsertInfo=" + this.z + ')';
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C1181640gkJ.class, obj.getClass())) {
            return false;
        }
        C1181640gkJ c1181640gkJ = (C1181640gkJ) obj;
        if (!Intrinsics.areEqual(this.c, c1181640gkJ.c) || this.d != c1181640gkJ.d || this.e != c1181640gkJ.e || !StringUtils.equal(this.f, c1181640gkJ.f) || this.g != c1181640gkJ.g || !Intrinsics.areEqual(this.h, c1181640gkJ.h) || !StringUtils.equal(this.i, c1181640gkJ.i) || !StringUtils.equal(this.j, c1181640gkJ.j) || !StringUtils.equal(this.k, c1181640gkJ.k)) {
            return false;
        }
        if ((ECPredictPrefetchOptAB.isOpen() || StringUtils.equal(this.l, c1181640gkJ.l)) && StringUtils.equal(this.f3007m, c1181640gkJ.f3007m) && this.n == c1181640gkJ.n && this.o == c1181640gkJ.o && StringUtils.equal(this.p, c1181640gkJ.p) && StringUtils.equal(this.q, c1181640gkJ.q) && StringUtils.equal(this.r, c1181640gkJ.r) && StringUtils.equal(null, null) && StringUtils.equal(this.s, c1181640gkJ.s) && StringUtils.equal(this.f3008t, c1181640gkJ.f3008t) && StringUtils.equal(this.u, c1181640gkJ.u) && StringUtils.equal(this.w, c1181640gkJ.w) && StringUtils.equal(this.v, c1181640gkJ.v) && Intrinsics.areEqual(this.G, c1181640gkJ.G) && Intrinsics.areEqual(this.H, c1181640gkJ.H) && this.y == c1181640gkJ.y && StringUtils.equal(this.x, c1181640gkJ.x) && StringUtils.equal(this.z, c1181640gkJ.z)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.optimize.ISearchCommodityRequest
    public final Task<BaseResponse> LIZ(String tabType, String str) {
        Task taskLJJJLL;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        SearchResultShowEvent searchResultShowEventLJIIIIZZ = C1182980gmT.LJIIIIZZ(this.b);
        ISearchBusinessService.LIZ.getClass();
        C877210YMq.LIZ().LJJJLZIJ();
        C1183110gmg c1183110gmg = C1183110gmg.LIZ;
        C1183120gmh c1183120gmhLIZLLL = C1183110gmg.LIZLLL(this.b);
        c1183120gmhLIZLLL.LJII();
        if (this.d == 0) {
            searchResultShowEventLJIIIIZZ.LJIJJ();
        }
        if (Intrinsics.areEqual(tabType, "ecom_instant")) {
            SearchCommodityListRequest searchCommodityListRequest = new SearchCommodityListRequest(this.c);
            LIZIZ(searchCommodityListRequest, "ecom_instant");
            searchCommodityListRequest.LJJJJ("a1128.b97426.c0.d0");
            searchCommodityListRequest.LJJLIIIJILLIZJL(str);
            ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ == null) {
                return null;
            }
            taskLJJJLL = iSearchBusinessServiceLIZIZ.LJJJLL(SearchToken.LIZJ, searchCommodityListRequest);
        } else {
            SearchCommodityListRequest searchCommodityListRequest2 = new SearchCommodityListRequest(this.c);
            LIZIZ(searchCommodityListRequest2, tabType);
            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ2 == null) {
                return null;
            }
            taskLJJJLL = iSearchBusinessServiceLIZIZ2.LJJJLL(SearchToken.LIZJ, searchCommodityListRequest2);
        }
        if (taskLJJJLL == null) {
            return null;
        }
        return taskLJJJLL.continueWithTask(new AContinuationS189S0300000_26(searchResultShowEventLJIIIIZZ, c1183120gmhLIZLLL, this, 1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.discover.model.request.BaseSearchCommodityListRequest<?> r15, java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1181640gkJ.LIZIZ(com.ss.android.ugc.aweme.discover.model.request.BaseSearchCommodityListRequest, java.lang.String):void");
    }
}
