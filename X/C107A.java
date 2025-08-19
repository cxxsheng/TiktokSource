package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107A, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C107A {
    public final PandaEventViewModel.PageVisibleChangedEvent LIZ;
    public final User LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C107A)) {
            return false;
        }
        C107A c107a = (C107A) obj;
        return this.LIZ == c107a.LIZ && Intrinsics.areEqual(this.LIZIZ, c107a.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        User user = this.LIZIZ;
        return iHashCode + (user == null ? 0 : user.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PandaVisibleStateData(event=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C107A(PandaEventViewModel.PageVisibleChangedEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZ = event;
        this.LIZIZ = user;
    }
}
