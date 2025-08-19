package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649770svM implements InterfaceC1649780svN, C07VH {
    public final C1647180srB a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C1649770svM(C1647180srB selectReceiverService) {
        Intrinsics.checkNotNullParameter(selectReceiverService, "selectReceiverService");
        this.a = selectReceiverService;
    }

    @Override // X.InterfaceC1649780svN
    public final void selectReceiver(String receiverId) {
        Intrinsics.checkNotNullParameter(receiverId, "receiverId");
        this.a.LIZ(receiverId, ChangeReceiverSource.Other);
    }
}
