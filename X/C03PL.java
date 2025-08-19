package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03PL, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PL extends C03P2 {
    public final String c;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return this.c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C03PL(C03QH selector) {
        super(selector);
        Intrinsics.checkNotNullParameter(selector, "selector");
        this.c = "previous_page";
    }
}
