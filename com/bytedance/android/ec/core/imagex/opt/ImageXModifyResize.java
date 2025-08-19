package com.bytedance.android.ec.core.imagex.opt;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ImageXModifyResize {
    public static Integer LJII;

    @SerializedName("resize_width")
    public final Integer LIZ;

    @SerializedName("resize_height")
    public final Integer LIZIZ;

    @SerializedName("use_scale")
    public final Integer LIZJ;

    @SerializedName("specific_scale")
    public final Integer LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageXModifyResize)) {
            return false;
        }
        ImageXModifyResize imageXModifyResize = (ImageXModifyResize) obj;
        return Intrinsics.areEqual(this.LIZ, imageXModifyResize.LIZ) && Intrinsics.areEqual(this.LIZIZ, imageXModifyResize.LIZIZ) && Intrinsics.areEqual(this.LIZJ, imageXModifyResize.LIZJ) && Intrinsics.areEqual(this.LIZLLL, imageXModifyResize.LIZLLL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageXModifyResize(originResizeWidth=");
        sb.append(this.LIZ);
        sb.append(", originResizeHeight=");
        sb.append(this.LIZIZ);
        sb.append(", useScale=");
        sb.append(this.LIZJ);
        sb.append(", specificScale=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public ImageXModifyResize() {
        this(null, null, null, null);
    }

    public ImageXModifyResize(Integer num, Integer num2, Integer num3, Integer num4) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS854S0100000_23(this, 5));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS854S0100000_23(this, 4));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS854S0100000_23(this, 3));
    }
}
