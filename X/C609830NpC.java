package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609830NpC {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("amount")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609830NpC)) {
            return false;
        }
        C609830NpC c609830NpC = (C609830NpC) obj;
        return Intrinsics.areEqual(this.LIZ, c609830NpC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609830NpC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowImpressWordDTO(impressWordText=");
        sb.append(this.LIZ);
        sb.append(", impressWordAmount=");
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

    public C609830NpC() {
        this(null, null);
    }

    public C609830NpC(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
