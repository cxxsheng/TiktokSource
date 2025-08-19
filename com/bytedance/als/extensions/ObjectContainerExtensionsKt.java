package com.bytedance.als.extensions;

import X.InterfaceC383470Ety;
import X.InterfaceC419010GOi;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ObjectContainerExtensionsKt {
    public static final <T extends InterfaceC383470Ety> T LIZ(ObjectContainer objectContainer, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(objectContainer, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        return (T) ((InterfaceC419010GOi) objLJII).B41(clazz);
    }

    public static final <T extends InterfaceC383470Ety> void LIZIZ(ObjectContainer objectContainer, Class<T> clazz, Function1<? super T, Unit> callback) {
        Intrinsics.checkNotNullParameter(objectContainer, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Object objLJII = objectContainer.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(clazz, new ALambdaS893S0100000_9((Function1) callback, 4));
    }
}
