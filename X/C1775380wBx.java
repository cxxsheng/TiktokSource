package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import java.util.HashMap;

/* renamed from: X.0wBx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775380wBx extends AbstractC1775400wBz {
    public InterfaceC1775420wC1 LIZ;
    public final SensorManager LIZIZ;
    public C1775390wBy LIZJ;
    public HashMap<Integer, Sensor> LIZLLL;
    public final InterfaceC1775430wC2 LJ;

    @Override // X.AbstractC1775400wBz
    public final void LIZJ() {
        InterfaceC1775430wC2 interfaceC1775430wC2 = this.LJ;
        if (interfaceC1775430wC2 != null) {
            ((C1775410wC0) interfaceC1775430wC2).LIZ.unregisterSensorListener(this.LIZIZ, this.LIZJ);
            return;
        }
        this.LIZIZ.unregisterListener(this.LIZJ);
    }

    @Override // X.AbstractC1775400wBz
    public final void LIZ(InterfaceC1775420wC1 interfaceC1775420wC1) {
        synchronized (this) {
            this.LIZ = interfaceC1775420wC1;
        }
    }

    public C1775380wBx(Context context, C1775410wC0 c1775410wC0) {
        this.LIZIZ = (SensorManager) context.getSystemService("sensor");
        this.LJ = c1775410wC0;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0wBy] */
    @Override // X.AbstractC1775400wBz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(int r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1775380wBx.LIZIZ(int, java.util.List):boolean");
    }
}
