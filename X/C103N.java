package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103N, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103N {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final User LJ;

    public final String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(uid=");
        sb.append(this.LIZ);
        sb.append(",isMate=");
        sb.append(this.LIZIZ);
        sb.append(",user=");
        if (this.LJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C103N(String uid, boolean z, boolean z2, boolean z3, User user) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = user;
    }
}
