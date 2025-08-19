package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698360RKt {
    public final List<C1391680mD5> LIZ;
    public final C698370RKu LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C698360RKt) {
            return CheckNpe.checkEqual(((C698360RKt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CKBeautyData:%s,%s", LIZ());
    }

    public /* synthetic */ C698360RKt(List list) {
        this(list, new C698370RKu());
    }

    public C698360RKt(List<C1391680mD5> categories, C698370RKu uiState) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        this.LIZ = categories;
        this.LIZIZ = uiState;
    }
}
