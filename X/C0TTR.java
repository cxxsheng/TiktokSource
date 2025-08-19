package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TTR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TTR extends C0TTO {
    public final EndResult LIZ;
    public final Object LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishState:Finish result:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C0TTR(EndResult result, PublishModel publishModel) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
        this.LIZIZ = publishModel;
    }
}
