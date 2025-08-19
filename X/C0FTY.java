package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTY, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTY {
    public Integer LIZ;
    public User LIZIZ;

    public final int hashCode() {
        String uid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        User user = this.LIZIZ;
        String secUid = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        User user2 = this.LIZIZ;
        if (user2 != null) {
            secUid = user2.getSecUid();
        }
        sb.append(secUid);
        return StringBuilderCache.release(sb).hashCode();
    }

    public final boolean equals(Object obj) {
        String uid;
        String uid2;
        String secUid;
        if (this == obj) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C0FTY.class, obj.getClass())) {
            return false;
        }
        if (obj instanceof C0FTY) {
            C0FTY c0fty = (C0FTY) obj;
            if (!Intrinsics.areEqual(c0fty.LIZ, this.LIZ)) {
                return false;
            }
            User user = this.LIZIZ;
            String secUid2 = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            User user2 = c0fty.LIZIZ;
            if (user2 != null) {
                uid2 = user2.getUid();
            } else {
                uid2 = null;
            }
            if (Intrinsics.areEqual(uid, uid2)) {
                User user3 = this.LIZIZ;
                if (user3 != null) {
                    secUid = user3.getSecUid();
                } else {
                    secUid = null;
                }
                User user4 = c0fty.LIZIZ;
                if (user4 != null) {
                    secUid2 = user4.getSecUid();
                }
                if (Intrinsics.areEqual(secUid, secUid2)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return super.equals(obj);
    }
}
