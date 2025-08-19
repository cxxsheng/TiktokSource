package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19290510Se implements C039G {
    public final boolean LIZ;
    public final Fragment LIZIZ;
    public final User LIZJ;
    public final Bundle LIZLLL;
    public final Aweme LJ;

    public C19290510Se() {
        this(false, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19290510Se)) {
            return false;
        }
        C19290510Se c19290510Se = (C19290510Se) obj;
        return this.LIZ == c19290510Se.LIZ && Intrinsics.areEqual(this.LIZIZ, c19290510Se.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19290510Se.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19290510Se.LIZLLL) && Intrinsics.areEqual(this.LJ, c19290510Se.LJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Fragment fragment = this.LIZIZ;
        int iHashCode = (i + (fragment == null ? 0 : fragment.hashCode())) * 31;
        User user = this.LIZJ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        Bundle bundle = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Aweme aweme = this.LJ;
        return iHashCode3 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageChangeSwipModel(userVisibleHint=");
        sb.append(this.LIZ);
        sb.append(", curFragment=");
        sb.append(this.LIZIZ);
        sb.append(", user=");
        sb.append(this.LIZJ);
        sb.append(", bundle=");
        sb.append(this.LIZLLL);
        sb.append(", aweme=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19290510Se(boolean z, AbstractC19287710Rc abstractC19287710Rc, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : abstractC19287710Rc, null, null, null);
    }

    public C19290510Se(boolean z, Fragment fragment, User user, Bundle bundle, Aweme aweme) {
        this.LIZ = z;
        this.LIZIZ = fragment;
        this.LIZJ = user;
        this.LIZLLL = bundle;
        this.LJ = aweme;
    }
}
