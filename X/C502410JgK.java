package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C502410JgK extends EndResult {
    public final CreateBaseAwemeResponse LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success response:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C502410JgK(CreateBaseAwemeResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
    }
}
