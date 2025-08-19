package X;

import com.bytedance.android.livesdk.interact.VolumeAnimUtils;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312650C7g {
    public String LIZ;
    public long LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;

    public final void LIZIZ() {
        this.LIZ = null;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
    }

    public final void LIZJ(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        this.LIZ = interactId;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = z;
    }

    public final void LIZ(String[] strArr, int[] iArr) {
        String str = this.LIZ;
        if (str != null && strArr != null && iArr != null && strArr.length == iArr.length) {
            Integer numValueOf = Integer.valueOf(ArraysKt___ArraysKt.indexOf(strArr, str));
            if (numValueOf.intValue() != -1) {
                if (VolumeAnimUtils.getVolumeState(iArr[numValueOf.intValue()], this.LIZLLL) > 0) {
                    if (this.LIZJ > 0) {
                        this.LIZIZ += System.currentTimeMillis() - this.LIZJ;
                    }
                    this.LIZJ = System.currentTimeMillis();
                    return;
                }
                this.LIZJ = 0L;
            }
        }
    }
}
