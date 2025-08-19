package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10YT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10YT {
    public final Context LIZ;
    public final User LIZIZ;
    public String LIZJ;
    public FollowStatus LIZLLL;
    public int LJ;
    public boolean LJFF;
    public LifecycleOwner LJI;
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10YT)) {
            return false;
        }
        C10YT c10yt = (C10YT) obj;
        return Intrinsics.areEqual(this.LIZ, c10yt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10yt.LIZIZ);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        User user = this.LIZIZ;
        return iHashCode + (user != null ? user.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarPopViewTriggerParams(context=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10YT(Context context, User user) {
        this.LIZ = context;
        this.LIZIZ = user;
    }
}
