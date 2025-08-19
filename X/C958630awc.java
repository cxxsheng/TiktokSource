package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958630awc {

    @SerializedName("view_tree_parallel_build_opt")
    public final C958620awb LIZ;

    @SerializedName("textview_opt")
    public final int LIZIZ;

    @SerializedName("enable_precreate_view_when_precreate_nodeholder")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C958630awc)) {
            return false;
        }
        C958630awc c958630awc = (C958630awc) obj;
        return Intrinsics.areEqual(this.LIZ, c958630awc.LIZ) && this.LIZIZ == c958630awc.LIZIZ && this.LIZJ == c958630awc.LIZJ;
    }

    public final int hashCode() {
        C958620awb c958620awb = this.LIZ;
        return ((((c958620awb == null ? 0 : c958620awb.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(parallelViewBuildConfig=");
        sb.append(this.LIZ);
        sb.append(", enableTextViewOpt=");
        sb.append(this.LIZIZ);
        sb.append(", precreateViewWhenPrecreateNodeHolder=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final C958620awb LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C958630awc() {
        this(null, 0, 0);
    }

    public C958630awc(C958620awb c958620awb, int i, int i2) {
        this.LIZ = c958620awb;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
