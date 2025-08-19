package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.RecWord;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07w4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2064107w4 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("keywords")
    public final List<RecWord> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2064107w4)) {
            return false;
        }
        C2064107w4 c2064107w4 = (C2064107w4) obj;
        return Intrinsics.areEqual(this.LIZ, c2064107w4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2064107w4.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        List<RecWord> list = this.LIZIZ;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LLMChatAnswer(text=");
        sb.append(this.LIZ);
        sb.append(", wordList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<RecWord> LIZIZ() {
        return this.LIZIZ;
    }

    public C2064107w4() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    public C2064107w4(String text, List<RecWord> list) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
        this.LIZIZ = list;
    }
}
