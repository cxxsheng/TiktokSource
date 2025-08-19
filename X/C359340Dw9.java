package X;

import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.core.report.EventUploadApi;
import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359340Dw9 {
    public static void LIZ(String action) {
        Observable<Object> observablePost;
        Observable<Object> observableSubscribeOn;
        Intrinsics.checkNotNullParameter(action, "action");
        EventUploadApi eventUploadApi = (EventUploadApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", EventUploadApi.class);
        if (eventUploadApi != null && (observablePost = eventUploadApi.post("sku", "freq", action, System.currentTimeMillis() / 1000)) != null && (observableSubscribeOn = observablePost.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new Consumer() { // from class: X.04YZ
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                }
            }, new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(26), 9));
        }
    }
}
