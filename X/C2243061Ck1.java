package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ck1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243061Ck1 {
    public final Aweme LIZ;
    public final User LIZIZ;
    public final int LIZJ;
    public final Bundle LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2243061Ck1)) {
            return false;
        }
        C2243061Ck1 c2243061Ck1 = (C2243061Ck1) obj;
        return Intrinsics.areEqual(this.LIZ, c2243061Ck1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2243061Ck1.LIZIZ) && this.LIZJ == c2243061Ck1.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2243061Ck1.LIZLLL);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (user == null ? 0 : user.hashCode())) * 31) + this.LIZJ) * 31;
        Bundle bundle = this.LIZLLL;
        return iHashCode2 + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightReplyParams(aweme=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", sceneType=");
        sb.append(this.LIZJ);
        sb.append(", bundle=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2243061Ck1(Aweme aweme, User user, int i, Bundle bundle) {
        this.LIZ = aweme;
        this.LIZIZ = user;
        this.LIZJ = i;
        this.LIZLLL = bundle;
    }
}
