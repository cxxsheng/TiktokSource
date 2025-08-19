package X;

import android.content.Context;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv3.repository.AnchorV3Repository;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionAutoApplyCouponRequestParam;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionAutoApplyCouponResponse;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329120CoV {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(PromotionAutoApplyCouponRequestParam requestParam, final Function2 callBack) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        AnchorV3Repository.a.getClass();
        Observable observableSubscribeOn = ((AbstractFetcher) AnchorV3Repository.c.getValue()).request(requestParam).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        observableSubscribeOn.observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionAutoApplyCouponResponse>() { // from class: X.0CoW
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(PromotionAutoApplyCouponResponse promotionAutoApplyCouponResponse) {
                PromotionAutoApplyCouponResponse t2 = promotionAutoApplyCouponResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                callBack.invoke(t2.getToast(), t2.getCouponIds());
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String string;
                Context applicationContext;
                Intrinsics.checkNotNullParameter(e, "e");
                Function2<String, String, Unit> function2 = callBack;
                Context applicationContext2 = ECAppInfoService.INSTANCE.getApplicationContext();
                if (applicationContext2 != null && (applicationContext = applicationContext2.getApplicationContext()) != null) {
                    string = applicationContext.getString(R.string.__res_0x7f116154);
                } else {
                    string = null;
                }
                function2.invoke(string, null);
            }
        });
    }
}
