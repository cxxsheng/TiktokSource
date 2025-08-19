package X;

import Y.AConsumerS100S0100000_13;
import Y.AFunctionS446S0100000_13;
import com.bytedance.caijing.sdk.infra.base.api.preload.CJBizPreloadService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS65S1000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0LrC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560110LrC implements CJBizPreloadService {
    /* JADX WARN: Type inference failed for: r0v16, types: [T, io.reactivex.disposables.Disposable] */
    @Override // com.bytedance.caijing.sdk.infra.base.api.preload.CJBizPreloadService
    public final void preloadYuefuTemplate() {
        if (!StringsKt__StringsJVMKt.startsWith$default("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/fe_lynx_credit_pay/index/template.js", "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/fe_lynx_credit_pay/index/template.js", "https://", false, 2, null)) {
            CJHelper.LIZJ().i("CreditPayTemplatePreload", "yuefu preload, url is null");
        } else if (Intrinsics.areEqual(((LinkedHashMap) C560100LrB.LIZ).get("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/fe_lynx_credit_pay/index/template.js"), ProfileManager.VERSION)) {
            CJHelper.LIZJ().i("CreditPayTemplatePreload", "yuefu preload, checkPreloaded is true, Preloaded");
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = Observable.just(1).subscribeOn(Schedulers.io()).map(new AFunctionS446S0100000_13(new ALambdaS65S1000000_14("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/fe_lynx_credit_pay/index/template.js", 8), 14)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS138S1100000_13("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/fe_lynx_credit_pay/index/template.js", (String) objectRef, (Ref.ObjectRef<Disposable>) 3), 20), new AConsumerS100S0100000_13((Function1) new ALambdaS138S1100000_13("https://lf-webcast-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10181/gecko/resource/fe_lynx_credit_pay/index/template.js", (String) objectRef, (Ref.ObjectRef<Disposable>) 4), 20));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.preload.CJBizPreloadService
    public final boolean checkYuefuTemplatePreloaded(String mainUrl) {
        Intrinsics.checkNotNullParameter(mainUrl, "mainUrl");
        return Intrinsics.areEqual(((LinkedHashMap) C560100LrB.LIZ).get(mainUrl), ProfileManager.VERSION);
    }
}
