package com.bytedance.android.live.openplatform.impl.miniappanchor.coupon;

import X.AbstractC1465370o7w;
import X.C07Y1;
import X.C12M5;
import X.C1463590o54;
import X.C1474120oM3;
import X.C1637570sbg;
import X.C260910A4g;
import X.C268930AZc;
import X.C945080aal;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.CouponApi;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.subjects.CompletableSubject;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS46S0301000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnchorCouponContextService extends AbstractC1465370o7w {
    public final Map<Integer, C260910A4g> a;

    public final void LJII() {
        autoDispose(LJI(this, 3, AFLambdaS388S0000000_30.get$arr$(197)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorCouponContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new LinkedHashMap();
    }

    public static Disposable LJI(final AnchorCouponContextService anchorCouponContextService, final int i, Function1 onSuccess) {
        Observable<C12M5<C260910A4g>> observableFetchSendCouponEntranceInfo;
        AFLambdaS383S0000000_25 onFail = AFLambdaS383S0000000_25.get$arr$(88);
        anchorCouponContextService.getClass();
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch send coupon entrance info, scene: ");
        sb.append(i);
        C268930AZc.LIZJ("AnchorCouponContextService", StringBuilderCache.release(sb));
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        CouponApi couponApi = (CouponApi) C1474120oM3.LIZ().LIZ(CouponApi.class);
        int i2 = 1;
        if (((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
            if (i == 2) {
                i2 = 2;
            }
            observableFetchSendCouponEntranceInfo = couponApi.fetchSendCouponEntranceInfoBOE("https://boe-webcast.amemv.com/open/promotion/show_coupon_entrance/", i2);
        } else {
            if (i == 2) {
                i2 = 2;
            }
            observableFetchSendCouponEntranceInfo = couponApi.fetchSendCouponEntranceInfo(i2);
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        final Disposable disposableSubscribe = observableFetchSendCouponEntranceInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS46S0301000_30(anchorCouponContextService, (AnchorCouponContextService) i, (int) onSuccess, (Function1<? super C260910A4g, Unit>) onFail, (Function1<? super Throwable, Unit>) 8), 386), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(onFail, (Function1<? super C1463590o54, Unit>) 869), 386));
        Disposable disposableSubscribe2 = new CompletableSubject().doOnDispose(new Action() { // from class: X.0oKm
            @Override // io.reactivex.functions.Action
            public final void run() {
                disposableSubscribe.dispose();
                anchorCouponContextService.a.put(Integer.valueOf(i), null);
            }
        }).subscribe();
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        return disposableSubscribe2;
    }

    public final void LJIIIIZZ(Context context, int i, List<String> list) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        C260910A4g c260910A4g = (C260910A4g) ((LinkedHashMap) this.a).get(Integer.valueOf(i));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open coupon page, scene: ");
        sb.append(i);
        sb.append(", info: ");
        if (c260910A4g == null) {
            obj = "null";
        } else {
            obj = c260910A4g;
        }
        sb.append(obj);
        C268930AZc.LIZJ("AnchorCouponContextService", StringBuilderCache.release(sb));
        if (c260910A4g == null) {
            return;
        }
        String jumpUrl = c260910A4g.getJumpUrl();
        StringBuilder sb2 = null;
        if (jumpUrl != null) {
            C07Y1 c07y1 = new C07Y1(jumpUrl);
            C07Y1 c07y1LIZLLL = c07y1.LIZLLL("url");
            if (list != null && !list.isEmpty()) {
                for (String str2 : list) {
                    if (str2.length() > 0) {
                        if (sb2 == null) {
                            sb2 = new StringBuilder();
                        } else {
                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                        sb2.append(str2);
                    }
                }
                if (sb2 != null) {
                    String strEncode = URLEncoder.encode(sb2.toString(), "UTF-8");
                    c07y1.LIZIZ(Constants.APP_ID, strEncode);
                    c07y1LIZLLL.LIZIZ(Constants.APP_ID, strEncode);
                }
            }
            if (getOpenPlatformContext().LJ()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c07y1.LIZIZ("is_in_live", str);
            c07y1LIZLLL.LIZIZ("is_in_live", str);
            Uri uriLIZJ = c07y1.LIZJ();
            if (uriLIZJ != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("coupon page result uri: ");
                sb3.append(uriLIZJ);
                C268930AZc.LIZJ("AnchorCouponContextService", StringBuilderCache.release(sb3));
                ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uriLIZJ);
            }
        }
    }
}
