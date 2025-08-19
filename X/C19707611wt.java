package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19707611wt implements InterfaceC19675511ri {
    public final boolean LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return false;
    }

    public C19707611wt() {
        this(false, "");
    }

    public C19707611wt(boolean z, String curTabId) {
        Intrinsics.checkNotNullParameter(curTabId, "curTabId");
        this.LIZ = z;
        this.LIZIZ = curTabId;
    }
}
