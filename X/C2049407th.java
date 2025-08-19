package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.RecWord;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2049407th {

    @SerializedName("rec_word")
    public final RecWord LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2049407th) && Intrinsics.areEqual(this.LIZ, ((C2049407th) obj).LIZ);
    }

    public final int hashCode() {
        RecWord recWord = this.LIZ;
        if (recWord == null) {
            return 0;
        }
        return recWord.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecWordRequestBody(rec=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2049407th() {
        this(null);
    }

    public C2049407th(RecWord recWord) {
        this.LIZ = recWord;
    }
}
