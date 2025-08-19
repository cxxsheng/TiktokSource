package X;

import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXHostService;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.store.tabkit.ssr.SSRApiChunk;
import com.bytedance.android.shopping.store.tabkit.ssr.SSRRequestBody;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604480NgZ {
    public static final ConcurrentHashMap<String, C604470NgY> LIZ = new ConcurrentHashMap<>();

    public static String LIZ(String url, String ssrUrl, Map initData, Map globalProps, boolean z) {
        boolean z2;
        IECAnnieXHostService eCAnnieXHostService;
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        if (url != null && !StringsKt__StringsKt.isBlank(url)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && ssrUrl != null && !StringsKt__StringsKt.isBlank(ssrUrl)) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C604470NgY c604470NgY = new C604470NgY();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(ssrUrl, "ssrUrl");
            IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
            if (iECHostService != null && (eCAnnieXHostService = iECHostService.getECAnnieXHostService()) != null) {
                Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("X-Accept-Engine-Version", eCAnnieXHostService.LJFF()), TuplesKt.to("X-Lynx-Ssr-Accept-Type", "binary_v1"));
                SSRRequestBody sSRRequestBody = new SSRRequestBody(C620302Ni.LIZJ(initData), C620302Ni.LIZJ(globalProps));
                c604470NgY.LIZJ(null, "t_tab_ssr_request_start");
                ((SSRApiChunk) ECNetworkService.INSTANCE.create(ssrUrl, SSRApiChunk.class)).post(ssrUrl, mapEmptyMap, mapMapOf, sSRRequestBody).subscribeOn(Schedulers.io()).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(c604470NgY, 393), 80), new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(c604470NgY, 394), 80));
                if (z) {
                    c604470NgY.LIZJ(null, "t_tab_ssr_fetch_anchor_url_res");
                    ECLiveHybridUtil eCLiveHybridUtil = ECLiveHybridUtil.INSTANCE;
                    ALambdaS898S0100000_14 aLambdaS898S0100000_14 = new ALambdaS898S0100000_14(c604470NgY, 392);
                    eCLiveHybridUtil.getClass();
                    ECLiveHybridUtil.LIZJ(url, aLambdaS898S0100000_14);
                }
                LIZ.put(string, c604470NgY);
                return string;
            }
        }
        return null;
    }
}
