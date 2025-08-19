package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410500FwT {

    @SerializedName("request_page")
    public final int LIZ;

    @SerializedName("destination_page")
    public final int LIZIZ;

    @SerializedName("origin_schema")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410500FwT)) {
            return false;
        }
        C410500FwT c410500FwT = (C410500FwT) obj;
        return this.LIZ == c410500FwT.LIZ && this.LIZIZ == c410500FwT.LIZIZ && Intrinsics.areEqual(this.LIZJ, c410500FwT.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareSecretBody(requestPage=");
        sb.append(this.LIZ);
        sb.append(", destinationPage=");
        sb.append(this.LIZIZ);
        sb.append(", schema=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C410500FwT() {
        this(-1, -1, null);
    }

    public C410500FwT(int i, int i2, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
    }
}
