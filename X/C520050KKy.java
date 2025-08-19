package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C520050KKy extends EndResult {
    public final C0LC6 LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Failed error:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C520050KKy(C0LC6 error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ = error;
    }
}
