package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2203508dS implements QModel {
    public final Aweme a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2203508dS) && Intrinsics.areEqual(this.a, ((C2203508dS) obj).a);
    }

    public final int hashCode() {
        Aweme aweme = this.a;
        if (aweme == null) {
            return 0;
        }
        return aweme.hashCode();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenFeedQModel(aweme=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2203508dS() {
        this(null);
    }

    public C2203508dS(Aweme aweme) {
        this.a = aweme;
    }
}
