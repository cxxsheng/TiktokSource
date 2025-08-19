package X;

import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.model.response.PromotionCommentActionDTO;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DXL {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final C0DXP requestParams, final Function1 function1) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        C344780DWv.a.getClass();
        C344780DWv.LJJ(requestParams).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<PromotionCommentActionDTO>() { // from class: X.0DXM
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onNext(PromotionCommentActionDTO promotionCommentActionDTO) {
                boolean z;
                long j;
                PromotionCommentActionDTO t2 = promotionCommentActionDTO;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (requestParams.LIZIZ == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (t2.getStatusCode() == 0) {
                    C0DXP c0dxp = requestParams;
                    if (z) {
                        j = c0dxp.LIZJ + 1;
                    } else {
                        j = c0dxp.LIZJ - 1;
                    }
                    Function1<C0DXR, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(new C0DXR(String.valueOf(c0dxp.LIZ), j, z, 8));
                    }
                    EventBusWrapper.post(new C344790DWw(requestParams.LIZ, z, j));
                    return;
                }
                Function1<C0DXR, Unit> function13 = function1;
                if (function13 == null) {
                    return;
                }
                function13.invoke(new C0DXR(String.valueOf(requestParams.LIZ), requestParams.LIZJ, !z, 8));
            }
        });
    }
}
