package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20922316nK implements InterfaceC20973716vc {
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC20961816th LIZJ;
    public final InterfaceC20900716jq LIZLLL;

    @Override // X.InterfaceC20973716vc
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20973716vc
    public final void detach() {
    }

    public C20922316nK(String uid, String secUID, InterfaceC20961816th linkOutManager, InterfaceC20900716jq context) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        Intrinsics.checkNotNullParameter(linkOutManager, "linkOutManager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = uid;
        this.LIZIZ = secUID;
        this.LIZJ = linkOutManager;
        this.LIZLLL = context;
    }
}
