package com.bytedance.android.live.revenue.platform.hybrid.impl.component;

import X.AbstractC1546300qET;
import X.C1546340qEX;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.lynx.tasm.LynxView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final /* synthetic */ class BaseHybridComponent$Companion$tryConvert$2 extends FunctionReferenceImpl implements Function1<BaseHybridComponent, C1546340qEX> {
    public static final BaseHybridComponent$Companion$tryConvert$2 INSTANCE = new BaseHybridComponent$Companion$tryConvert$2();

    public BaseHybridComponent$Companion$tryConvert$2() {
        super(1, C1546340qEX.class, "<init>", "<init>(Lcom/bytedance/android/annie/card/base/BaseHybridComponent;)V", 0);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0qEX] */
    @Override // kotlin.jvm.functions.Function1
    public final C1546340qEX invoke(final BaseHybridComponent p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return new AbstractC1546300qET<LynxView>(p0) { // from class: X.0qEX
            @Override // X.C1546310qEU, X.C17NE
            public final HybridType jq0() {
                return HybridType.LYNX;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(p0);
                Intrinsics.checkNotNullParameter(p0, "originalComponent");
            }
        };
    }
}
