package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559700LqX {
    public final int LIZ;
    public final IMUser LIZIZ;

    public final int hashCode() {
        String uid;
        IMUser iMUser = this.LIZIZ;
        if (iMUser != null && (uid = iMUser.getUid()) != null) {
            return uid.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        String uid;
        if (!(obj instanceof C559700LqX)) {
            return false;
        }
        IMUser iMUser = this.LIZIZ;
        String uid2 = null;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        IMUser iMUser2 = ((C559700LqX) obj).LIZIZ;
        if (iMUser2 != null) {
            uid2 = iMUser2.getUid();
        }
        return Intrinsics.areEqual(uid, uid2);
    }

    public C559700LqX(int i, IMUser hitUser) {
        Intrinsics.checkNotNullParameter(hitUser, "hitUser");
        this.LIZ = i;
        this.LIZIZ = hitUser;
    }
}
