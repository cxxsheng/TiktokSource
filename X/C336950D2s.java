package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.bytedance.android.shopping.qrcode.api.QrcodeApi;
import com.bytedance.android.shopping.qrcode.dto.CodeCheckResponseDTO;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336950D2s {
    public static Observable LIZ(String str) {
        Observable<CodeCheckResponseDTO> observableJust;
        QrcodeApi.LIZ.getClass();
        if (C336960D2t.LIZIZ == null) {
            C336960D2t.LIZIZ = (QrcodeApi) ECNetworkService.INSTANCE.create("https://ecom.snssdk.com", QrcodeApi.class);
        }
        QrcodeApi qrcodeApi = C336960D2t.LIZIZ;
        if (qrcodeApi == null || (observableJust = qrcodeApi.checkPromotionSource(str)) == null) {
            CodeCheckResponseDTO.Companion.getClass();
            observableJust = Observable.just(new CodeCheckResponseDTO(null));
        }
        Observable<CodeCheckResponseDTO> observableSubscribeOn = observableJust.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }
}
