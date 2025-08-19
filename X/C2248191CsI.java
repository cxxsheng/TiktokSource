package X;

import com.ss.android.ugc.aweme.utils.FpsMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248191CsI implements C15EJ {
    public final FpsMonitor LIZ;
    public final /* synthetic */ FpsMonitor LIZIZ;

    @Override // X.C15EJ
    public final Object LIZ() {
        return this.LIZ;
    }

    public final void LJIILLIIL() {
        this.LIZIZ.LJII(500L);
    }

    public final void start() {
        this.LIZIZ.start();
    }

    public C2248191CsI(FpsMonitor fpsMonitor) {
        this.LIZIZ = fpsMonitor;
        this.LIZ = fpsMonitor;
    }

    public final void LJIILIIL(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.LIZ(value, key);
    }
}
