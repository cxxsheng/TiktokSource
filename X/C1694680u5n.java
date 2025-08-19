package X;

import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u5n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1694680u5n {
    public AnnieXLynxView LIZ;
    public final AnnieXLynxModel LIZIZ;
    public final Uri LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1694680u5n)) {
            return false;
        }
        C1694680u5n c1694680u5n = (C1694680u5n) obj;
        return Intrinsics.areEqual(this.LIZ, c1694680u5n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1694680u5n.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1694680u5n.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1694680u5n.LIZLLL) && Intrinsics.areEqual(this.LJ, c1694680u5n.LJ);
    }

    public final int hashCode() {
        AnnieXLynxView annieXLynxView = this.LIZ;
        int iHashCode = (annieXLynxView == null ? 0 : annieXLynxView.hashCode()) * 31;
        AnnieXLynxModel annieXLynxModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (annieXLynxModel == null ? 0 : annieXLynxModel.hashCode())) * 31;
        Uri uri = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadLynxViewData(annieXLynxView=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", loadUri=");
        sb.append(this.LIZJ);
        sb.append(", clientSessionId=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1694680u5n(AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel, Uri uri, String str, String str2) {
        this.LIZ = annieXLynxView;
        this.LIZIZ = annieXLynxModel;
        this.LIZJ = uri;
        this.LIZLLL = str;
        this.LJ = str2;
    }
}
