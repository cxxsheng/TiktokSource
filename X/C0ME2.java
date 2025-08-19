package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ME2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0ME2 implements InterfaceC534800KrT {
    public final List<Aweme> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProcessNewResponseEvent，size:");
        sb.append(this.LIZ.size());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0ME2(RequestType requestType, List<? extends Aweme> data) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }
}
