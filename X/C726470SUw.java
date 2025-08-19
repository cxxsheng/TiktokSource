package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.ugc.android.editor.base.theme.resource.DownloadIconPosition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C726470SUw {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final DownloadIconPosition LJFF;
    public final int LJI;

    public C726470SUw() {
        this(0, 0, 0, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C726470SUw)) {
            return false;
        }
        C726470SUw c726470SUw = (C726470SUw) obj;
        return this.LIZ == c726470SUw.LIZ && this.LIZIZ == c726470SUw.LIZIZ && this.LIZJ == c726470SUw.LIZJ && this.LIZLLL == c726470SUw.LIZLLL && Intrinsics.areEqual(this.LJ, c726470SUw.LJ) && this.LJFF == c726470SUw.LJFF && this.LJI == c726470SUw.LJI;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return ((((i + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadIconConfig(enableDownloadIcon=");
        sb.append(this.LIZ);
        sb.append(", iconWidth=");
        sb.append(this.LIZIZ);
        sb.append(", iconHeight=");
        sb.append(this.LIZJ);
        sb.append(", iconResource=");
        sb.append(this.LIZLLL);
        sb.append(", resourceDownLoadingJson=");
        sb.append(this.LJ);
        sb.append(", downloadIconPosition=");
        sb.append(this.LJFF);
        sb.append(", margin=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C726470SUw(int i, int i2, int i3, DownloadIconPosition downloadIconPosition, int i4) {
        boolean z;
        if ((i4 & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        i = (i4 & 2) != 0 ? 12 : i;
        i2 = (i4 & 4) != 0 ? 12 : i2;
        i3 = (i4 & 8) != 0 ? R.drawable.__res_0x7f081bc7 : i3;
        downloadIconPosition = (i4 & 32) != 0 ? DownloadIconPosition.RIGHT_TOP : downloadIconPosition;
        int i5 = (i4 & 64) != 0 ? 3 : 0;
        Intrinsics.checkNotNullParameter(downloadIconPosition, "downloadIconPosition");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = null;
        this.LJFF = downloadIconPosition;
        this.LJI = i5;
    }
}
