package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.browser.jsbridge.newmethods.LiveStartDiscoveryServiceResultModel;
import com.bytedance.android.livesdk.utils.MdnsServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.0n1v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423200n1v extends AbstractC1411450miy<C1423210n1w, LiveStartDiscoveryServiceResultModel> {
    public final CompositeDisposable a = new CompositeDisposable();
    public final CompositeDisposable b = new CompositeDisposable();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        this.a.clear();
        super.onDestroy();
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws JSONException {
        long jIntValue;
        C1423210n1w params = (C1423210n1w) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZIZ = params.LIZIZ();
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            String strLIZ = params.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            String strLIZIZ2 = params.LIZIZ();
            Integer numLIZJ = params.LIZJ();
            if (numLIZJ != null) {
                jIntValue = numLIZJ.intValue();
            } else {
                jIntValue = 60000;
            }
            Intrinsics.checkNotNull(strLIZIZ2);
            Context context2 = context.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            MdnsServiceManager.LIZJ(strLIZ, strLIZIZ2, context2, jIntValue, new C1423250n20(context, strLIZ, this));
            this.a.add(Observable.timer(jIntValue, TimeUnit.MILLISECONDS).subscribeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(context, strLIZIZ2, this, 5), 329), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(169), 329)));
            return;
        }
        finishWithFailure();
    }
}
