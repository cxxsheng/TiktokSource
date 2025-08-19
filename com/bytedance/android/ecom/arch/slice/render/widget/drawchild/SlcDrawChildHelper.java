package com.bytedance.android.ecom.arch.slice.render.widget.drawchild;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class SlcDrawChildHelper implements ISlcDrawChild {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public int[] LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS331S0000000_33.get$arr$(0));
    public final ViewGroup LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcDrawChildHelper.class), "zIndexMap", "getZIndexMap()Ljava/util/WeakHashMap;");
        Reflection.property1(propertyReference1Impl);
        LIZLLL = new KProperty[]{propertyReference1Impl};
    }

    public final WeakHashMap<View, Integer> LIZJ() {
        Lazy lazy = this.LIZIZ;
        KProperty[] kPropertyArr = LIZLLL;
        return (WeakHashMap) lazy.getValue();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.drawchild.ISlcDrawChild
    public final void LIZ() {
        this.LIZ = null;
        ViewGroup viewGroup = this.LIZJ;
        if (viewGroup instanceof SlcYogaLayout) {
            ((SlcYogaLayout) viewGroup).setChildrenDrawingOrderEnabled(!LIZJ().isEmpty());
        }
        this.LIZJ.invalidate();
    }

    public SlcDrawChildHelper(ViewGroup viewGroup) {
        this.LIZJ = viewGroup;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.drawchild.ISlcDrawChild
    public final void LIZIZ(int i, View view) {
        if (i == 0) {
            LIZJ().remove(view);
        } else {
            LIZJ().put(view, Integer.valueOf(i));
        }
    }
}
