package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JlR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505580JlR {

    @SerializedName("effect_type")
    public final String LIZ;

    @SerializedName("effect_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505580JlR)) {
            return false;
        }
        C505580JlR c505580JlR = (C505580JlR) obj;
        return Intrinsics.areEqual(this.LIZ, c505580JlR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c505580JlR.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectInfo(effectType=");
        sb.append(this.LIZ);
        sb.append(", effectId=");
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

    public C505580JlR() {
        this(null, null);
    }

    public C505580JlR(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
