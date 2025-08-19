package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10X0, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10X0 {
    public final String LIZ;
    public final User LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10X0)) {
            return false;
        }
        C10X0 c10x0 = (C10X0) obj;
        return Intrinsics.areEqual(this.LIZ, c10x0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10x0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10x0.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MobNotSeeViewImpressionIfNeededParam(displayText=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10X0(User user, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = user;
        this.LIZJ = str2;
    }
}
