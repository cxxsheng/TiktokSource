package com.bytedance.android.ec.core.imagex.opt;

import X.C0CW9;
import X.C0LXG;
import X.C404280FmR;
import X.C971370bHA;
import X.C974030bLS;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ImageXModifyConfig extends C404280FmR {
    public static final C971370bHA LJIIIIZZ = new C971370bHA();
    public static final Lazy<Boolean> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(8));
    public static final C974030bLS LJIIJ = new C974030bLS(AFLambdaS321S0000000_23.get$arr$(7));

    @SerializedName("format")
    public final C0CW9 LJFF;

    @SerializedName("quality")
    public final C0LXG LJI;

    @SerializedName("resize")
    public final ImageXModifyResize LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageXModifyConfig)) {
            return false;
        }
        ImageXModifyConfig imageXModifyConfig = (ImageXModifyConfig) obj;
        return Intrinsics.areEqual(this.LJFF, imageXModifyConfig.LJFF) && Intrinsics.areEqual(this.LJI, imageXModifyConfig.LJI) && Intrinsics.areEqual(this.LJII, imageXModifyConfig.LJII);
    }

    public final int hashCode() {
        C0CW9 c0cw9 = this.LJFF;
        int iHashCode = (c0cw9 == null ? 0 : c0cw9.hashCode()) * 31;
        C0LXG c0lxg = this.LJI;
        int iHashCode2 = (iHashCode + (c0lxg == null ? 0 : c0lxg.hashCode())) * 31;
        ImageXModifyResize imageXModifyResize = this.LJII;
        return iHashCode2 + (imageXModifyResize != null ? imageXModifyResize.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageXModifyConfig(format=");
        sb.append(this.LJFF);
        sb.append(", quality=");
        sb.append(this.LJI);
        sb.append(", resize=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0CW9 LJFF() {
        return this.LJFF;
    }

    public final C0LXG LJI() {
        return this.LJI;
    }

    public final ImageXModifyResize LJII() {
        return this.LJII;
    }

    public ImageXModifyConfig() {
        this(null, null, null);
    }

    public ImageXModifyConfig(C0CW9 c0cw9, C0LXG c0lxg, ImageXModifyResize imageXModifyResize) {
        this.LJFF = c0cw9;
        this.LJI = c0lxg;
        this.LJII = imageXModifyResize;
    }
}
