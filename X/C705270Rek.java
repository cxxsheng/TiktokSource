package X;

import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.context.PreviewSize;
import com.ss.android.ugc.asve.context.Translate;
import com.ss.android.vesdk.VEDisplaySettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705270Rek {
    public final PreviewSize LIZ;
    public final PreviewRatio LIZIZ;
    public final VEDisplaySettings.VEDisplayFitMode LIZJ;
    public final Translate LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C705270Rek)) {
            return false;
        }
        C705270Rek c705270Rek = (C705270Rek) obj;
        return Intrinsics.areEqual(this.LIZ, c705270Rek.LIZ) && this.LIZIZ == c705270Rek.LIZIZ && this.LIZJ == c705270Rek.LIZJ && Intrinsics.areEqual(this.LIZLLL, c705270Rek.LIZLLL) && Intrinsics.areEqual(this.LJ, c705270Rek.LJ) && Intrinsics.areEqual(this.LJFF, c705270Rek.LJFF) && Intrinsics.areEqual(this.LJI, c705270Rek.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Boolean bool = this.LJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJI;
        return iHashCode3 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoStrategy(previewSize=");
        sb.append(this.LIZ);
        sb.append(", ratio=");
        sb.append(this.LIZIZ);
        sb.append(", fitMode=");
        sb.append(this.LIZJ);
        sb.append(", translate=");
        sb.append(this.LIZLLL);
        sb.append(", enableTakePicture4VideoMode=");
        sb.append(this.LJ);
        sb.append(", enableCamera2Zsl=");
        sb.append(this.LJFF);
        sb.append(", enableZslStrategy=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C705270Rek(PreviewSize previewSize, PreviewRatio ratio, VEDisplaySettings.VEDisplayFitMode fitMode, Translate translate, Boolean bool, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        Intrinsics.checkNotNullParameter(ratio, "ratio");
        Intrinsics.checkNotNullParameter(fitMode, "fitMode");
        Intrinsics.checkNotNullParameter(translate, "translate");
        this.LIZ = previewSize;
        this.LIZIZ = ratio;
        this.LIZJ = fitMode;
        this.LIZLLL = translate;
        this.LJ = bool;
        this.LJFF = bool2;
        this.LJI = bool3;
    }
}
