package X;

import com.ss.android.vesdk.VESensorInfoHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HRV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HRV implements C1HRT {
    public static final C1HRV LIZIZ = new C1HRV();
    public static final VESensorInfoHolder LIZJ = VESensorInfoHolder.getInstance();

    static {
        C1HRT.LIZ.getClass();
    }

    @Override // X.C1HRT
    public final void LIZIZ(boolean z) {
        LIZJ.setSensorMode(z);
    }

    @Override // X.C1HRT
    public final void LIZJ(float[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        LIZJ.setFov(value);
    }

    @Override // X.C1HRT
    public final void LIZ(float[] fArr, double d) {
        LIZJ.setRotationSensorInfo(fArr, d);
    }
}
