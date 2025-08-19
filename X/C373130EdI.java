package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EdI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373130EdI {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C373140EdJ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373130EdI)) {
            return false;
        }
        C373130EdI c373130EdI = (C373130EdI) obj;
        return Intrinsics.areEqual(this.LIZ, c373130EdI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c373130EdI.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C373140EdJ c373140EdJ = this.LIZIZ;
        return iHashCode + (c373140EdJ != null ? c373140EdJ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadImageResponse(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C373140EdJ LIZ() {
        return this.LIZIZ;
    }

    public C373130EdI(String str, C373140EdJ c373140EdJ) {
        this.LIZ = str;
        this.LIZIZ = c373140EdJ;
    }
}
