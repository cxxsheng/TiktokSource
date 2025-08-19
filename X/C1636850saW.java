package X;

import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.BiConsumer;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0saW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636850saW extends C1627510sLS {
    public static Single Zk1(final long j, final String anchorId) {
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        final C21078917Ua c21078917Ua = new C21078917Ua("ttlive_gold_entrance", "check gold entrance");
        Single singleDefer = Single.defer(new Callable() { // from class: X.0saU
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Observable observableLIZ = C1635700sYf.LIZ(j, anchorId, "");
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Single singleSingleOrError = observableLIZ.compose(new C945080aal()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS357S0000000_5.get$arr$(0), 0)).singleOrError();
                Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
                Single singleLJFF = RxUtilKt.LJFF(singleSingleOrError);
                final ALambdaS969S0100000_32 aLambdaS969S0100000_32 = new ALambdaS969S0100000_32(c21078917Ua, 1);
                return singleLJFF.doOnEvent(new BiConsumer(aLambdaS969S0100000_32) { // from class: X.0saV
                    public final /* synthetic */ Function2 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS969S0100000_32, "function");
                        this.a = aLambdaS969S0100000_32;
                    }

                    @Override // io.reactivex.functions.BiConsumer
                    public final /* synthetic */ void accept(Object obj, Object obj2) {
                        this.a.invoke(obj, obj2);
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleDefer, "defer(...)");
        return singleDefer;
    }
}
