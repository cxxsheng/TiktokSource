package X;

import Y.AConsumerS127S0100000_40;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.utils.KolVideoListRepository;
import com.ss.android.ugc.aweme.commerce.sdk.feed.kolvideo.ECKolVideoListResponse;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS91S1000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.149h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202606149h {
    public static Disposable LIZIZ;
    public static final ConcurrentHashMap<String, ECKolVideoListResponse> LIZ = new ConcurrentHashMap<>(3);
    public static final KolVideoListRepository LIZJ = KolVideoListRepository.a;

    public static void LIZ(String productId, String str, String str2, final Function1 callback) throws JSONException {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Disposable disposable = LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C20630715hO c20630715hO = new C20630715hO();
        c20630715hO.LJ = false;
        c20630715hO.LJFF = true;
        c20630715hO.LJI();
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("force_item_id_list", str);
        }
        if (str2 != null) {
            jSONObject.put("dedup_item_id_list", str2);
        }
        C1046970dF6 c1046970dF6 = new C1046970dF6(productId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), 0, 20, "goods_detail_head", 1);
        LIZJ.getClass();
        LIZIZ = KolVideoListRepository.LJJI(c1046970dF6).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS91S1000000_40(productId, 0), 15), new AConsumerS127S0100000_40((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.utils.KolRequestHelper$preload$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("KolRequestHelper");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload error, ");
                sb.append(th.getMessage());
                ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
                callback.invoke(null);
                return Unit.INSTANCE;
            }
        }, 15));
    }
}
