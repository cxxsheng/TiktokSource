package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.RecWord;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2029207qR {

    @SerializedName("rec_word")
    public final List<RecWord> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2029207qR) && Intrinsics.areEqual(this.LIZ, ((C2029207qR) obj).LIZ);
    }

    public final int hashCode() {
        List<RecWord> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecWordListRequestBody(rec=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2029207qR() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public C2029207qR(List<RecWord> list) {
        this.LIZ = list;
    }
}
