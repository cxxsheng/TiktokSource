package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053010dOq extends AbstractC1053020dOr {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1053010dOq(CommentRoot commentRoot, String event, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        String str3 = null;
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
            str3 = commentRoot.LIZIZ;
        } else {
            str2 = null;
        }
        this(event, str2, str3, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1053010dOq(String event, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(str2);
        sb.append('-');
        sb.append(str3);
        super(event, StringBuilderCache.release(sb));
    }
}
