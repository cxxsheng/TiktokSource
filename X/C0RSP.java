package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RSP extends C0RSS {
    public final EffectCategoryModel LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0RSP) {
            return CheckNpe.checkEqual(((C0RSP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerViewActionEvent$TabChanged:%s,%s", LIZ());
    }

    public C0RSP(EffectCategoryModel tab, int i) {
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.LIZ = tab;
        this.LIZIZ = i;
    }
}
