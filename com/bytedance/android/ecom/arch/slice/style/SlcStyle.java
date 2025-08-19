package com.bytedance.android.ecom.arch.slice.style;

import X.C0DZ4;
import X.C2335041GLr;
import com.bytedance.android.ecom.arch.slice.render.SlcBackground;
import com.bytedance.android.ecom.arch.slice.render.SlcRadius;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.google.gson.annotations.JsonAdapter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

@JsonAdapter(SlcStyleTypeAdapter.class)
/* loaded from: classes48.dex */
public final class SlcStyle implements Serializable {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final C2335041GLr Companion;
    public static final long serialVersionUID = 1;
    public final Lazy aspectRatio$delegate;
    public final Map<String, Object> attrs;
    public final Lazy background$delegate;
    public final Lazy bgColor$delegate;
    public final Lazy bgImg$delegate;
    public final Lazy borderColor$delegate;
    public final Lazy borderStyle$delegate;
    public final Lazy borderWidth$delegate;
    public final Lazy display$delegate;
    public final Lazy fontColor$delegate;
    public final Lazy fontSize$delegate;
    public final Lazy fontStyle$delegate;
    public final Lazy fontWeight$delegate;
    public final Lazy height$delegate;
    public final Lazy margin$delegate;
    public final Lazy opacity$delegate;
    public final Lazy padding$delegate;
    public final Lazy radius$delegate;
    public final Lazy visibility$delegate;
    public final Lazy width$delegate;

    /* JADX WARN: Type inference failed for: r0v58, types: [X.1GLr] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "width", "getWidth()Ljava/lang/Object;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "height", "getHeight()Ljava/lang/Object;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "aspectRatio", "getAspectRatio()Ljava/lang/Float;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "padding", "getPadding()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "margin", "getMargin()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "radius", "getRadius()Lcom/bytedance/android/ecom/arch/slice/render/SlcRadius;");
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "borderWidth", "getBorderWidth()Ljava/lang/Float;");
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "borderColor", "getBorderColor()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "borderStyle", "getBorderStyle()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "bgImg", "getBgImg()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "bgColor", "getBgColor()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "visibility", "getVisibility()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "display", "getDisplay()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "background", "getBackground()Lcom/bytedance/android/ecom/arch/slice/render/SlcBackground;");
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "fontColor", "getFontColor()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "fontSize", "getFontSize()Ljava/lang/Float;");
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "fontWeight", "getFontWeight()Ljava/lang/Integer;");
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "opacity", "getOpacity()Ljava/lang/Float;");
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcStyle.class), "fontStyle", "getFontStyle()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl19);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19};
        Companion = new Object() { // from class: X.1GLr
        };
    }

    public static /* synthetic */ void display$annotations() {
    }

    public static /* synthetic */ void fontStyle$annotations() {
    }

    public static /* synthetic */ void visibility$annotations() {
    }

    public final SlcStyle copy(Map<String, ? extends Object> map) {
        return new SlcStyle(map);
    }

