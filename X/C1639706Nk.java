package X;

import com.bytedance.android.live.base.model.user.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1639706Nk {
    public final String LIZ;
    public final User LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        C1639706Nk c1639706Nk;
        String str = this.LIZ;
        String str2 = null;
        if ((obj instanceof C1639706Nk) && (c1639706Nk = (C1639706Nk) obj) != null) {
            str2 = c1639706Nk.LIZ;
        }
        return Intrinsics.areEqual(str, str2);
    }

    public C1639706Nk(String uid, User admin) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(admin, "admin");
        this.LIZ = uid;
        this.LIZIZ = admin;
    }
}
