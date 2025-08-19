package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0trR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1685780trR extends C13YX<InterfaceC791210Uu4<Double>> {
    public final int d;
    public final C1678240tfH e;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        return "VRHeadposeChangedCallback";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1685780trR(C562590LvC callback) {
        super(callback, true);
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.d = 5;
        this.e = new C1678240tfH(this, callback);
    }
}