    public final Float getAspectRatio() {
        Lazy lazy = this.aspectRatio$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Float) lazy.getValue();
    }

    public final SlcBackground getBackground() {
        Lazy lazy = this.background$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (SlcBackground) lazy.getValue();
    }

    public final String getBgColor() {
        Lazy lazy = this.bgColor$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final String getBgImg() {
        Lazy lazy = this.bgImg$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final String getBorderColor() {
        Lazy lazy = this.borderColor$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final String getBorderStyle() {
        Lazy lazy = this.borderStyle$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final Float getBorderWidth() {
        Lazy lazy = this.borderWidth$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Float) lazy.getValue();
    }

    public final String getDisplay() {
        Lazy lazy = this.display$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final String getFontColor() {
        Lazy lazy = this.fontColor$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final Float getFontSize() {
        Lazy lazy = this.fontSize$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Float) lazy.getValue();
    }

    public final String getFontStyle() {
        Lazy lazy = this.fontStyle$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final Integer getFontWeight() {
        Lazy lazy = this.fontWeight$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Integer) lazy.getValue();
    }

    public final Object getHeight() {
        Lazy lazy = this.height$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return lazy.getValue();
    }

    public final List<Object> getMargin() {
        Lazy lazy = this.margin$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (List) lazy.getValue();
    }

    public final Float getOpacity() {
        Lazy lazy = this.opacity$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Float) lazy.getValue();
    }

    public final List<Object> getPadding() {
        Lazy lazy = this.padding$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (List) lazy.getValue();
    }

    public final SlcRadius getRadius() {
        Lazy lazy = this.radius$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (SlcRadius) lazy.getValue();
    }

    public final String getVisibility() {
        Lazy lazy = this.visibility$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (String) lazy.getValue();
    }

    public final Object getWidth() {
        Lazy lazy = this.width$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return lazy.getValue();
    }

    public final Map<String, Object> getAttrs() {
        return this.attrs;
    }

    public SlcStyle() {
        this(null);
    }

    public int hashCode() {
        return Objects.hash(this.attrs);
    }

    public String toString() {
        return CheckNpe.toStringFormat("SlcStyle:%s", this.attrs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SlcStyle)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((SlcStyle) obj).attrs}, new Object[]{this.attrs});
    }

    public final int heightPx(SlcDisplayMetrics slcDisplayMetrics) {
        Object height = getHeight();
        if (height instanceof Number) {
            return SlcDimensExtensionsKt.slcDp((Number) height, slcDisplayMetrics);
        }
        if ((height instanceof String) && !Intrinsics.areEqual(height, "auto")) {
            if (!Intrinsics.areEqual(height, "stretch") && !Intrinsics.areEqual(height, "100%")) {
                Float fLJ = C0DZ4.LJ(height);
                if (fLJ != null) {
                    return SlcDimensExtensionsKt.slcDp(fLJ, slcDisplayMetrics);
                }
                return -2;
            }
            return -1;
        }
        return -2;
    }

    public final int widthPx(SlcDisplayMetrics slcDisplayMetrics) {
        Object width = getWidth();
        if (width instanceof Number) {
            return SlcDimensExtensionsKt.slcDp((Number) width, slcDisplayMetrics);
        }
        if ((width instanceof String) && !Intrinsics.areEqual(width, "auto")) {
            if (!Intrinsics.areEqual(width, "stretch") && !Intrinsics.areEqual(width, "100%")) {
                Float fLJ = C0DZ4.LJ(width);
                if (fLJ != null) {
                    return SlcDimensExtensionsKt.slcDp(fLJ, slcDisplayMetrics);
                }
                return -2;
            }
            return -1;
        }
        return -2;
    }

    public SlcStyle(Map<String, ? extends Object> map) {
        this.attrs = map;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.width$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 40));
        this.height$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 35));
        this.aspectRatio$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 25));
        this.padding$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 38));
        this.margin$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 36));
        this.radius$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS838S0100000_7(this, 132));
        this.borderWidth$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 31));
        this.borderColor$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 29));
        this.borderStyle$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 30));
        this.bgImg$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 28));
        this.bgColor$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 27));
        this.visibility$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 39));
        this.display$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 32));
        this.background$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 26));
        this.fontColor$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.style.SlcStyle$fontColor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                Object obj;
                Map<String, Object> attrs = this.this$0.getAttrs();
                if (attrs != null) {
                    obj = attrs.get("font_color");
                } else {
                    obj = null;
                }
                return C0DZ4.LJIILL(obj);
            }
        });
        this.fontSize$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 33));
        this.fontWeight$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS838S0100000_7(this, 131));
        this.opacity$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 37));
        this.fontStyle$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS882S0100000_51(this, 34));
    }

    public final String getString(Map<String, ? extends Object> map, String str) {
        Object obj;
        if (map != null) {
            obj = map.get(str);
        } else {
            obj = null;
        }
        return C0DZ4.LJIILL(obj);
    }

    public SlcStyle(String str, String str2) {
        this(new HashMap());
        Map<String, Object> map = this.attrs;
        if (map != null) {
            Map mapAsMutableMap = TypeIntrinsics.asMutableMap(map);
            mapAsMutableMap.put("width", str);
            mapAsMutableMap.put("height", str2);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any?>");
    }
}
