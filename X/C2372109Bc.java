package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Bc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2372109Bc {
    public final String LIZ;
    public final Aweme LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2372109Bc)) {
            return false;
        }
        C2372109Bc c2372109Bc = (C2372109Bc) obj;
        return Intrinsics.areEqual(this.LIZ, c2372109Bc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2372109Bc.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        return iHashCode + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClickDislikeEvent(eventType=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2372109Bc() {
        this("", null);
    }

    public C2372109Bc(String str, Aweme aweme) {
        this.LIZ = str;
        this.LIZIZ = aweme;
    }
}
