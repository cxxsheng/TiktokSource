package com.bytedance.android.anya;

import X.C21113817d7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes39.dex */
public final /* synthetic */ class BaseMVIComposableViewModel$initializeInternal$1$2 extends FunctionReference implements Function1<C21113817d7, Unit> {
    public BaseMVIComposableViewModel$initializeInternal$1$2(BaseMVIComposableViewModel baseMVIComposableViewModel) {
        super(1, baseMVIComposableViewModel);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "triggerDiffConsumers";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(BaseMVIComposableViewModel.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "triggerDiffConsumers$runtime_release(Lcom/bytedance/android/anya/trace/AnyaFlowCompositeTracer;)V";
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C21113817d7 c21113817d7) {
        ((BaseMVIViewModel) this.receiver).LJJIIZI(c21113817d7);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C21113817d7 c21113817d7) {
        invoke2(c21113817d7);
        return Unit.INSTANCE;
    }
}
