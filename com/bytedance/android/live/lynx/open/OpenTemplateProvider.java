package com.bytedance.android.live.lynx.open;

import Y.AConsumerS134S0100000_47;
import Y.AFunctionS478S0100000_47;
import com.lynx.tasm.provider.AbsTemplateProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class OpenTemplateProvider extends AbsTemplateProvider {
    @Override // com.lynx.tasm.provider.AbsTemplateProvider
    public final void loadTemplate(String url, AbsTemplateProvider.Callback callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Observable.just(url).subscribeOn(Schedulers.io()).flatMap(new AFunctionS478S0100000_47((Function1) AFLambdaS385S0000000_27.get$arr$(3), 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(callback, 11), 7), new AConsumerS134S0100000_47((Function1) new ALambdaS931S0100000_47(callback, 12), 7));
    }
}
