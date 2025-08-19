package com.bytedance.android.live.openplatform.impl.miniappaudience.comment;

import X.AbstractC1465370o7w;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.livesdk.event.SendCommentResult;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceCommentContextService extends AbstractC1465370o7w {
    public final Map<Long, Integer> a;

    public final void LJI() {
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(SendCommentResult.class);
        final AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(43);
        Observable observableFilter = observableLIZIZ.filter(new Predicate(aFLambdaS380S0000000_22) { // from class: X.0oGb
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS380S0000000_22, "function");
                this.a = aFLambdaS380S0000000_22;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableFilter, "filter(...)");
        autoDispose(KtExtensionKt.LJFF(observableFilter, new ALambdaS914S0100000_30(this, 936)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceCommentContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new LinkedHashMap();
    }
}
