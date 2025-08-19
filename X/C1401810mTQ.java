package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401810mTQ {

    @SerializedName("has_record_text")
    public final String LIZ;

    @SerializedName("no_record_text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1401810mTQ)) {
            return false;
        }
        C1401810mTQ c1401810mTQ = (C1401810mTQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1401810mTQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1401810mTQ.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BrowseRecordBarConfig(hasRecordText=");
        sb.append(this.LIZ);
        sb.append(", noRecordText=");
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

    public C1401810mTQ() {
        this("%s 位密友看过", "");
    }

    public C1401810mTQ(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
