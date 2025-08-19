package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21223217ul implements C07VH {
    public final InterfaceC21225117v4 a;
    public final InterfaceC1636450sZs b;
    public long c;
    public final C958950ax8 d;
    public long e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C21223217ul(C21222417ud listRoomRepository, InterfaceC21225117v4 giftDetailRepository, InterfaceC1636450sZs roomDataService) {
        Intrinsics.checkNotNullParameter(listRoomRepository, "listRoomRepository");
        Intrinsics.checkNotNullParameter(giftDetailRepository, "giftDetailRepository");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = giftDetailRepository;
        this.b = roomDataService;
        this.d = new C958950ax8();
        new C1919790zws(0);
    }
}
