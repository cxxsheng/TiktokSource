package com.bytedance.android.ecom.arch.slice.render;

import X.C0DZ4;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class SlcBackground {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public final String color;
    public final Lazy colorInt$delegate;
    public final String img;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcBackground.class), "colorInt", "getColorInt()I");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final int getColorInt() {
        Lazy lazy = this.colorInt$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return ((Number) lazy.getValue()).intValue();
    }

    public final String getColor() {
        return this.color;
    }

    public final String getImg() {
        return this.img;
    }

    public SlcBackground() {
        this(null, null);
    }

    public final boolean isValid() {
        if (this.img == null && this.color == null) {
            return false;
        }
        return true;
    }

    public SlcBackground(String str, String str2) {
        this.img = str;
        this.color = str2;
        this.colorInt$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<Integer>() { // from class: com.bytedance.android.ecom.arch.slice.render.SlcBackground$colorInt$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int iIntValue;
                Integer numLJI = C0DZ4.LJI(this.this$0.getColor());
                if (numLJI != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = 0;
                }
                return Integer.valueOf(iIntValue);
            }
        });
    }
}
