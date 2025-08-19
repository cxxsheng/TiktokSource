package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325160kTn extends C1325110kTi {
    public final long LJ;
    public final int LJFF;

    public C1325160kTn() {
        this(10, 0L, "", 0, true, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325160kTn(int i, long j, String cutSameSdkVersion, int i2, boolean z, int i3) {
        super(cutSameSdkVersion, z, i2, i3);
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        this.LJ = j;
        this.LJFF = i;
    }
}
