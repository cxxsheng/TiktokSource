package X;

import com.ss.avframework.engine.AudioDeviceModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P33, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P33 {
    public final C0P1E LIZ;
    public AudioDeviceModule.AudioRenderSink LIZIZ;

    public C0P33(C0P1E c0p1e) {
        this.LIZ = c0p1e;
    }

    public final void LIZ(C0P2A value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C0P1E c0p1e = this.LIZ;
        if (c0p1e != null) {
            c0p1e.addSeiField(null, value.LIZ, 1, false, false, 0);
        }
    }
}
