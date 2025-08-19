package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0tHM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663410tHM implements InterfaceC1663450tHQ {
    public float LIZ;
    public float LIZIZ;
    public long LIZJ;
    public float LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1663410tHM) {
            return CheckNpe.checkEqual(((C1663410tHM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoScaleParam:%s,%s", LIZ());
    }

    public C1663410tHM() {
        this(0.0f, 0.0f);
    }

    public C1663410tHM(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = 300L;
        this.LIZLLL = TypedValue.applyDimension(1, 270, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }
}
