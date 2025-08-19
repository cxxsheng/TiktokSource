package X;

import X.C18ER;
import X.C18ET;
import X.C19818112Zc;
import X.C21400218iD;
import X.C21629519e6;
import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.model.QcpxCouponInfo;
import com.ss.android.ugc.aweme.commercialize.model.QponInfo;
import com.ss.android.ugc.aweme.commercialize.search.util.Api;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18FO, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18FO {
    public static final Api LIZ;

    static {
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://aweme.snssdk.com").create(Api.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        LIZ = (Api) objCreate;
    }

    public static void LIZIZ(final Aweme aweme) {
        AdEventData adEventData;
        String token;
        QcpxCouponInfo qcpxCouponInfo;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        final String str = "";
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (adEventData = awemeRawAdLIZIZ.getAdEventData()) != null && adEventData.getQponInfo() != null) {
            QponInfo qponInfo = adEventData.getQponInfo();
            if (qponInfo == null || (qcpxCouponInfo = qponInfo.getQcpxCouponInfo()) == null || (token = qcpxCouponInfo.getToken()) == null) {
                token = "";
            }
            final boolean z = false;
            LIZ(token, adEventData.getReqId(), String.valueOf(adEventData.getCid()), String.valueOf(adEventData.getAdId()), String.valueOf(adEventData.getProductId()), "201", adEventData.getRoomId()).subscribe(new AConsumerS131S0100000_44((Function1) new Function1<C18ER, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.search.util.SearchAdCouponUtil$requestCoupon$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C18ER c18er) {
                    String str2;
                    AdEventData adEventData2;
                    QponInfo qponInfo2;
                    QcpxCouponInfo qcpxCouponInfo2;
                    String couponType;
                    AdEventData adEventData3;
                    QponInfo qponInfo3;
                    Map<String, Object> eventParams;
                    String strLIZIZ;
                    C18ER c18er2 = c18er;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestCoupon callback ");
                    sb.append(c18er2.LIZ());
                    AdALogHelper.LJIIIIZZ("requestRewardCoupon", StringBuilderCache.release(sb));
                    if (z && c18er2.LIZ() == 0) {
                        C18ET c18etLIZIZ = c18er2.LIZIZ();
                        String strLIZIZ2 = null;
                        if (c18etLIZIZ != null) {
                            strLIZIZ = c18etLIZIZ.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        if (!TextUtils.isEmpty(strLIZIZ)) {
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            C18ET c18etLIZIZ2 = c18er2.LIZIZ();
                            if (c18etLIZIZ2 != null) {
                                strLIZIZ2 = c18etLIZIZ2.LIZIZ();
                            }
                            DmtToast.makeNeutralToast(applicationContext, strLIZIZ2).show();
                        }
                    }
                    if (C21629519e6.LJJJIL(aweme)) {
                        str2 = "image";
                    } else if (aweme.isLive()) {
                        str2 = "live";
                    } else {
                        str2 = UGCMonitor.TYPE_VIDEO;
                    }
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ(str, AwemeRawAdExtensions.LIZIZ(aweme), "coupon_result", str2);
                    HashMap map = new HashMap();
                    Aweme aweme2 = aweme;
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ2 != null && (adEventData3 = awemeRawAdLIZIZ2.getAdEventData()) != null && (qponInfo3 = adEventData3.getQponInfo()) != null && (eventParams = qponInfo3.getEventParams()) != null) {
                        map.putAll(eventParams);
                    }
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ3 != null && (adEventData2 = awemeRawAdLIZIZ3.getAdEventData()) != null && (qponInfo2 = adEventData2.getQponInfo()) != null && (qcpxCouponInfo2 = qponInfo2.getQcpxCouponInfo()) != null && (couponType = qcpxCouponInfo2.getCouponType()) != null) {
                        map.put("qpon_type", couponType);
                    }
                    c19818112ZcLJ.LIZ(map);
                    c19818112ZcLJ.LIZJ(GsonProtectorUtils.toJson(new Gson(), c18er2), "coupon_status");
                    c19818112ZcLJ.LJIIIZ();
                    return Unit.INSTANCE;
                }
            }, 26), new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(125), 26));
        }
    }

    public static Observable LIZ(String token, String str, String creativeId, String adId, String str2, String bizTag, String str3) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(bizTag, "bizTag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestCoupon token:");
        sb.append(token);
        sb.append(" productId:");
        sb.append(str2);
        AdALogHelper.LJIIIIZZ("SearchAdCouponUtil", StringBuilderCache.release(sb));
        Observable<C18ER> observableObserveOn = LIZ.queryLotteryResultForSearch(token, str, creativeId, adId, str2, bizTag, "", str3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
