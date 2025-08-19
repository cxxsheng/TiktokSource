package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325020kTZ extends C1325110kTi {
    public final String LJ;
    public final int LJFF;
    public final String LJI;

    public C1325020kTZ() {
        this("", "0", 20, "");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1325020kTZ(String cutSameSdkVersion, String cursor, int i, String activityName) {
        super(cutSameSdkVersion, false, 14);
        Intrinsics.checkNotNullParameter(cutSameSdkVersion, "cutSameSdkVersion");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        this.LJ = cursor;
        this.LJFF = i;
        this.LJI = activityName;
    }
}
