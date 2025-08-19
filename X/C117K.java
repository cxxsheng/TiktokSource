package X;

import com.ss.android.ugc.aweme.closefriends.model.CloseFriendRelationStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.117K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C117K {
    public final String LIZ;
    public final CloseFriendRelationStatus LIZIZ;
    public final Throwable LIZJ;

    public C117K(CloseFriendRelationStatus originStatus, String uid, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(originStatus, "originStatus");
        this.LIZ = msg;
        this.LIZIZ = originStatus;
        this.LIZJ = th;
    }
}
