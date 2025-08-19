package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02ID, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ID {

    @SerializedName("uri")
    public final String LIZ;

    @SerializedName("url")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C02ID)) {
            return false;
        }
        C02ID c02id = (C02ID) obj;
        return Intrinsics.areEqual(this.LIZ, c02id.LIZ) && Intrinsics.areEqual(this.LIZIZ, c02id.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadedImageData(uri=");
        sb.append(this.LIZ);
        sb.append(", url=");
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

    public C02ID(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
