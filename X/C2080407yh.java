package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2080407yh {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final FollowStatus LIZJ;
    public final LifecycleOwner LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2080407yh)) {
            return false;
        }
        C2080407yh c2080407yh = (C2080407yh) obj;
        return Intrinsics.areEqual(this.LIZ, c2080407yh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2080407yh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2080407yh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2080407yh.LIZLLL) && Intrinsics.areEqual(this.LJ, c2080407yh.LJ);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context == null ? 0 : context.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        FollowStatus followStatus = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (followStatus == null ? 0 : followStatus.hashCode())) * 31;
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TriggerPopViewAfterFeedFamiliarFollowParams(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", followStatus=");
        sb.append(this.LIZJ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZLLL);
        sb.append(", enterFrom=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2080407yh(Context context, Aweme aweme, FollowStatus followStatus, Fragment fragment, String str) {
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = followStatus;
        this.LIZLLL = fragment;
        this.LJ = str;
    }
}
