package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.PromitionShareApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e12, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076690e12 {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(int i, int i2, String itemId, String marketingChannel, String schema, String str, String str2, JSONObject jSONObject, String str3, String str4) {
        Observable<C20660015m7> observableFetchShareInfo;
        Observable<C20660015m7> observableSubscribeOn;
        Observable<C20660015m7> observableObserveOn;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(marketingChannel, "marketingChannel");
        Intrinsics.checkNotNullParameter(schema, "schema");
        PromitionShareApi promitionShareApi = (PromitionShareApi) ECNetworkService.INSTANCE.create("https://ec.snssdk.com", PromitionShareApi.class);
        if (promitionShareApi != null && (observableFetchShareInfo = promitionShareApi.fetchShareInfo(i, i2, itemId, marketingChannel, schema, str, str2, jSONObject, str3, str4)) != null && (observableSubscribeOn = observableFetchShareInfo.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            return observableObserveOn;
        }
        Observable observableError = Observable.error(new Exception("PromotionShareApi.INSTANCE is null"));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }
}
