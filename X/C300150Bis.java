package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300150Bis {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("args")
    public final Map<String, String> LIZIZ;

    @SerializedName("token")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C300150Bis)) {
            return false;
        }
        C300150Bis c300150Bis = (C300150Bis) obj;
        return Intrinsics.areEqual(this.LIZ, c300150Bis.LIZ) && Intrinsics.areEqual(this.LIZIZ, c300150Bis.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c300150Bis.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(type=");
        sb.append(this.LIZ);
        sb.append(", args=");
        sb.append(this.LIZIZ);
        sb.append(", token=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C300150Bis(String type, Map<String, String> args, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(args, "args");
        this.LIZ = type;
        this.LIZIZ = args;
        this.LIZJ = str;
    }
}
