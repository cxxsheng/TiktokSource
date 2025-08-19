package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Frq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407630Frq {
    public final int LIZ;
    public final User LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C407630Frq)) {
            return false;
        }
        C407630Frq c407630Frq = (C407630Frq) obj;
        return this.LIZ == c407630Frq.LIZ && Intrinsics.areEqual(this.LIZIZ, c407630Frq.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        User user = this.LIZIZ;
        return i + (user == null ? 0 : user.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadViewConfig(type=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C407630Frq() {
        this(0, null);
    }

    public C407630Frq(int i, User user) {
        this.LIZ = i;
        this.LIZIZ = user;
    }
}
