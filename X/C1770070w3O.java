package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770070w3O {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final boolean LIZJ;
    public final C1769790w2w LIZLLL;
    public final NowCameraFacing LJ;
    public final C1769680w2l LJFF;
    public final long LJI;
    public final long LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final Function1<C1769710w2o, Unit> LJIIJJI;

    public C1770070w3O() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1770070w3O)) {
            return false;
        }
        C1770070w3O c1770070w3O = (C1770070w3O) obj;
        return Intrinsics.areEqual(this.LIZ, c1770070w3O.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1770070w3O.LIZIZ) && this.LIZJ == c1770070w3O.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1770070w3O.LIZLLL) && this.LJ == c1770070w3O.LJ && Intrinsics.areEqual(this.LJFF, c1770070w3O.LJFF) && this.LJI == c1770070w3O.LJI && this.LJII == c1770070w3O.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1770070w3O.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1770070w3O.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1770070w3O.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1770070w3O.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        int iHashCode2 = (((((((((iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJII;
        int iHashCode3 = (((((((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode()) * 31) + this.LJIIJ.hashCode()) * 31;
        Function1<C1769710w2o, Unit> function1 = this.LJIIJJI;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        return "NowCameraConfig(activityContext=" + this.LIZ + ", lifecycleOwner=" + this.LIZIZ + ", enableTitian=" + this.LIZJ + ", resolutionConfig=" + this.LIZLLL + ", defaultFacing=" + this.LJ + ", zoomFactorConfig=" + this.LJFF + ", shootFlashOnDelay=" + this.LJI + ", shootFlashDuration=" + this.LJII + ", certOpenCamera=" + this.LJIIIIZZ + ", certCloseCamera=" + this.LJIIIZ + ", certSwitchCamera=" + this.LJIIJ + ", onCameraInfoGet=" + this.LJIIJJI + ')';
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r2 != 2) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1770070w3O(android.content.Context r14, androidx.lifecycle.LifecycleOwner r15, kotlin.jvm.functions.Function1 r16, int r17) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1770070w3O.<init>(android.content.Context, androidx.lifecycle.LifecycleOwner, kotlin.jvm.functions.Function1, int):void");
    }
}
