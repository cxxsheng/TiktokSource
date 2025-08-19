package X;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0loM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376350loM extends AbstractC420440GTv {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Size LJ;
    public final C1376100lnx LJFF;
    public final boolean LJI;
    public final String LJII;

    public C1376350loM() {
        this(0, 0, 0, null, null, false, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376350loM)) {
            return false;
        }
        C1376350loM c1376350loM = (C1376350loM) obj;
        return this.LIZ == c1376350loM.LIZ && this.LIZIZ == c1376350loM.LIZIZ && this.LIZJ == c1376350loM.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1376350loM.LIZLLL) && Intrinsics.areEqual(this.LJ, c1376350loM.LJ) && Intrinsics.areEqual(this.LJFF, c1376350loM.LJFF) && this.LJI == c1376350loM.LJI && Intrinsics.areEqual(this.LJII, c1376350loM.LJII);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return ((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcTaskEraseModel(dilateSize=");
        sb.append(this.LIZ);
        sb.append(", reqMaxWidth=");
        sb.append(this.LIZIZ);
        sb.append(", reqMaxHeight=");
        sb.append(this.LIZJ);
        sb.append(", quality=");
        sb.append(this.LIZLLL);
        sb.append(", outputSize=");
        sb.append(this.LJ);
        sb.append(", maskPaths=");
        sb.append(this.LJFF);
        sb.append(", uploadMaskInBinary=");
        sb.append(this.LJI);
        sb.append(", reqParamsJson=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1376350loM(int i, int i2, int i3, String str, Size outputSize, boolean z, String reqParamsJson, int i4) {
        i = (i4 & 1) != 0 ? 3 : i;
        i2 = (i4 & 2) != 0 ? CameraPositionConfigMaxFrameSize.DEFAULT : i2;
        i3 = (i4 & 4) != 0 ? CameraPositionConfigMaxFrameSize.DEFAULT : i3;
        str = (i4 & 8) != 0 ? null : str;
        outputSize = (i4 & 16) != 0 ? new Size(0, 0) : outputSize;
        C1376100lnx maskPaths = (i4 & 32) != 0 ? new C1376100lnx(0) : null;
        z = (i4 & 64) != 0 ? true : z;
        reqParamsJson = (i4 & 128) != 0 ? "" : reqParamsJson;
        Intrinsics.checkNotNullParameter(outputSize, "outputSize");
        Intrinsics.checkNotNullParameter(maskPaths, "maskPaths");
        Intrinsics.checkNotNullParameter(reqParamsJson, "reqParamsJson");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = str;
        this.LJ = outputSize;
        this.LJFF = maskPaths;
        this.LJI = z;
        this.LJII = reqParamsJson;
    }
}
