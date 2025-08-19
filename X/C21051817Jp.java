package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Jp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21051817Jp extends C21051917Jq {
    public final long LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21051817Jp(long j, long j2, String inviteUserId, String str, C17LF listener) {
        super(listener);
        Intrinsics.checkNotNullParameter(inviteUserId, "inviteUserId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = inviteUserId;
        this.LJFF = str;
    }
}
