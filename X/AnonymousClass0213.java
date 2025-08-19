package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0213, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0213 {
    public final int LIZ;
    public final List<? extends User> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0213)) {
            return false;
        }
        AnonymousClass0213 anonymousClass0213 = (AnonymousClass0213) obj;
        return this.LIZ == anonymousClass0213.LIZ && Intrinsics.areEqual(this.LIZIZ, anonymousClass0213.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<? extends User> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentPartSeeParams(userCount=");
        sb.append(this.LIZ);
        sb.append(", userList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0213() {
        this(0, null);
    }

    public AnonymousClass0213(int i, List<? extends User> list) {
        this.LIZ = i;
        this.LIZIZ = list;
    }
}
