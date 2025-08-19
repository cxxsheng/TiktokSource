package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086O, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C086O {

    @SerializedName("words_source")
    public String LIZ;

    @SerializedName("query_id")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C086O)) {
            return false;
        }
        C086O c086o = (C086O) obj;
        return Intrinsics.areEqual(this.LIZ, c086o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c086o.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WordsQueryRecord(wordsSource=");
        sb.append(this.LIZ);
        sb.append(", queryId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C086O(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
