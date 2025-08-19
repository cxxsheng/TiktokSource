package X;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.api.PromitionShareApi;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e13, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076700e13 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, String str, String metaParams, int i2, HashMap activityInfo, String str2, final Function2 callBack) {
        String json;
        Observable<QRCodeInfo> observableError;
        Observable<QRCodeInfo> observableFetchQrInfo;
        Observable<QRCodeInfo> observableSubscribeOn;
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (!activityInfo.isEmpty()) {
            json = GsonUtil.toJson(activityInfo);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        } else {
            json = "";
        }
        PromitionShareApi promitionShareApi = (PromitionShareApi) ECNetworkService.INSTANCE.create("https://aweme.snssdk.com", PromitionShareApi.class);
        if (promitionShareApi == null || (observableFetchQrInfo = promitionShareApi.fetchQrInfo(i, str, metaParams, i2, json, str2)) == null || (observableSubscribeOn = observableFetchQrInfo.subscribeOn(Schedulers.io())) == null || (observableError = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) == null) {
            observableError = Observable.error(new Exception("PromotionShareApi.INSTANCE is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        observableError.subscribe(new Observer<QRCodeInfo>() { // from class: X.0MBn
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<Boolean, QRCodeInfo, Unit> function2 = callBack;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, null);
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(QRCodeInfo qRCodeInfo) {
                List<String> urlList;
                String str3;
                Function2<Boolean, QRCodeInfo, Unit> function2;
                QRCodeInfo t2 = qRCodeInfo;
                Intrinsics.checkNotNullParameter(t2, "t");
                UrlModel urlModelLJJLJ = t2.LJJLJ();
                if (urlModelLJJLJ != null && (urlList = urlModelLJJLJ.getUrlList()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null && C550160Lb9.LIZ(str3) != null && (function2 = callBack) != null) {
                    function2.invoke(Boolean.TRUE, t2);
                }
            }
        });
    }
}
