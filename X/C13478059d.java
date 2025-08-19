package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.059d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C13478059d {
    public static Observable LIZ() {
        ImageModel imageModel = new ImageModel();
        imageModel.mUrls = ArraysKt___ArraysKt.toMutableList(new String[]{C669080Q6d.LIZ.getValue()});
        Observable<Bitmap> observableObserveOn = LiveImageUtils.LJIIJ(imageModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
