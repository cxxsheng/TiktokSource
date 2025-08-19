package X;

import bolts.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.api.FeedApi;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.FeedTimeLineItemList;
import io.reactivex.Observable;
import java.util.Map;

/* renamed from: X.0jdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292810jdc implements FeedApi.RetrofitApi {
    public final FeedApi.RetrofitApi LIZ;

    @Override // com.ss.android.ugc.aweme.feed.api.FeedApi.RetrofitApi
    public final Task<FeedItemList> fetchRecommendFeedV3(String str, int i, long j, long j2, int i2, Integer num, String str2, double d, int i3, int i4, int i5, String str3, String str4, String str5, int i6, String str6, String str7, Integer num2, Integer num3, String str8, Long l, String str9, int i7, String str10, Integer num4, Long l2, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i8, String str18, String str19, String str20, int i9, int i10, int i11, String str21, String str22, int i12, String str23, String str24, int i13, int i14, String str25, boolean z, Map<String, String> map, String str26, String str27, String str28, int i15, Object obj, String str29, boolean z2, String str30, String str31, String str32, int i16, int i17, String str33, int i18, int i19, boolean z3, String str34, int i20, String str35, String str36, Integer num5, Integer num6, String str37, String str38, String str39) {
        String str40 = str7;
        String str41 = str6;
        C1232620i4X.LIZ("feed_params_after_create_retrofit", "feed_params_get_uid_contract");
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_params_get_uid_contract", false);
        }
        LIZ();
        C01AC.LIZ.getClass();
        if (!C01AC.LIZIZ) {
            str41 = null;
            str40 = null;
        }
        return this.LIZ.fetchRecommendFeedV3(str, i, j, j2, i2, num, str2, d, i3, i4, i5, str3, str4, str5, i6, str41, str40, Integer.valueOf(iLIZIZ), num3, str8, l, str9, i7, str10, num4, l2, str11, str12, str13, str14, str15, str16, str17, i8, str18, str19, str20, i9, i10, i11, str21, str22, i12, str23, str24, i13, i14, str25, z, map, str26, str27, str28, i15, obj, str29, z2, str30, str31, str32, i16, i17, str33, i18, i19, z3, str34, i20, str35, str36, num5, num6, str37, str38, str39);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedApi.RetrofitApi
    public final Task<FeedItemList> fetchRecommendFeedV3Post(String str, int i, long j, long j2, int i2, Integer num, String str2, double d, int i3, int i4, int i5, String str3, String str4, String str5, int i6, String str6, String str7, Integer num2, Integer num3, String str8, Long l, String str9, int i7, String str10, Integer num4, Long l2, String str11, String str12, String str13, String str14, String str15, String str16, String str17, int i8, String str18, String str19, String str20, int i9, int i10, int i11, String str21, String str22, int i12, String str23, String str24, int i13, int i14, String str25, boolean z, Map<String, String> map, String str26, String str27, String str28, int i15, Object obj, String str29, boolean z2, String str30, String str31, String str32, int i16, int i17, String str33, int i18, int i19, boolean z3, String str34, int i20, String str35, String str36, Integer num5, JsonObject jsonObject, Integer num6, String str37, String str38) {
        String str39 = str7;
        String str40 = str6;
        C1232620i4X.LIZ("feed_params_after_create_retrofit", "feed_params_get_uid_contract");
        int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_params_get_uid_contract", false);
        }
        LIZ();
        C01AC.LIZ.getClass();
        if (!C01AC.LIZIZ) {
            str40 = null;
            str39 = null;
        }
        return this.LIZ.fetchRecommendFeedV3Post(str, i, j, j2, i2, num, str2, d, i3, i4, i5, str3, str4, str5, i6, str40, str39, Integer.valueOf(iLIZIZ), num3, str8, l, str9, i7, str10, num4, l2, str11, str12, str13, str14, str15, str16, str17, i8, str18, str19, str20, i9, i10, i11, str21, str22, i12, str23, str24, i13, i14, str25, z, map, str26, str27, str28, i15, obj, str29, z2, str30, str31, str32, i16, i17, str33, i18, i19, z3, str34, i20, str35, str36, num5, jsonObject, num6, str37, str38);
    }

    public static void LIZ() {
        C1259950imc c1259950imc = C997103oM.LIZ;
        if (c1259950imc.LJ) {
            c1259950imc.LJI("feed_compose_params", false);
        }
        C1241500iIr.LJ("feed_compose_params");
        C1241500iIr.LIZ(System.currentTimeMillis(), "feed_api_to_net_api");
        if (c1259950imc.LJ) {
            c1259950imc.LIZJ("feed_api_to_net_api", System.currentTimeMillis(), false);
        }
    }

    public C1292810jdc(FeedApi.RetrofitApi retrofitApi) {
        this.LIZ = retrofitApi;
        if (retrofitApi != null) {
        } else {
            throw new IllegalArgumentException("retrofitApi should not be null");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedApi.RetrofitApi
    public final ListenableFuture<FeedItemList> fetchPoiTypeFeeds(int i, Integer num, int i2, String str, String str2, String str3, int i3, long j) {
        return this.LIZ.fetchPoiTypeFeeds(i, num, i2, str, str2, str3, i3, j);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedApi.RetrofitApi
    public final ListenableFuture<FeedTimeLineItemList> fetchTimelineFeed(int i, long j, long j2, int i2, String str, String str2, String str3, int i3) {
        return this.LIZ.fetchTimelineFeed(i, j, j2, i2, str, str2, str3, i3);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedApi.RetrofitApi
    public final Task<FeedItemList> fetchRecommendFeedImmediate(int i, long j, long j2, int i2, Integer num, String str, double d, int i3, int i4, int i5, String str2, String str3, String str4, int i6, String str5, String str6, Integer num2, Integer num3, String str7, Long l, String str8, Integer num4, Long l2, String str9, String str10, String str11, String str12, String str13, String str14, int i7, String str15, String str16, int i8, int i9, int i10, String str17, String str18, int i11, String str19, String str20, String str21) {
        LIZ();
        return this.LIZ.fetchRecommendFeedImmediate(i, j, j2, i2, num, str, d, i3, i4, i5, str2, str3, str4, i6, str5, str6, num2, num3, str7, l, str8, num4, l2, str9, str10, str11, str12, str13, str14, i7, str15, str16, i8, i9, i10, str17, str18, i11, str19, str20, str21);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.FeedApi.RetrofitApi
    public final Observable<FeedItemList> recommendRelateItems(int i, long j, long j2, int i2, Integer num, String str, double d, int i3, int i4, int i5, String str2, String str3, String str4, int i6, String str5, String str6, Integer num2, Integer num3, String str7, Long l, String str8, Integer num4, Long l2, String str9, String str10, String str11, String str12, String str13, int i7, String str14, String str15, int i8, int i9, int i10, String str16, String str17, int i11, String str18, String str19, String str20, int i12, String str21, String str22, int i13, String str23) {
        return this.LIZ.recommendRelateItems(i, j, j2, i2, num, str, d, i3, i4, i5, str2, str3, str4, i6, str5, str6, num2, num3, str7, l, str8, num4, l2, str9, str10, str11, str12, str13, i7, str14, str15, i8, i9, i10, str16, str17, i11, str18, str19, str20, i12, str21, str22, i13, str23);
    }
}
