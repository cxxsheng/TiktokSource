package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133810fVA {

    @SerializedName("visible")
    public boolean LIZ;

    @SerializedName("circle_color")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1133810fVA)) {
            return false;
        }
        C1133810fVA c1133810fVA = (C1133810fVA) obj;
        return this.LIZ == c1133810fVA.LIZ && Intrinsics.areEqual(this.LIZIZ, c1133810fVA.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C1133810fVA() {
        this(true, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProgressCircle(visible=");
        sb.append(this.LIZ);
        sb.append(", circleColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZIZ(boolean z) {
        this.LIZ = z;
    }

    public C1133810fVA(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
