package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189210gwW {
    public final Word LIZ;
    public final SuggestWordResponse LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1189210gwW)) {
            return false;
        }
        C1189210gwW c1189210gwW = (C1189210gwW) obj;
        return Intrinsics.areEqual(this.LIZ, c1189210gwW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1189210gwW.LIZIZ);
    }

    public final int hashCode() {
        Word word = this.LIZ;
        int iHashCode = (word == null ? 0 : word.hashCode()) * 31;
        SuggestWordResponse suggestWordResponse = this.LIZIZ;
        return iHashCode + (suggestWordResponse != null ? suggestWordResponse.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WordCache(word=");
        sb.append(this.LIZ);
        sb.append(", sugResponse=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1189210gwW(Word word, SuggestWordResponse suggestWordResponse) {
        this.LIZ = word;
        this.LIZIZ = suggestWordResponse;
    }
}
