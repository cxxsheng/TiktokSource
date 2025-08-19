package com.bytedance.android.live.revlink.impl.multianchor.dynamic;

import X.C171K;
import java.util.Collection;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiDynamicManager$layoutManager$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiDynamicManager$layoutManager$1(Object obj) {
        super(0, obj, MultiDynamicManager.class, "notifyLayoutChange", "notifyLayoutChange()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MultiDynamicManager multiDynamicManager = (MultiDynamicManager) this.receiver;
        Collection<C171K> collectionValues = multiDynamicManager.h.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        for (C171K c171k : collectionValues) {
            Intrinsics.checkNotNull(c171k);
            multiDynamicManager.LJIJJLI(c171k);
        }
    }
}
