package X;

import com.bytedance.ies.nleimage.jni.NLEImage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IG5, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IG5 extends C1IG3 {
    public final C1IGQ LIZ;

    public C1IG5(C1IGQ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = params;
    }

    @Override // X.C1IG3
    public final void LIZ(NLEImage nleImage) {
        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
        if (C1IGF.LJI(Integer.valueOf(nleImage.LIZIZ(this.LIZ.LIZ)))) {
            this.LIZ.LIZ = null;
        }
    }
}
