package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320240CaB {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("width")
    public final int LIZIZ;

    @SerializedName("height")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320240CaB)) {
            return false;
        }
        C320240CaB c320240CaB = (C320240CaB) obj;
        return Intrinsics.areEqual(this.LIZ, c320240CaB.LIZ) && this.LIZIZ == c320240CaB.LIZIZ && this.LIZJ == c320240CaB.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTemplateVideoInfo(url=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C320240CaB() {
        this("", 0, 0);
    }

    public C320240CaB(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
