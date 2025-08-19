package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SRS, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SRS {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("effectType")
    public final int LIZ;

    @SerializedName("prop_tab_order")
    public final int LIZIZ;

    @SerializedName("prop_tab_name")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SRS)) {
            return false;
        }
        C0SRS c0srs = (C0SRS) obj;
        return this.LIZ == c0srs.LIZ && this.LIZIZ == c0srs.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0srs.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdvanceEffectExtraDataModel(effectType=");
        sb.append(this.LIZ);
        sb.append(", tabIndex=");
        sb.append(this.LIZIZ);
        sb.append(", categoryName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C0SRS() {
        this(-1, -1, null);
    }

    public C0SRS(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
