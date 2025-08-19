package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import defpackage.h3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214060hab {

    @SerializedName("use_intent")
    public boolean LIZ;

    @SerializedName("default_text")
    public String LIZIZ;

    @SerializedName("intent_text")
    public h3 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1214060hab)) {
            return false;
        }
        C1214060hab c1214060hab = (C1214060hab) obj;
        return this.LIZ == c1214060hab.LIZ && Intrinsics.areEqual(this.LIZIZ, c1214060hab.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1214060hab.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        h3 h3Var = this.LIZJ;
        return iHashCode + (h3Var != null ? h3Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSearSlidesDetailStrategy(useIntent=");
        sb.append(this.LIZ);
        sb.append(", defaultText=");
        sb.append(this.LIZIZ);
        sb.append(", intentText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final h3 LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1214060hab() {
        this(false, "识别图片", null);
    }

    public C1214060hab(boolean z, String str, h3 h3Var) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = h3Var;
    }
}
