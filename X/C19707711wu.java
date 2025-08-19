package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19707711wu implements InterfaceC19675511ri {
    public final boolean LIZ;
    public final String LIZIZ;

    public C19707711wu() {
        this(false, 3);
    }

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return true;
    }

    public C19707711wu(boolean z, String curTabId) {
        Intrinsics.checkNotNullParameter(curTabId, "curTabId");
        this.LIZ = z;
        this.LIZIZ = curTabId;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19707711wu(boolean z, int i) {
        String str;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            str = "";
        } else {
            str = null;
        }
        this(z, str);
    }
}
