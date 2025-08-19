package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rl2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604930rl2 {
    public final IBaseUser LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1604930rl2)) {
            return false;
        }
        C1604930rl2 c1604930rl2 = (C1604930rl2) obj;
        return Intrinsics.areEqual(this.LIZ, c1604930rl2.LIZ) && this.LIZIZ == c1604930rl2.LIZIZ && this.LIZJ == c1604930rl2.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1604930rl2.LIZLLL);
    }

    public final int hashCode() {
        IBaseUser iBaseUser = this.LIZ;
        int iHashCode = (((((iBaseUser == null ? 0 : iBaseUser.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RankItem(user=");
        sb.append(this.LIZ);
        sb.append(", rank=");
        sb.append(this.LIZIZ);
        sb.append(", isHidden=");
        sb.append(this.LIZJ);
        sb.append(", exactlyScore=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1604930rl2(IBaseUser iBaseUser, int i, boolean z, String str) {
        this.LIZ = iBaseUser;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = str;
    }
}
