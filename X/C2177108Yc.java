package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2177108Yc implements QModel {
    public final ArticleDetailParams a;
    public final Aweme b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2177108Yc)) {
            return false;
        }
        C2177108Yc c2177108Yc = (C2177108Yc) obj;
        return Intrinsics.areEqual(this.a, c2177108Yc.a) && Intrinsics.areEqual(this.b, c2177108Yc.b);
    }

    public final int hashCode() {
        ArticleDetailParams articleDetailParams = this.a;
        int iHashCode = (articleDetailParams == null ? 0 : articleDetailParams.hashCode()) * 31;
        Aweme aweme = this.b;
        return iHashCode + (aweme != null ? aweme.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArticleQModel(articleDetailParams=");
        sb.append(this.a);
        sb.append(", aweme=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2177108Yc(ArticleDetailParams articleDetailParams, Aweme aweme) {
        this.a = articleDetailParams;
        this.b = aweme;
    }
}
