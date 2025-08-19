package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778650UZo {

    @SerializedName("data")
    public final C1555020qSX LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C778650UZo)) {
            return false;
        }
        C778650UZo c778650UZo = (C778650UZo) obj;
        return Intrinsics.areEqual(this.LIZ, c778650UZo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c778650UZo.LIZIZ);
    }

    public final int hashCode() {
        C1555020qSX c1555020qSX = this.LIZ;
        int iHashCode = (c1555020qSX == null ? 0 : c1555020qSX.hashCode()) * 31;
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

    public final C1555020qSX LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C778650UZo() {
        this(null, null);
    }

    public C778650UZo(C1555020qSX c1555020qSX, String str) {
        this.LIZ = c1555020qSX;
        this.LIZIZ = str;
    }
}
