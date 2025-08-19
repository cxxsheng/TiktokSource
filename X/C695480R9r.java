package X;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent;
import kotlin.Pair;

/* renamed from: X.0R9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695480R9r extends SessionContextChangeEvent {
    public final Pair<C0RA8<?>, ICaptureSessionContext> LIZ;
    public final Pair<C0RA8<?>, ICaptureSessionContext> LIZIZ;
    public final boolean LIZJ;

    @Override // com.bytedance.creativex.camerakit.camera.session.event.SessionContextChangeEvent
    public final Pair<C0RA8<?>, ICaptureSessionContext> LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C695480R9r(Pair<? extends C0RA8<?>, ICaptureSessionContext> pair, Pair<? extends C0RA8<?>, ICaptureSessionContext> pair2, boolean z) {
        super(0);
        this.LIZ = pair;
        this.LIZIZ = pair2;
        this.LIZJ = z;
    }
}
