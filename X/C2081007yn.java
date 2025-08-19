package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2081007yn {
    public final int LIZ = 0;
    public final Aweme LIZIZ = null;
    public Aweme LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2081007yn)) {
            return false;
        }
        C2081007yn c2081007yn = (C2081007yn) obj;
        return this.LIZ == c2081007yn.LIZ && Intrinsics.areEqual(this.LIZIZ, c2081007yn.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        return i + (aweme == null ? 0 : aweme.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryAwemeExchangeEvent(type=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
