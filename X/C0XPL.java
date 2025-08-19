package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XPL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XPL {
    public static final /* synthetic */ int LIZ = 0;

    public static C0XPR LIZ(String dataHash, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(dataHash, "dataHash");
        C0XPQ c0xpq = new C0XPQ(str, str2, z ? 1 : 0);
        c0xpq.LIZ(dataHash);
        return new C0XPR(c0xpq, null);
    }
}
