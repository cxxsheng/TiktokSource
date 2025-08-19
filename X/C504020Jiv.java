package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jiv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504020Jiv {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("extraVary")
    public final List<String> LIZIZ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504020Jiv)) {
            return false;
        }
        C504020Jiv c504020Jiv = (C504020Jiv) obj;
        return Intrinsics.areEqual(this.LIZ, c504020Jiv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c504020Jiv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c504020Jiv.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(url=");
        sb.append(this.LIZ);
        sb.append(", extraVary=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C504020Jiv(String str, List<String> list, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = str2;
    }
}
