package X;

import android.hardware.SensorEvent;
import com.bytedance.ies.motion.UTurnParam;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20017613Dv implements InterfaceC20017713Dw {
    public final LinkedList<Float> LIZ;
    public final LinkedList<Float> LIZIZ;
    public final LinkedList<Float> LIZJ;
    public int LIZLLL;
    public final UTurnParam LJ;

    @Override // X.InterfaceC20017713Dw
    public final void reset() {
        this.LIZ.clear();
        this.LIZIZ.clear();
        this.LIZJ.clear();
    }

    public C20017613Dv(UTurnParam config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LJ = config;
        this.LIZ = new LinkedList<>();
        this.LIZIZ = new LinkedList<>();
        this.LIZJ = new LinkedList<>();
    }

    public final boolean LIZIZ(SensorEvent sensorEvent) {
        boolean z;
        int debouncePoolSize = this.LJ.getDebouncePoolSize();
        int debounce = this.LJ.getDebounce();
        boolean z2 = false;
        if (debounce > 0 && debouncePoolSize > 0) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            int i = this.LIZLLL;
            if (i == 0) {
                if (this.LIZ.size() >= debounce) {
                    if (this.LIZ.size() <= debounce) {
                        if ((f * CollectionsKt___CollectionsKt.averageOfFloat(this.LIZ)) + (f2 * CollectionsKt___CollectionsKt.averageOfFloat(this.LIZIZ)) + (f3 * CollectionsKt___CollectionsKt.averageOfFloat(this.LIZJ)) <= 0) {
                            z2 = true;
                            this.LIZ.clear();
                            this.LIZIZ.clear();
                            this.LIZJ.clear();
                            this.LIZLLL = debouncePoolSize;
                        }
                    } else {
                        int size = this.LIZ.size() - debounce;
                        if (size >= 0) {
                            int i2 = 0;
                            while (true) {
                                int i3 = i2 + debounce;
                                if ((LIZ(this.LIZ, i2, i3) * f) + (LIZ(this.LIZIZ, i2, i3) * f2) + (LIZ(this.LIZJ, i2, i3) * f3) <= 0) {
                                    z = true;
                                    break;
                                }
                                z = false;
                                if (i2 == size) {
                                    break;
                                }
                                i2++;
                            }
                            z2 = z;
                            if (z2) {
                                this.LIZ.clear();
                                this.LIZIZ.clear();
                                this.LIZJ.clear();
                                this.LIZLLL = debouncePoolSize;
                            }
                        }
                    }
                }
            } else {
                this.LIZLLL = i - 1;
            }
            this.LIZ.add(Float.valueOf(f));
            this.LIZIZ.add(Float.valueOf(f2));
            this.LIZJ.add(Float.valueOf(f3));
            while (this.LIZ.size() > debouncePoolSize) {
                this.LIZ.removeFirst();
            }
            while (this.LIZIZ.size() > debouncePoolSize) {
                this.LIZIZ.removeFirst();
            }
            while (this.LIZJ.size() > debouncePoolSize) {
                this.LIZJ.removeFirst();
            }
        }
        return z2;
    }

    public static float LIZ(LinkedList linkedList, int i, int i2) {
        float fFloatValue;
        if (i >= i2) {
            return 0.0f;
        }
        float f = 0.0f;
        for (int i3 = i; i3 < i2; i3++) {
            Float f2 = (Float) CollectionsKt___CollectionsKt.getOrNull(linkedList, i3);
            if (f2 != null) {
                fFloatValue = f2.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            f += fFloatValue;
        }
        return f / (i2 - i);
    }
}
