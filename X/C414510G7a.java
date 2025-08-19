package X;

import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414510G7a {
    public final String LIZ;
    public final LiveDataWrapper<CategoryEffectModel> LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C414510G7a) {
            return CheckNpe.checkEqual(((C414510G7a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CategoryPageModel:%s,%s,%s", LIZ());
    }

    public C414510G7a(String categoryKey, LiveDataWrapper<CategoryEffectModel> model, int i) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = categoryKey;
        this.LIZIZ = model;
        this.LIZJ = i;
    }
}
