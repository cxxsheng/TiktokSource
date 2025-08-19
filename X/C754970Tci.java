package X;

import com.ss.android.ugc.aweme.effect.EffectPointModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754970Tci {
    public final EffectPointModel LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public C754970Tci(EffectPointModel model, int i, int i2) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model;
        this.LIZIZ = i;
        this.LIZJ = i2;
        if (model.getType() == 2) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
