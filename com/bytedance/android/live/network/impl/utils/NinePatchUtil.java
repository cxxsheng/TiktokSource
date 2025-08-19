package com.bytedance.android.live.network.impl.utils;

import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.common.utility.Lists;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS56S0210000_32;
import kotlin.jvm.internal.ALambdaS81S1000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class NinePatchUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IImageModel imageModel, View view, boolean z, Runnable runnable) {
        String str;
        Intrinsics.checkNotNullParameter(imageModel, "imageModel");
        Intrinsics.checkNotNullParameter(view, "view");
        if (Lists.isEmpty(imageModel.getUrls())) {
            return;
        }
        List<String> urls = imageModel.getUrls();
        if (urls != null) {
            str = urls.get(0);
        } else {
            str = null;
        }
        Observable.just(0).subscribeOn(Schedulers.io()).map(new AFunctionS463S0100000_30((Function1) new ALambdaS81S1000000_30(str, 7), 27)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0210000_32(z, view, runnable, 0), 378), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(193), 378));
    }
}
