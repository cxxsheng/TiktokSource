package X;

import Y.AConsumerS118S0100000_31;
import Y.AFunctionS470S0200000_31;
import com.bytedance.android.annie.bridge.method.abs.PreloadResourceResultModel;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0pvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534380pvF extends AbstractC1411190miY<C1534370pvE, PreloadResourceResultModel> {
    public final ContextProviderFactory a;
    public Disposable b;
    public Disposable c;

    public C1534380pvF() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.c;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public C1534380pvF(ContextProviderFactory contextProviderFactory) {
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = contextProviderFactory;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1534370pvE params = (C1534370pvE) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ != null && !StringsKt__StringsJVMKt.startsWith$default(strLIZIZ, "http", false, 2, null)) {
            PreloadResourceResultModel preloadResourceResultModel = new PreloadResourceResultModel();
            preloadResourceResultModel.LIZ(PreloadResourceResultModel.Code.InvalidParam);
            preloadResourceResultModel.LIZIZ("url mast start with http or null");
            finishWithResult(preloadResourceResultModel);
            return;
        }
        if (this.a != null) {
            this.c = Observable.just(1).subscribeOn(Schedulers.io()).map(new AFunctionS470S0200000_31(params, this, 1)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31(this, 2), new AConsumerS118S0100000_31(this, 3));
        } else {
            this.b = Observable.just(1).subscribeOn(Schedulers.io()).map(new AFunctionS470S0200000_31(params, context, 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS118S0100000_31(this, 0), new AConsumerS118S0100000_31(this, 1));
        }
    }
}
