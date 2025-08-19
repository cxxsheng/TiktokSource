package com.bytedance.android.ec.yata.store.redux;

import X.C0E71;
import X.C0E7J;
import X.C1GO5;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance$initStoreStateSubscribe$1;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KFunction;

/* loaded from: classes48.dex */
public final class StoreKt$createStoreInternal$3 implements C0E71<Object> {
    public final KFunction<Object> LIZ = new StoreKt$createStoreInternal$3$getState$1(this);
    public C0E7J LIZIZ;
    public final /* synthetic */ Ref.BooleanRef LIZJ;
    public final /* synthetic */ ALambdaS566S0200000_41 LIZLLL;
    public final /* synthetic */ Ref.ObjectRef LJ;
    public final /* synthetic */ ALambdaS882S0100000_51 LJFF;

    @Override // X.C0E71
    public final C0E7J LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.C0E71
    public final Function0<Object> LJFF() {
        return (Function0) this.LIZ;
    }

    @Override // X.C0E71
    public final void LJ(C0E7J c0e7j) {
        this.LIZIZ = c0e7j;
    }

    @Override // X.C0E71
    public final C1GO5 LIZLLL(final IYaTaInstance$initStoreStateSubscribe$1 iYaTaInstance$initStoreStateSubscribe$1) {
        if (!this.LIZJ.element) {
            this.LIZLLL.invoke$0();
            ((List) this.LJ.element).add(iYaTaInstance$initStoreStateSubscribe$1);
            return new C1GO5() { // from class: X.0E7L
            };
        }
        "Check failed.".toString();
        throw new IllegalStateException("Check failed.");
    }

    public StoreKt$createStoreInternal$3(Ref.BooleanRef booleanRef, ALambdaS566S0200000_41 aLambdaS566S0200000_41, Ref.ObjectRef objectRef, ALambdaS882S0100000_51 aLambdaS882S0100000_51, StoreKt$createStoreInternal$dispatcher$1 storeKt$createStoreInternal$dispatcher$1) {
        this.LIZJ = booleanRef;
        this.LIZLLL = aLambdaS566S0200000_41;
        this.LJ = objectRef;
        this.LJFF = aLambdaS882S0100000_51;
        this.LIZIZ = storeKt$createStoreInternal$dispatcher$1;
    }
}
