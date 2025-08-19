package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.api.OpenPlatformApi;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oIY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471950oIY {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(MultipartTypedOutput multipartTypedOutput, Function2 function2, Function1 function1) {
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        Single<C941030aUE<C945150aas>> singleUploadImage = ((OpenPlatformApi) C1474120oM3.LIZ().LIZ(OpenPlatformApi.class)).uploadImage(multipartTypedOutput);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = singleUploadImage.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS495S0200000_22(function1, (Function1<? super Throwable, Unit>) function2, (Function2<? super String, ? super String, Unit>) 19), 381), new AConsumerS117S0100000_30((Function1) new ALambdaS886S0100000_2(function1, (Function1<? super Bitmap, Unit>) 48), 381));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static void LIZIZ(final Context context, final String imagePath, final Function1 function1, final Function2 onUploadSuccess, final boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(onUploadSuccess, "onUploadSuccess");
        if (!StringsKt__StringsKt.isBlank(imagePath)) {
            Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.live.openplatform.impl.base.utils.ImageUtils$uploadImage$1
                /* JADX WARN: Removed duplicated region for block: B:48:0x00c3  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
                /* JADX WARN: Removed duplicated region for block: B:55:0x00d9  */
                @Override // io.reactivex.ObservableOnSubscribe
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void subscribe(io.reactivex.ObservableEmitter<java.lang.Object> r12) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 242
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.impl.base.utils.ImageUtils$uploadImage$1.subscribe(io.reactivex.ObservableEmitter):void");
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        } else {
            if (function1 == null) {
                return;
            }
            function1.invoke(new Throwable("image path is empty"));
        }
    }
}
