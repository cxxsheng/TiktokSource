package X;

import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315541Fdd {
    public final ModelInfo LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C2315541Fdd(ModelInfo modelInfo) {
        Intrinsics.checkNotNullParameter(modelInfo, "modelInfo");
        this.LIZ = modelInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            return Intrinsics.areEqual(this.LIZ, ((C2315541Fdd) obj).LIZ);
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.effectplatform.model.LoadedModelList.ModelInfoState");
    }
}
