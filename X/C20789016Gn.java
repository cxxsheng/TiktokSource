package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Gn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20789016Gn {

    @SerializedName("lynx_url")
    public String LIZ;

    @SerializedName("lynx_data")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20789016Gn)) {
            return false;
        }
        C20789016Gn c20789016Gn = (C20789016Gn) obj;
        return Intrinsics.areEqual(this.LIZ, c20789016Gn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20789016Gn.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxInfo(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", lynxData=");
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

    public C20789016Gn() {
        this(null, null);
    }

    public C20789016Gn(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
