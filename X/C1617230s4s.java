package X;

import Y.AConsumerS119S0100000_32;
import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS26S0102000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1617230s4s {
    public static final int LIZ = UtilityKotlinExtentionsKt.LJIIJ(57);
    public static final int LIZIZ = UtilityKotlinExtentionsKt.LJIIJ(63);
    public static final int LIZJ = UtilityKotlinExtentionsKt.LJIIJ(51);

    @JvmStatic
    public static final Disposable LIZ(int i, int i2, HSImageView hSImageView, String imgUrl) {
        Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
        if (hSImageView != null) {
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(new ImageModel(imgUrl, CollectionsKt__CollectionsJVMKt.listOf(imgUrl)));
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS26S0102000_1(i, i2, hSImageView, 0), 108), new AConsumerS119S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(116), 108));
            if (disposableSubscribe != null) {
                return disposableSubscribe;
            }
        }
        Disposable disposableEmpty = Disposables.empty();
        Intrinsics.checkNotNullExpressionValue(disposableEmpty, "empty(...)");
        return disposableEmpty;
    }
}
