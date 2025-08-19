package X;

import Y.AConsumerS116S0100000_29;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lq9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377460lq9 {
    public final long LIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public final Map<String, PublishSubject<C16ET>> LIZIZ = new LinkedHashMap();
    public final List<Disposable> LIZJ = new ArrayList();

    public final void LIZ(C16ET router, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(router, "router");
        PublishSubject<C16ET> publishSubjectCreate = (PublishSubject) ((LinkedHashMap) this.LIZIZ).get(schema);
        if (publishSubjectCreate == null) {
            publishSubjectCreate = PublishSubject.create();
            this.LIZIZ.put(schema, publishSubjectCreate);
            List<Disposable> list = this.LIZJ;
            Disposable disposableSubscribe = publishSubjectCreate.throttleFirst(this.LIZ, TimeUnit.MILLISECONDS).subscribe(new AConsumerS116S0100000_29((Function1) AFLambdaS387S0000000_29.get$arr$(99), 84));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            ((ArrayList) list).add(disposableSubscribe);
        }
        publishSubjectCreate.onNext(router);
    }
}
