package X;

import com.bytedance.android.live.core.log.ALogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0npI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453810npI implements C07VH, InterfaceC1454090npk {
    public final InterfaceC1453780npF a;
    public final C1453850npM b;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastInLiveInstanceScope", "BroadcastShellRoomStateService start");
        InterfaceC1453780npF interfaceC1453780npF = this.a;
        interfaceC1453780npF.LIZJ(interfaceC1453780npF.getScope(), InterfaceC1454090npk.class);
    }

    @Override // X.InterfaceC1454090npk
    public final void LLLLLLLZIL(InterfaceC639050OvE liveStreamCtr) {
        Intrinsics.checkNotNullParameter(liveStreamCtr, "liveStreamCtr");
        ALogger.i("BroadcastInLiveInstanceScope", "BroadcastShellRoomStateService onStreamReady");
        this.b.LLLLLLLZIL(liveStreamCtr);
    }

    public C1453810npI(InterfaceC1453780npF inst, C1453850npM shellStateDispatcher) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(shellStateDispatcher, "shellStateDispatcher");
        this.a = inst;
        this.b = shellStateDispatcher;
    }
}
