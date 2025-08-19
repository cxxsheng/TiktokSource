package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Dm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21035917Dm extends AbstractC21029917Be implements InterfaceC21036317Dq {
    public final C17E3 LIZIZ;

    @Override // X.InterfaceC21036317Dq
    public final C17E3 LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.C17GB
    public final C17D6 LIZ() {
        return C21036217Dp.LIZ(this);
    }

    @Override // X.C17GB
    public final C17DC LIZIZ() {
        return new C21035017Dd();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21035917Dm(C17E3 linkInfo) {
        super("PkStandardEndReqFailedToLink");
        Intrinsics.checkNotNullParameter(linkInfo, "linkInfo");
        this.LIZIZ = linkInfo;
    }
}
