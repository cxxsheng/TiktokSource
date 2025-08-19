package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918770zvE {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("language")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918770zvE)) {
            return false;
        }
        C1918770zvE c1918770zvE = (C1918770zvE) obj;
        return Intrinsics.areEqual(this.LIZ, c1918770zvE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918770zvE.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ASRLanguage(title=");
        sb.append(this.LIZ);
        sb.append(", language=");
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

    public C1918770zvE() {
        this("", "");
    }

    public C1918770zvE(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
