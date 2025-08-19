package com.bytedance.android.anya.internal;

import X.InterfaceC1479650oUy;
import com.bytedance.android.anya.BaseMVIView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes39.dex */
public final /* synthetic */ class DelegatingMVIBindingImpl$bind$1 extends FunctionReference implements Function1<InterfaceC1479650oUy, Boolean> {
    public DelegatingMVIBindingImpl$bind$1(BaseMVIView baseMVIView) {
        super(1, baseMVIView);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "handleEffect";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(BaseMVIView.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "handleEffect(Lcom/bytedance/android/anya/MVIViewEffect;)Z";
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(InterfaceC1479650oUy interfaceC1479650oUy) {
        return Boolean.valueOf(invoke2(interfaceC1479650oUy));
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final boolean invoke2(InterfaceC1479650oUy interfaceC1479650oUy) {
        return ((BaseMVIView) this.receiver).LIZLLL(interfaceC1479650oUy);
    }
}
