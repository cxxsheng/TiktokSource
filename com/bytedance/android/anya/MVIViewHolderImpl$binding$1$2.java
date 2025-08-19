package com.bytedance.android.anya;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes39.dex */
public final /* synthetic */ class MVIViewHolderImpl$binding$1$2 extends FunctionReference implements Function0<Integer> {
    public MVIViewHolderImpl$binding$1$2(MVIViewHolderImpl mVIViewHolderImpl) {
        super(0, mVIViewHolderImpl);
    }

    @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
    public final String getName() {
        return "getAdapterPosition";
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final KDeclarationContainer getOwner() {
        return Reflection.getOrCreateKotlinClass(MVIViewHolderImpl.class);
    }

    @Override // kotlin.jvm.internal.CallableReference
    public final String getSignature() {
        return "getAdapterPosition()I";
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Integer invoke() {
        return Integer.valueOf(invoke2());
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final int invoke2() {
        return ((RecyclerView.ViewHolder) this.receiver).getAdapterPosition();
    }
}
