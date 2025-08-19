package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19247710Bs {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("background_color")
    public final String LIZIZ;

    @SerializedName("text_color")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19247710Bs)) {
            return false;
        }
        C19247710Bs c19247710Bs = (C19247710Bs) obj;
        return Intrinsics.areEqual(this.LIZ, c19247710Bs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19247710Bs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19247710Bs.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelInfo(text=");
        sb.append(this.LIZ);
        sb.append(", backgroundColor=");
        sb.append(this.LIZIZ);
        sb.append(", textColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C19247710Bs() {
        this(null, null, null);
    }

    public C19247710Bs(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
