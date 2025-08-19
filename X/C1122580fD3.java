package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fD3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122580fD3 {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1122580fD3) {
            return CheckNpe.checkEqual(((C1122580fD3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutSameMediaReporterListeners:%s,%s,%s,%s,%s", LIZ());
    }

    public C1122580fD3(Function0<Unit> editMVTimeWindowListener, Function0<Unit> replaceMVMaterialListener, Function0<Unit> editMVPicListener, Function0<Unit> saveMVSingleMaterial, Function0<Unit> cancelMVSingleMaterial) {
        Intrinsics.checkNotNullParameter(editMVTimeWindowListener, "editMVTimeWindowListener");
        Intrinsics.checkNotNullParameter(replaceMVMaterialListener, "replaceMVMaterialListener");
        Intrinsics.checkNotNullParameter(editMVPicListener, "editMVPicListener");
        Intrinsics.checkNotNullParameter(saveMVSingleMaterial, "saveMVSingleMaterial");
        Intrinsics.checkNotNullParameter(cancelMVSingleMaterial, "cancelMVSingleMaterial");
        this.LIZ = editMVTimeWindowListener;
        this.LIZIZ = replaceMVMaterialListener;
        this.LIZJ = editMVPicListener;
        this.LIZLLL = saveMVSingleMaterial;
        this.LJ = cancelMVSingleMaterial;
    }
}
