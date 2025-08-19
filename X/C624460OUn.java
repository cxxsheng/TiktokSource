package X;

import Y.AConsumerS101S0100000_14;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.data.remote.ExplainCardRemoteDataSource;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624460OUn {
    public static final /* synthetic */ int LIZ = 0;

    public static ECLogService.ECLogger LIZ() {
        return ECLogService.INSTANCE.tag("ExplainCardShowStrategy");
    }

    public static void LIZIZ(String str, String str2, Map map, C0OV6 c0ov6, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (ECLiveABUtils.INSTANCE.getENABLE_CONTROLLER_OPT()) {
            if (c0ov6 == null) {
                c0ov6 = ControllerCenter.LIZLLL(null, null);
            }
        } else if (c0ov6 == null || (!c0ov6.LJIL() && (c0ov6 = ControllerCenter.LIZLLL(str, c0ov6.LJJIIZI())) == null)) {
            c0ov6 = ControllerCenter.LIZLLL(str, null);
        }
        C2346411GmK c2346411GmKLJIILLIIL = c0ov6.LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null) {
            Disposable disposableSubscribe = new ExplainCardRemoteDataSource().LIZIZ(new C624550OUw(c2346411GmKLJIILLIIL, c0ov6), false, false, str2, map).subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(callback, (Function1<? super byte[], Unit>) 230), 33), new AConsumerS101S0100000_14((Function1) AFLambdaS368S0000000_14.get$arr$(99), 33));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            C623660ORl.LIZ(disposableSubscribe, c2346411GmKLJIILLIIL.cl1().getValue());
        }
    }
}
