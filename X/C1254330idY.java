package X;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0idY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254330idY implements InterfaceC1254390ide {
    public final /* synthetic */ InterfaceC1254410idg a;

    public C1254330idY(InterfaceC1254410idg interfaceC1254410idg) {
        this.a = interfaceC1254410idg;
    }

    @Override // X.InterfaceC1254390ide
    public final void LJIILLIIL(Context context, Intent intent, String routeSession) {
        Intrinsics.checkNotNullParameter(routeSession, "routeSession");
        this.a.LIZ(intent, routeSession);
    }
}
