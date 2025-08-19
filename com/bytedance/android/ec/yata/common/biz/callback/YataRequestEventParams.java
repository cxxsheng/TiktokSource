package com.bytedance.android.ec.yata.common.biz.callback;

import X.C363400E6l;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class YataRequestEventParams {
    public static final /* synthetic */ KProperty[] LJIIIIZZ;
    public static final C363400E6l LJIIIZ;
    public final Lazy LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final String LIZLLL;
    public final Map<String, Object> LJ;
    public final Map<String, Object> LJFF;
    public final Map<String, Object> LJI;
    public final Map<String, Object> LJII;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YataRequestEventParams.class), "headers", "getHeaders()Ljava/util/List;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YataRequestEventParams.class), "contentType", "getContentType()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(YataRequestEventParams.class), "isUsePost", "isUsePost()Z");
        Reflection.property1(propertyReference1Impl3);
        LJIIIIZZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        LJIIIZ = new C363400E6l();
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof YataRequestEventParams) {
            return CheckNpe.checkEqual(((YataRequestEventParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YataRequestEventParams:%s,%s,%s,%s,%s", LIZ());
    }

    public YataRequestEventParams() {
        this(null, null, null, null, null);
    }

    public YataRequestEventParams(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, ? extends Object> map3, Map<String, ? extends Object> map4) {
        this.LIZLLL = str;
        this.LJ = map;
        this.LJFF = map2;
        this.LJI = map3;
        this.LJII = map4;
        this.LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 72));
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 71));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 73));
    }
}
