package com.bytedance.android.ec.yata.store.redux;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes48.dex */
public final /* synthetic */ class StoreKt$createStoreInternal$3$getState$1 extends FunctionReference implements Function0<Object> {
    public final /* synthetic */ StoreKt$createStoreInternal$3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreKt$createStoreInternal$3$getState$1(StoreKt$createStoreInternal$3 storeKt$createStoreInternal$3) {
        super(0);
        this.this$0 = storeKt$createStoreInternal$3;
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "getState";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return null;
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "invoke()Ljava/lang/Object;";
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.this$0.LJFF.invoke();
    }
}
