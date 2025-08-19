package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569180MDx implements InterfaceC534800KrT {
    public final List<Aweme> LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HandleFastRefreshEvent, size:");
        sb.append(this.LIZ.size());
        sb.append(", type:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C569180MDx(List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = 1;
    }
}
