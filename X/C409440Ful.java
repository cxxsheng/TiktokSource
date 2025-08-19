package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ful, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409440Ful {

    @SerializedName("keyword")
    public final String LIZ;

    @SerializedName("history_time")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409440Ful)) {
            return false;
        }
        C409440Ful c409440Ful = (C409440Ful) obj;
        return Intrinsics.areEqual(this.LIZ, c409440Ful.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409440Ful.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchKeywordHistoryItem(keyword=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZIZ;
    }

    public C409440Ful() {
        this("", 0L);
    }

    public C409440Ful(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
