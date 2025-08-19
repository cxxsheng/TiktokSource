package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913390zmY {

    @SerializedName("recoveryUrl")
    public final String LIZ;

    @SerializedName("forceDowngrade")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1913390zmY)) {
            return false;
        }
        C1913390zmY c1913390zmY = (C1913390zmY) obj;
        return Intrinsics.areEqual(this.LIZ, c1913390zmY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1913390zmY.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageRecoveryConfig(recoveryUrl=");
        sb.append(this.LIZ);
        sb.append(", forceDowngrade=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1913390zmY() {
        this(null, null);
    }

    public C1913390zmY(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
