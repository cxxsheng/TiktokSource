package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808310VgY {

    @SerializedName("vcd_v2_popup")
    public final C808390Vgg LIZ;

    @SerializedName("uid")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808310VgY)) {
            return false;
        }
        C808310VgY c808310VgY = (C808310VgY) obj;
        return Intrinsics.areEqual(this.LIZ, c808310VgY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c808310VgY.LIZIZ);
    }

    public final int hashCode() {
        C808390Vgg c808390Vgg = this.LIZ;
        int iHashCode = (c808390Vgg == null ? 0 : c808390Vgg.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdData(popup=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C808390Vgg LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C808310VgY() {
        this(null, null);
    }

    public C808310VgY(C808390Vgg c808390Vgg, String str) {
        this.LIZ = c808390Vgg;
        this.LIZIZ = str;
    }
}
