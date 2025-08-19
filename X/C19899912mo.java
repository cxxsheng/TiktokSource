package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19899912mo {

    @SerializedName("gold_count")
    public final String LIZ;

    @SerializedName("gold_unit_string")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19899912mo)) {
            return false;
        }
        C19899912mo c19899912mo = (C19899912mo) obj;
        return Intrinsics.areEqual(this.LIZ, c19899912mo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19899912mo.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrantAdRewardPopup(goldCount=");
        sb.append(this.LIZ);
        sb.append(", goldUnitString=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C19899912mo() {
        this(null, null);
    }

    public C19899912mo(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
