package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ffa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1140270ffa {

    @SerializedName("predict")
    public final Float LIZ;

    @SerializedName("conversation_id")
    public final String LIZIZ;

    @SerializedName("refresh")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1140270ffa)) {
            return false;
        }
        C1140270ffa c1140270ffa = (C1140270ffa) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c1140270ffa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1140270ffa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1140270ffa.LIZJ);
    }

    public final int hashCode() {
        Float f = this.LIZ;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSmartClientResponse(predict=");
        sb.append(this.LIZ);
        sb.append(", convId=");
        sb.append(this.LIZIZ);
        sb.append(", refresh=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Float LIZIZ() {
        return this.LIZ;
    }

    public C1140270ffa() {
        this(null, null, null);
    }

    public C1140270ffa(Float f, String str, Boolean bool) {
        this.LIZ = f;
        this.LIZIZ = str;
        this.LIZJ = bool;
    }
}
