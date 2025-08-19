package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115210f1A implements InterfaceC1115240f1D {
    public final Effect LIZ;

    @Override // X.InterfaceC1115240f1D
    public final String LIZ() {
        return this.LIZ.getUnzipPath();
    }

    public C1115210f1A(Effect original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }
}
