package com.bytedance.android.ec.core.arch.viewmodel;

import X.C0DXC;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes53.dex */
public final class ActivityViewModelLazyKt {

    /* renamed from: com.bytedance.android.ec.core.arch.viewmodel.ActivityViewModelLazyKt$viewModels$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends Lambda implements Function0<FragmentActivity> {
        public final /* synthetic */ FragmentActivity $this_viewModels;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FragmentActivity fragmentActivity) {
            super(0);
            this.$this_viewModels = fragmentActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ FragmentActivity invoke() {
            return this.$this_viewModels;
        }
    }

    public static final /* synthetic */ <VM extends ViewModel> Lazy<VM> viewModels(FragmentActivity fragmentActivity, Function0<? extends ViewModelStoreOwner> ownerProducer, Function0<? extends ViewModelProvider.Factory> factoryProducer) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(ownerProducer, "ownerProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        Intrinsics.reifiedOperationMarker(4, "VM");
        return createViewModelLazy(fragmentActivity, Reflection.getOrCreateKotlinClass(ViewModel.class), new ALambdaS838S0100000_7((Function0) ownerProducer, 39), factoryProducer);
    }

    public static final <VM extends ViewModel> Lazy<VM> createViewModelLazy(FragmentActivity fragmentActivity, KClass<VM> viewModelClass, Function0<? extends ViewModelStore> storeProducer, Function0<? extends ViewModelProvider.Factory> factoryProducer) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        Intrinsics.checkNotNullParameter(viewModelClass, "viewModelClass");
        Intrinsics.checkNotNullParameter(storeProducer, "storeProducer");
        Intrinsics.checkNotNullParameter(factoryProducer, "factoryProducer");
        return new C0DXC(viewModelClass, storeProducer, factoryProducer);
    }
}
