package X;

import android.hardware.Sensor;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.algorithm.IVEAlgorithmParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RN4, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RN4 implements InterfaceC698940RMz {
    public final Sensor LIZ;
    public final VERecorder.VERecorderLensCallback LIZIZ;
    public final C0RN9 LIZJ;

    @Override // X.InterfaceC698940RMz
    public final AbstractC698790RMk LIZ() {
        return new AbstractC698790RMk() { // from class: X.0RN3
            {
                String[] strArr = {"ShakingDetect"};
            }
        };
    }

    @Override // X.InterfaceC698940RMz
    public final IVEAlgorithmParam LIZIZ(Boolean bool) {
        C1761670vpq c1761670vpq = new C1761670vpq();
        c1761670vpq.resultCallback = this.LIZIZ;
        c1761670vpq.LJ = this.LIZJ.LJI();
        c1761670vpq.LJFF = this.LIZJ.LIZ();
        c1761670vpq.LIZLLL = this.LIZJ.LJIIIZ();
        return c1761670vpq;
    }

    public C0RN4(Sensor sensor, C698760RMh callback, C0RN9 config) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = sensor;
        this.LIZIZ = callback;
        this.LIZJ = config;
    }
}
