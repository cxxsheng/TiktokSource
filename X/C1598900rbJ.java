package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598900rbJ implements InterfaceC1598910rbK, InterfaceC775090ULw {
    public final InterfaceC1598910rbK a;

    @Override // X.InterfaceC1598910rbK
    public final long LIZ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC1598910rbK
    public final String LJIIIZ() {
        return this.a.LJIIIZ();
    }

    @Override // X.InterfaceC1598910rbK
    public final long getReceiveTime() {
        return this.a.getReceiveTime();
    }

    @Override // X.InterfaceC1598910rbK
    public final boolean isSelfSendFake() {
        return this.a.isSelfSendFake();
    }

    @Override // X.InterfaceC1598910rbK
    public final boolean isSendReview() {
        return this.a.isSendReview();
    }

    public C1598900rbJ(InterfaceC1598910rbK data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }
}
