package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03xG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1052303xG {

    @SerializedName("guideTitle")
    public final String LIZ;

    @SerializedName("guideText")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1052303xG)) {
            return false;
        }
        C1052303xG c1052303xG = (C1052303xG) obj;
        return Intrinsics.areEqual(this.LIZ, c1052303xG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1052303xG.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoCollectPersonalEnterStruct(guideTitle=");
        sb.append(this.LIZ);
        sb.append(", guideText=");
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

    public C1052303xG() {
        this(null, null);
    }

    public C1052303xG(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
