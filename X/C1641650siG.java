package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0siG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641650siG implements C07VH {
    public final InterfaceC261430A6g a;
    public final InterfaceC1628390sMs b;
    public final C1643770slg c;
    public final boolean d;
    public final int e;
    public int f;
    public boolean g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1641650siG(InterfaceC261430A6g notifyMessageSender, InterfaceC1628390sMs messageManagerService, C1643770slg listService) {
        Intrinsics.checkNotNullParameter(notifyMessageSender, "notifyMessageSender");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        Intrinsics.checkNotNullParameter(listService, "listService");
        this.a = notifyMessageSender;
        this.b = messageManagerService;
        this.c = listService;
        this.d = C1643510slG.LIZLLL().LIZ();
        this.e = C1643510slG.LIZLLL().LIZIZ();
        this.f = C1643510slG.LIZLLL().LIZJ();
        this.g = true;
    }
}
