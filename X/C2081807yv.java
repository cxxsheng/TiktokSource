package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2081807yv {

    @SerializedName("event")
    public String LIZ;

    @SerializedName("base_params")
    public C2081707yu LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081807yv)) {
            return false;
        }
        C2081807yv c2081807yv = (C2081807yv) obj;
        return Intrinsics.areEqual(this.LIZ, c2081807yv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2081807yv.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C2081707yu c2081707yu = this.LIZIZ;
        return iHashCode + (c2081707yu != null ? c2081707yu.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomepageAppEvent(event=");
        sb.append(this.LIZ);
        sb.append(", baseParams=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2081807yv() {
        this(null, null);
    }

    public C2081807yv(String str, C2081707yu c2081707yu) {
        this.LIZ = str;
        this.LIZIZ = c2081707yu;
    }
}
