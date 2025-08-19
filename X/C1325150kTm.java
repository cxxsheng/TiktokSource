package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325150kTm extends C1325110kTi {
    public long LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;

    public C1325150kTm() {
        this("", 0L, 10, "", "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325150kTm(String cutSameSdkVersion, long j, int i, String userId, String secUserId) {
        super(cutSameSdkVersion, false, 14);
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(secUserId, "secUserId");
        this.LJ = j;
        this.LJFF = i;
        this.LJI = userId;
        this.LJII = secUserId;
    }
}
