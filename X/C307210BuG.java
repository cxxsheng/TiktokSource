package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307210BuG extends C307220BuH {
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThemedCompetitionSeatAnimEvent{ userId=");
        sb.append(this.LIZ);
        sb.append(", url=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C307210BuG(String userId, String str) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = userId;
        this.LIZIZ = str;
    }
}
