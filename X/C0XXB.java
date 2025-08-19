package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXB, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XXB {

    @SerializedName("light")
    public final String LIZ;

    @SerializedName("dark")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XXB)) {
            return false;
        }
        C0XXB c0xxb = (C0XXB) obj;
        return Intrinsics.areEqual(this.LIZ, c0xxb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xxb.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectedGuideIcon(lightIconUrl=");
        sb.append(this.LIZ);
        sb.append(", darkIconUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C0XXB() {
        this("", "");
    }

    public C0XXB(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
