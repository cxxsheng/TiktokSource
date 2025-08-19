package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10iG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19362110iG {
    public final LifecycleOwner LIZ;
    public final C19362210iH LIZIZ;
    public C19440110uq LIZJ;
    public final Function1<? super Integer, Unit> LIZLLL;
    public final Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> LJ;
    public Function0<Unit> LJFF;
    public final C19320510bY LJI;
    public final Function0<Unit> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19362110iG)) {
            return false;
        }
        C19362110iG c19362110iG = (C19362110iG) obj;
        return Intrinsics.areEqual(this.LIZ, c19362110iG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19362110iG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19362110iG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19362110iG.LIZLLL) && Intrinsics.areEqual(this.LJ, c19362110iG.LJ) && Intrinsics.areEqual(this.LJFF, c19362110iG.LJFF) && Intrinsics.areEqual(this.LJI, c19362110iG.LJI) && Intrinsics.areEqual(this.LJII, c19362110iG.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C19362210iH c19362210iH = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c19362210iH == null ? 0 : c19362210iH.hashCode())) * 31;
        C19440110uq c19440110uq = this.LIZJ;
        int iHashCode3 = (((((((iHashCode2 + (c19440110uq == null ? 0 : c19440110uq.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        C19320510bY c19320510bY = this.LJI;
        int iHashCode4 = (iHashCode3 + (c19320510bY == null ? 0 : c19320510bY.hashCode())) * 31;
        Function0<Unit> function0 = this.LJII;
        return iHashCode4 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnackBarInfo(lifecycleOwner=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", mobParams=");
        sb.append(this.LIZJ);
        sb.append(", removeEvent=");
        sb.append(this.LIZLLL);
        sb.append(", revert=");
        sb.append(this.LJ);
        sb.append(", sendRequest=");
        sb.append(this.LJFF);
        sb.append(", revertAssistInfo=");
        sb.append(this.LJI);
        sb.append(", onHide=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19362110iG(LifecycleOwner lifecycleOwner, C19362210iH c19362210iH, C19440110uq c19440110uq, Function1 function1, Function4 function4, Function0 function0, C19320510bY c19320510bY) {
        this(lifecycleOwner, c19362210iH, c19440110uq, function1, function4, function0, c19320510bY, null);
    }

    public C19362110iG(LifecycleOwner lifecycleOwner, C19362210iH c19362210iH, C19440110uq c19440110uq, Function1<? super Integer, Unit> removeEvent, Function4<? super Integer, ? super String, Object, ? super List<String>, Unit> revert, Function0<Unit> sendRequest, C19320510bY c19320510bY, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(removeEvent, "removeEvent");
        Intrinsics.checkNotNullParameter(revert, "revert");
        Intrinsics.checkNotNullParameter(sendRequest, "sendRequest");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = c19362210iH;
        this.LIZJ = c19440110uq;
        this.LIZLLL = removeEvent;
        this.LJ = revert;
        this.LJFF = sendRequest;
        this.LJI = c19320510bY;
        this.LJII = function0;
    }
}
