package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103M, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103M {
    public final String LIZ;
    public final boolean LIZIZ;
    public final User LIZJ;
    public Integer LIZLLL;

    public final String toString() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(uid=");
        sb.append(this.LIZ);
        sb.append(",isMate=");
        sb.append(this.LIZIZ);
        sb.append(",user=");
        if (this.LIZJ != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C103M(User user, String uid, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = z;
        this.LIZJ = user;
    }
}
