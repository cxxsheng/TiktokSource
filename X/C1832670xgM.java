package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832670xgM {

    @SerializedName("text1")
    public final String LIZ;

    @SerializedName("text2")
    public final String LIZIZ;

    @SerializedName("hide")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1832670xgM)) {
            return false;
        }
        C1832670xgM c1832670xgM = (C1832670xgM) obj;
        return Intrinsics.areEqual(this.LIZ, c1832670xgM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1832670xgM.LIZIZ) && this.LIZJ == c1832670xgM.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemindInfo(text1=");
        sb.append(this.LIZ);
        sb.append(", text2=");
        sb.append(this.LIZIZ);
        sb.append(", hide=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1832670xgM() {
        this(null, null, false);
    }

    public C1832670xgM(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
