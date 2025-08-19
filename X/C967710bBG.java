package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967710bBG {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967710bBG)) {
            return false;
        }
        C967710bBG c967710bBG = (C967710bBG) obj;
        return Intrinsics.areEqual(this.LIZ, c967710bBG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967710bBG.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxPopup(schema=");
        sb.append(this.LIZ);
        sb.append(", channel=");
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

    public C967710bBG() {
        this(null, null);
    }

    public C967710bBG(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
