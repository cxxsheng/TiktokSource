package X;

import com.bytedance.android.livesdk.HostAppMonitorService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457840nvn implements InterfaceC1461010o0u, C07VH {
    public final Map<InterfaceC1457860nvp, C18567078w> a = new LinkedHashMap();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1461010o0u
    public final void LJIIIIZZ(final C1635490sYK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C18567078w c18567078w = new C18567078w() { // from class: X.0nvo
            @Override // X.C18567078w, X.InterfaceC1269100j1N
            public final void LJ(boolean z, boolean z2) {
                listener.LIZ(z);
            }
        };
        this.a.put(listener, c18567078w);
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(c18567078w);
    }

    @Override // X.InterfaceC1461010o0u
    public final void LJIL(C1635490sYK listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C18567078w c18567078wRemove = this.a.remove(listener);
        if (c18567078wRemove == null) {
            return;
        }
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZIZ(c18567078wRemove);
    }
}
