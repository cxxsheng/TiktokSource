package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FrQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407370FrQ {
    public final Challenge LIZ;
    public final String LIZIZ;
    public final List<Aweme> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407370FrQ)) {
            return false;
        }
        C407370FrQ c407370FrQ = (C407370FrQ) obj;
        return Intrinsics.areEqual(this.LIZ, c407370FrQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c407370FrQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c407370FrQ.LIZJ);
    }

    public final int hashCode() {
        Challenge challenge = this.LIZ;
        return ((((challenge == null ? 0 : challenge.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideVideoState(challenge=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407370FrQ() {
        this(null, "", new ArrayList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C407370FrQ(Challenge challenge, String title, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZ = challenge;
        this.LIZIZ = title;
        this.LIZJ = list;
    }
}
