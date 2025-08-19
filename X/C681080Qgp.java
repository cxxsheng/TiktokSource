package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.CameraState;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qgp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681080Qgp {
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Pair<Integer, Integer> LIZLLL;
    public final CameraState LJ;
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C681080Qgp)) {
            return false;
        }
        C681080Qgp c681080Qgp = (C681080Qgp) obj;
        return Intrinsics.areEqual(this.LIZ, c681080Qgp.LIZ) && this.LIZIZ == c681080Qgp.LIZIZ && this.LIZJ == c681080Qgp.LIZJ && Intrinsics.areEqual(this.LIZLLL, c681080Qgp.LIZLLL) && this.LJ == c681080Qgp.LJ && this.LJFF == c681080Qgp.LJFF;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Pair<Integer, Integer> pair = this.LIZLLL;
        return ((((iHashCode + (pair == null ? 0 : pair.hashCode())) * 31) + this.LJ.hashCode()) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCDockUISceneStates(photoPathList=");
        sb.append(this.LIZ);
        sb.append(", albumVisibility=");
        sb.append(this.LIZIZ);
        sb.append(", cameraSwitchVisibility=");
        sb.append(this.LIZJ);
        sb.append(", maskViewData=");
        sb.append(this.LIZLLL);
        sb.append(", currentCameraState=");
        sb.append(this.LJ);
        sb.append(", isFront=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C681080Qgp(List<String> photoPathList, boolean z, boolean z2, Pair<Integer, Integer> pair, CameraState currentCameraState, boolean z3) {
        Intrinsics.checkNotNullParameter(photoPathList, "photoPathList");
        Intrinsics.checkNotNullParameter(currentCameraState, "currentCameraState");
        this.LIZ = photoPathList;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = pair;
        this.LJ = currentCameraState;
        this.LJFF = z3;
    }

    public static C681080Qgp LIZ(C681080Qgp c681080Qgp, List list, boolean z, boolean z2, Pair pair, boolean z3, int i) {
        CameraState currentCameraState;
        boolean z4 = z3;
        Pair pair2 = pair;
        boolean z5 = z2;
        boolean z6 = z;
        List photoPathList = list;
        if ((i & 1) != 0) {
            photoPathList = c681080Qgp.LIZ;
        }
        if ((i & 2) != 0) {
            z6 = c681080Qgp.LIZIZ;
        }
        if ((i & 4) != 0) {
            z5 = c681080Qgp.LIZJ;
        }
        if ((i & 8) != 0) {
            pair2 = c681080Qgp.LIZLLL;
        }
        if ((i & 16) != 0) {
            currentCameraState = c681080Qgp.LJ;
        } else {
            currentCameraState = null;
        }
        if ((i & 32) != 0) {
            z4 = c681080Qgp.LJFF;
        }
        c681080Qgp.getClass();
        Intrinsics.checkNotNullParameter(photoPathList, "photoPathList");
        Intrinsics.checkNotNullParameter(currentCameraState, "currentCameraState");
        return new C681080Qgp(photoPathList, z6, z5, pair2, currentCameraState, z4);
    }
}
