package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.UserVerify;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xo9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863980Xo9 {
    public final UserVerify LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final UrlModel LIZLLL;

    public C863980Xo9() {
        this(null, false, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C863980Xo9)) {
            return false;
        }
        C863980Xo9 c863980Xo9 = (C863980Xo9) obj;
        return Intrinsics.areEqual(this.LIZ, c863980Xo9.LIZ) && this.LIZIZ == c863980Xo9.LIZIZ && Intrinsics.areEqual(this.LIZJ, c863980Xo9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c863980Xo9.LIZLLL);
    }

    public final int hashCode() {
        UserVerify userVerify = this.LIZ;
        int iHashCode = (((userVerify == null ? 0 : userVerify.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        UrlModel urlModel = this.LIZLLL;
        return iHashCode2 + (urlModel != null ? urlModel.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CornerMarkConfig(userVerify=");
        sb.append(this.LIZ);
        sb.append(", extraCornerMark=");
        sb.append(this.LIZIZ);
        sb.append(", extraIconResId=");
        sb.append(this.LIZJ);
        sb.append(", extraIconUrl=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C863980Xo9(UserVerify userVerify, boolean z, Integer num, int i) {
        userVerify = (i & 1) != 0 ? null : userVerify;
        z = (i & 2) != 0 ? false : z;
        num = (i & 4) != 0 ? null : num;
        this.LIZ = userVerify;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = null;
    }
}
