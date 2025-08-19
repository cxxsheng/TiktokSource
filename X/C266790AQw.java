package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266790AQw {

    @SerializedName("popup_schema")
    public final String LIZ;

    @SerializedName("popup_width")
    public final int LIZIZ;

    @SerializedName("popup_height")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C266790AQw)) {
            return false;
        }
        C266790AQw c266790AQw = (C266790AQw) obj;
        return Intrinsics.areEqual(this.LIZ, c266790AQw.LIZ) && this.LIZIZ == c266790AQw.LIZIZ && this.LIZJ == c266790AQw.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxPopupConfig(popupSchema=");
        sb.append(this.LIZ);
        sb.append(", popupWidth=");
        sb.append(this.LIZIZ);
        sb.append(", popupHeight=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C266790AQw() {
        this(null, 0, 0);
    }

    public C266790AQw(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
