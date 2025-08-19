package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1244204n7 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1244204n7) {
            return CheckNpe.checkEqual(((C1244204n7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationCreateLoraPanelActionNew:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1244204n7(Function0<Unit> clickGoToAlbum, Function0<Unit> clickGoToCamera, Function0<Unit> clickBack, Function1<? super Boolean, Unit> clickCheckAgreement) {
        Intrinsics.checkNotNullParameter(clickGoToAlbum, "clickGoToAlbum");
        Intrinsics.checkNotNullParameter(clickGoToCamera, "clickGoToCamera");
        Intrinsics.checkNotNullParameter(clickBack, "clickBack");
        Intrinsics.checkNotNullParameter(clickCheckAgreement, "clickCheckAgreement");
        this.LIZ = clickGoToAlbum;
        this.LIZIZ = clickGoToCamera;
        this.LIZJ = clickBack;
        this.LIZLLL = clickCheckAgreement;
    }
}
