package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1125770fIC {

    @SerializedName("icon_url")
    public final String LIZ;

    @SerializedName("icon_width")
    public final int LIZIZ;

    @SerializedName("icon_height")
    public final int LIZJ;

    @SerializedName("icon_top")
    public final int LIZLLL;

    @SerializedName("icon_left")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1125770fIC)) {
            return false;
        }
        C1125770fIC c1125770fIC = (C1125770fIC) obj;
        return Intrinsics.areEqual(this.LIZ, c1125770fIC.LIZ) && this.LIZIZ == c1125770fIC.LIZIZ && this.LIZJ == c1125770fIC.LIZJ && this.LIZLLL == c1125770fIC.LIZLLL && this.LJ == c1125770fIC.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BigAwardTaskIcon(iconUrl=");
        sb.append(this.LIZ);
        sb.append(", iconWidth=");
        sb.append(this.LIZIZ);
        sb.append(", iconHeight=");
        sb.append(this.LIZJ);
        sb.append(", iconTop=");
        sb.append(this.LIZLLL);
        sb.append(", iconLeft=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C1125770fIC() {
        this(null, 0, 0, 0, 0);
    }

    public C1125770fIC(String str, int i, int i2, int i3, int i4) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
