package com.bytedance.android.ec.yata.store.core;

import X.C0E6W;
import X.InterfaceC363490E6u;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class RenderTreeStruct {
    public static final /* synthetic */ KProperty[] LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 100));
    public final InterfaceC363490E6u LIZIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(RenderTreeStruct.class), "assembleRenderNode", "getAssembleRenderNode()Lcom/bytedance/android/ec/yata/store/core/StoreRenderNode;");
        Reflection.property1(propertyReference1Impl);
        LIZJ = new KProperty[]{propertyReference1Impl};
    }

    public final C0E6W LIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZJ;
        return (C0E6W) lazy.getValue();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RenderTreeStruct:%s", this.LIZIZ);
    }

    public RenderTreeStruct(InterfaceC363490E6u interfaceC363490E6u) {
        this.LIZIZ = interfaceC363490E6u;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RenderTreeStruct)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((RenderTreeStruct) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
