package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.RecommendQuestion;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.rips.State;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1716810ufU implements State {
    public final String a;
    public final Map<String, String> b;
    public final RecommendQuestion c;
    public final SearchAdQuestion d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1716810ufU)) {
            return false;
        }
        C1716810ufU c1716810ufU = (C1716810ufU) obj;
        return Intrinsics.areEqual(this.a, c1716810ufU.a) && Intrinsics.areEqual(this.b, c1716810ufU.b) && Intrinsics.areEqual(this.c, c1716810ufU.c) && Intrinsics.areEqual(this.d, c1716810ufU.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.b;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        RecommendQuestion recommendQuestion = this.c;
        int iHashCode3 = (iHashCode2 + (recommendQuestion == null ? 0 : recommendQuestion.hashCode())) * 31;
        SearchAdQuestion searchAdQuestion = this.d;
        return iHashCode3 + (searchAdQuestion != null ? searchAdQuestion.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendQuestionState(question=");
        sb.append(this.a);
        sb.append(", ext=");
        sb.append(this.b);
        sb.append(", recommendQuestion=");
        sb.append(this.c);
        sb.append(", searchAdQuestion=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1716810ufU() {
        this(null, null, null, null);
    }

    public C1716810ufU(String str, Map<String, String> map, RecommendQuestion recommendQuestion, SearchAdQuestion searchAdQuestion) {
        this.a = str;
        this.b = map;
        this.c = recommendQuestion;
        this.d = searchAdQuestion;
    }
}
