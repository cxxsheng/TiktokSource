package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19286210Qn implements C039G {
    public final boolean LIZ;
    public final User LIZIZ;
    public final Bundle LIZJ;
    public final Aweme LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19286210Qn)) {
            return false;
        }
        C19286210Qn c19286210Qn = (C19286210Qn) obj;
        return this.LIZ == c19286210Qn.LIZ && Intrinsics.areEqual(this.LIZIZ, c19286210Qn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19286210Qn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19286210Qn.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        User user = this.LIZIZ;
        int iHashCode = (i + (user == null ? 0 : user.hashCode())) * 31;
        Bundle bundle = this.LIZJ;
        int iHashCode2 = (iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        return iHashCode2 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParentResumeModel(isFirstOpen=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", bundle=");
        sb.append(this.LIZJ);
        sb.append(", aweme=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19286210Qn(boolean z, User user, Bundle bundle, Aweme aweme) {
        this.LIZ = z;
        this.LIZIZ = user;
        this.LIZJ = bundle;
        this.LIZLLL = aweme;
    }
}
