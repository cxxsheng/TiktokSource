package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19284510Pw {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("jump_text")
    public final String LIZIZ;

    @SerializedName("jump_collection_type")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19284510Pw)) {
            return false;
        }
        C19284510Pw c19284510Pw = (C19284510Pw) obj;
        return Intrinsics.areEqual(this.LIZ, c19284510Pw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19284510Pw.LIZIZ) && this.LIZJ == c19284510Pw.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopGuidBar(text=");
        sb.append(this.LIZ);
        sb.append(", jumpText=");
        sb.append(this.LIZIZ);
        sb.append(", jumpCollectionType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C19284510Pw() {
        this(null, null, 0);
    }

    public C19284510Pw(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
