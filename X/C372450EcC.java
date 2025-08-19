package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.list.MateListState;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372450EcC {
    public final MateListState LIZ;
    public final List<User> LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C372450EcC)) {
            return false;
        }
        C372450EcC c372450EcC = (C372450EcC) obj;
        return this.LIZ == c372450EcC.LIZ && Intrinsics.areEqual(this.LIZIZ, c372450EcC.LIZIZ) && this.LIZJ == c372450EcC.LIZJ;
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ;
    }

    public final boolean LIZ() {
        MateListState mateListState = this.LIZ;
        if (mateListState != MateListState.Loading && mateListState != MateListState.Init) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{state:");
        sb.append(this.LIZ);
        sb.append(", source:");
        sb.append(this.LIZJ);
        sb.append(", userList:");
        sb.append(this.LIZIZ.size());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C372450EcC(MateListState state, List<? extends User> userList, int i) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(userList, "userList");
        this.LIZ = state;
        this.LIZIZ = userList;
        this.LIZJ = i;
    }
}
