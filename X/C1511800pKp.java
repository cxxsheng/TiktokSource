package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.entity.GoodsBizCodeInfo;
import com.bytedance.locallife.pdp.entity.GoodsBizCodeRealInfo;
import com.bytedance.locallife.pdp.net.GoodsDetailRequestApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.bean.PoiRouterExtra;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511800pKp {
    public static GoodsDetailBizContainerFragment LIZ(C1511810pKq params) {
        String string;
        final String queryParameter;
        GoodsDetailRequestApi goodsDetailRequestApiLIZJ;
        long jLongValue;
        Intrinsics.checkNotNullParameter(params, "params");
        List<String> list = GoodsDetailBizContainerFragment.V4;
        long j = params.LIZ;
        boolean z = params.LIZIZ;
        boolean z2 = params.LIZJ;
        Uri uri = params.LIZLLL;
        InterfaceC1361680lQh<View> interfaceC1361680lQh = params.LJ;
        DialogInterfaceOnCancelListenerC1334380kif dialogInterfaceOnCancelListenerC1334380kif = params.LJFF;
        C16ME c16me = params.LJI;
        String str = params.LJII;
        Boolean bool = params.LJIIIIZZ;
        final C1503460p7N c1503460p7N = new C1503460p7N(PoiRouterExtra.DEFAULT.routerMode);
        boolean zBooleanValue = false;
        if (uri != null && !C028N.LIZ(uri.getQueryParameter("biz_code"))) {
            int i = C1490540omX.LIZ;
            C1490530omW c1490530omW = (C1490530omW) HostServiceUtilsKt.LJJJJLI().LIZ(C1490530omW.class, null, "life_service_biz_code");
            if (c1490530omW == null) {
                c1490530omW = new C1490530omW("");
            }
            Boolean boolLIZ = c1490530omW.LIZ();
            if (boolLIZ != null && boolLIZ.booleanValue() && (queryParameter = uri.getQueryParameter("activity_id")) != null) {
                final String queryParameter2 = uri.getQueryParameter("detail_enter_page");
                final String queryParameter3 = uri.getQueryParameter("detail_enter_method");
                final String queryParameter4 = uri.getQueryParameter("enter_from");
                final String queryParameter5 = uri.getQueryParameter("enter_method");
                C1908320zeN c1908320zeN = GoodsDetailRequestApi.LIZ;
                Map<String, String> headers = HostServiceUtilsKt.LJJIJLIJ().LJIIJJI(uri);
                c1908320zeN.getClass();
                Intrinsics.checkNotNullParameter(headers, "headers");
                if (headers.isEmpty()) {
                    goodsDetailRequestApiLIZJ = c1908320zeN.LIZ();
                } else {
                    goodsDetailRequestApiLIZJ = C1908320zeN.LIZJ(headers);
                }
                Observable<GoodsBizCodeInfo> observableSubscribeOn = goodsDetailRequestApiLIZJ.getProductBizCode(queryParameter).subscribeOn(Schedulers.io());
                C1490530omW c1490530omW2 = (C1490530omW) HostServiceUtilsKt.LJJJJLI().LIZ(C1490530omW.class, null, "life_service_biz_code");
                if (c1490530omW2 == null) {
                    c1490530omW2 = new C1490530omW("");
                }
                Long lLIZIZ = c1490530omW2.LIZIZ();
                if (lLIZIZ != null) {
                    jLongValue = lLIZIZ.longValue();
                } else {
                    jLongValue = 500;
                }
                observableSubscribeOn.timeout(jLongValue, TimeUnit.MILLISECONDS).blockingSubscribe(new Consumer() { // from class: X.0p7M
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        String bizCode;
                        GoodsBizCodeRealInfo data;
                        GoodsBizCodeRealInfo data2;
                        GoodsBizCodeInfo goodsBizCodeInfo = (GoodsBizCodeInfo) obj;
                        C1503460p7N c1503460p7N2 = c1503460p7N;
                        String bizCode2 = null;
                        if (goodsBizCodeInfo != null && (data2 = goodsBizCodeInfo.getData()) != null) {
                            bizCode = data2.getBizCode();
                        } else {
                            bizCode = null;
                        }
                        c1503460p7N2.LIZ = bizCode;
                        c1503460p7N.LIZIZ = PoiRouterExtra.BIZ_CODE_REQ.routerMode;
                        String str2 = queryParameter2;
                        String str3 = queryParameter3;
                        String str4 = queryParameter4;
                        String str5 = queryParameter5;
                        if (goodsBizCodeInfo != null && (data = goodsBizCodeInfo.getData()) != null) {
                            bizCode2 = data.getBizCode();
                        }
                        C1009800cH9.LIZ(str2, str3, str4, str5, "0", bizCode2);
                    }
                }, new Consumer() { // from class: X.0p7L
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        C1009800cH9.LIZ(queryParameter2, queryParameter3, queryParameter4, queryParameter5, ProfileManager.VERSION, null);
                        InterfaceC1912620zlJ interfaceC1912620zlJLJIIIIZZ = HostServiceUtilsKt.LJIIIIZZ();
                        if (interfaceC1912620zlJLJIIIIZZ != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("request for product biz code failed, productId = ");
                            sb.append(queryParameter);
                            interfaceC1912620zlJLJIIIIZZ.LIZ(StringBuilderCache.release(sb));
                        }
                    }
                });
            }
        }
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragment = new GoodsDetailBizContainerFragment();
        Bundle bundle = new Bundle();
        if (uri != null) {
            string = uri.toString();
        } else {
            string = null;
        }
        bundle.putString("router_uri", string);
        bundle.putBoolean("is_full", z);
        bundle.putString("dito_trace_session_id", str);
        bundle.putBoolean("behavior_influence_all_page", z2);
        bundle.putLong("launch_timestamps", j);
        bundle.putString("biz_code_from_independent_request", c1503460p7N.LIZ);
        bundle.putString("router_mode", String.valueOf(c1503460p7N.LIZIZ));
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        bundle.putBoolean("is_split_page", zBooleanValue);
        goodsDetailBizContainerFragment.setArguments(bundle);
        goodsDetailBizContainerFragment.H2 = interfaceC1361680lQh;
        goodsDetailBizContainerFragment.M = dialogInterfaceOnCancelListenerC1334380kif;
        goodsDetailBizContainerFragment.P2 = c16me;
        return goodsDetailBizContainerFragment;
    }
}
