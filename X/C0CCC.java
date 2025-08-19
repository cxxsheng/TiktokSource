package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CCC, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCC {
    public final IBaseUser LIZ;
    public final String LIZIZ = "public_screen_area";

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CCC)) {
            return false;
        }
        C0CCC c0ccc = (C0CCC) obj;
        return Intrinsics.areEqual(this.LIZ, c0ccc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ccc.LIZIZ);
    }

    public final int hashCode() {
        IBaseUser iBaseUser = this.LIZ;
        return ((iBaseUser == null ? 0 : iBaseUser.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteLinkPublicScreenEvent(user=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CCC(User user) {
        this.LIZ = user;
    }
}
