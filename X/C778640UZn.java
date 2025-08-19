package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778640UZn {

    @SerializedName("data")
    public final C1555030qSY LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778640UZn)) {
            return false;
        }
        C778640UZn c778640UZn = (C778640UZn) obj;
        return Intrinsics.areEqual(this.LIZ, c778640UZn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778640UZn.LIZIZ);
    }

    public final int hashCode() {
        C1555030qSY c1555030qSY = this.LIZ;
        int iHashCode = (c1555030qSY == null ? 0 : c1555030qSY.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SettingsResponse(data=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1555030qSY LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C778640UZn() {
        this(null, null);
    }

    public C778640UZn(C1555030qSY c1555030qSY, String str) {
        this.LIZ = c1555030qSY;
        this.LIZIZ = str;
    }
}
