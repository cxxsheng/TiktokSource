package X;

import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionContext;
import com.bytedance.creativex.camerakit.camera.session.builder.SessionContextStrategyImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rdw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704770Rdw {
    public final Function0<ICaptureSessionContext> LIZ;
    public final InterfaceC704730Rds LIZIZ;

    public C704770Rdw(Function0 creator, SessionContextStrategyImpl strategy) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = creator;
        this.LIZIZ = strategy;
    }
}
