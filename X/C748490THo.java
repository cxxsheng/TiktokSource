package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0THo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748490THo {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C748490THo(boolean z, String str, String toast, int i) {
        str = (i & 2) != 0 ? null : str;
        toast = (i & 4) != 0 ? "" : toast;
        Intrinsics.checkNotNullParameter(toast, "toast");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = toast;
    }
}
