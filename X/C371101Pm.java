package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371101Pm {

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
        if (!(obj instanceof C371101Pm)) {
            return false;
        }
        C371101Pm c371101Pm = (C371101Pm) obj;
        return Intrinsics.areEqual(this.LIZ, c371101Pm.LIZ) && this.LIZIZ == c371101Pm.LIZIZ && this.LIZJ == c371101Pm.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoTemplateDynamicCoverInfo(url=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C371101Pm() {
        this("", 0, 0);
    }

    public C371101Pm(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
