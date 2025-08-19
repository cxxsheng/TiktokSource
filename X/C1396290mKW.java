package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mKW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396290mKW {

    @SerializedName("paint_name")
    public final String LIZ;

    @SerializedName("stroke_min")
    public final int LIZIZ;

    @SerializedName("stroke_max")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396290mKW)) {
            return false;
        }
        C1396290mKW c1396290mKW = (C1396290mKW) obj;
        return Intrinsics.areEqual(this.LIZ, c1396290mKW.LIZ) && this.LIZIZ == c1396290mKW.LIZIZ && this.LIZJ == c1396290mKW.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaintSetting(name=");
        sb.append(this.LIZ);
        sb.append(", strokeMin=");
        sb.append(this.LIZIZ);
        sb.append(", strokeMax=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1396290mKW() {
        this("", 0, 100);
    }

    public C1396290mKW(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
