package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSE, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSE {
    public final Function0<Unit> LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function2<C0U4F, C739430Ssk, Unit> LIZLLL;
    public final Function1<String, Unit> LJ;
    public final Function0<Unit> LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LSE) {
            return CheckNpe.checkEqual(((C0LSE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HashtagEditActions:%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LSE(Function0<Unit> cancelEdit, Function1<? super String, Unit> searchHashtag, Function0<Unit> getRecommendHashtag, Function2<? super C0U4F, ? super C739430Ssk, Unit> selectHashtag, Function1<? super String, Unit> errorRetry, Function0<Unit> hide) {
        Intrinsics.checkNotNullParameter(cancelEdit, "cancelEdit");
        Intrinsics.checkNotNullParameter(searchHashtag, "searchHashtag");
        Intrinsics.checkNotNullParameter(getRecommendHashtag, "getRecommendHashtag");
        Intrinsics.checkNotNullParameter(selectHashtag, "selectHashtag");
        Intrinsics.checkNotNullParameter(errorRetry, "errorRetry");
        Intrinsics.checkNotNullParameter(hide, "hide");
        this.LIZ = cancelEdit;
        this.LIZIZ = searchHashtag;
        this.LIZJ = getRecommendHashtag;
        this.LIZLLL = selectHashtag;
        this.LJ = errorRetry;
        this.LJFF = hide;
    }
}
