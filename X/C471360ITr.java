package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ITr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471360ITr {

    @SerializedName("from")
    public final String LIZ;

    @SerializedName("from_pre")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C471360ITr)) {
            return false;
        }
        C471360ITr c471360ITr = (C471360ITr) obj;
        return Intrinsics.areEqual(this.LIZ, c471360ITr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c471360ITr.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileFollowerNoticeMarkReadRequest(from=");
        sb.append(this.LIZ);
        sb.append(", fromPre=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C471360ITr() {
        this(null, null);
    }

    public C471360ITr(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
