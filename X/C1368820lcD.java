package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1368820lcD {
    public final List<C1368830lcE> LIZ;
    public final List<Pair<EffectCategoryModel, List<C1368830lcE>>> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1368820lcD) {
            return CheckNpe.checkEqual(((C1368820lcD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FilterBoxData:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1368820lcD(List<C1368830lcE> metas, List<? extends Pair<? extends EffectCategoryModel, ? extends List<C1368830lcE>>> table) {
        Intrinsics.checkNotNullParameter(metas, "metas");
        Intrinsics.checkNotNullParameter(table, "table");
        this.LIZ = metas;
        this.LIZIZ = table;
    }
}
