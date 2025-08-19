package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205890hNQ {

    @SerializedName("display")
    public C1209150hSg LIZ;

    @SerializedName("doc_id")
    public String LIZIZ;

    @SerializedName("search_id")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1205890hNQ)) {
            return false;
        }
        C1205890hNQ c1205890hNQ = (C1205890hNQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1205890hNQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1205890hNQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1205890hNQ.LIZJ);
    }

    public final int hashCode() {
        C1209150hSg c1209150hSg = this.LIZ;
        int iHashCode = (c1209150hSg == null ? 0 : c1209150hSg.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Message(display=");
        sb.append(this.LIZ);
        sb.append(", docId=");
        sb.append(this.LIZIZ);
        sb.append(", searchId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1209150hSg LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C1205890hNQ() {
        this(null, null, null);
    }

    public C1205890hNQ(C1209150hSg c1209150hSg, String str, String str2) {
        this.LIZ = c1209150hSg;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
