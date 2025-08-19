package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.AbsEmoticonPage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741140vIj {
    public final int LIZ;
    public final AbsEmoticonPage<?> LIZIZ;

    public C1741140vIj() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageOp(action=");
        sb.append(this.LIZ);
        sb.append(", page=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1741140vIj(int i, AbsEmoticonPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.LIZ = i;
        this.LIZIZ = page;
    }
}
