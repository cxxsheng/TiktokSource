package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190731Aho {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        switch (status.hashCode()) {
            case -1797955222:
                if (!status.equals("Reviewing")) {
                    return 3;
                }
                return 2;
            case 78851375:
                if (!status.equals("Reset")) {
                    return 3;
                }
                return 6;
            case 381735782:
                if (!status.equals("SelfVisible")) {
                    return 3;
                }
                return 5;
            case 1955373352:
                status.equals("Accept");
                return 3;
            case 2043376075:
                if (!status.equals("Delete")) {
                    return 3;
                }
                return 8;
            default:
                return 3;
        }
    }
}
