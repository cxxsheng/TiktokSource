package X;

import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611540rvh implements InterfaceC926150a6E, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC926150a6E
    public final C1602980rht q80(IMessageManager origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        return new C1602980rht(origin);
    }
}
