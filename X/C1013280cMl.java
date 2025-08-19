package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013280cMl extends AbstractC1013290cMm {
    public final Aweme LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(aid: ");
        sb.append(this.LIZ.getAid());
        sb.append(", from: ");
        sb.append(this.LIZIZ);
        sb.append(", desc: ");
        sb.append(this.LIZ.getDesc());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1013280cMl(Aweme aweme, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
        this.LIZIZ = i;
    }
}
