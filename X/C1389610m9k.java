package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.privacy.service.permission.PermissionAwemeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389610m9k {
    public final int LIZ;
    public final PermissionAwemeType LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1389610m9k)) {
            return false;
        }
        C1389610m9k c1389610m9k = (C1389610m9k) obj;
        return this.LIZ == c1389610m9k.LIZ && this.LIZIZ == c1389610m9k.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1389610m9k.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        PermissionAwemeType permissionAwemeType = this.LIZIZ;
        return ((i + (permissionAwemeType == null ? 0 : permissionAwemeType.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneParam(permissionValue=");
        sb.append(this.LIZ);
        sb.append(", awemeType=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1389610m9k(int i, PermissionAwemeType permissionAwemeType, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = i;
        this.LIZIZ = permissionAwemeType;
        this.LIZJ = enterFrom;
    }
}
