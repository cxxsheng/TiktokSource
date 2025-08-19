package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0POg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648310POg {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final ViewGroup LJI;
    public final ViewGroup LJII;
    public final ViewGroup LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C648310POg)) {
            return false;
        }
        C648310POg c648310POg = (C648310POg) obj;
        return Intrinsics.areEqual(this.LIZ, c648310POg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c648310POg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c648310POg.LIZJ) && this.LIZLLL == c648310POg.LIZLLL && this.LJ == c648310POg.LJ && Intrinsics.areEqual(this.LJFF, c648310POg.LJFF) && Intrinsics.areEqual(this.LJI, c648310POg.LJI) && Intrinsics.areEqual(this.LJII, c648310POg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c648310POg.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ViewGroup viewGroup = this.LJI;
        int iHashCode3 = (iHashCode2 + (viewGroup == null ? 0 : viewGroup.hashCode())) * 31;
        ViewGroup viewGroup2 = this.LJII;
        int iHashCode4 = (iHashCode3 + (viewGroup2 == null ? 0 : viewGroup2.hashCode())) * 31;
        ViewGroup viewGroup3 = this.LJIIIIZZ;
        return iHashCode4 + (viewGroup3 != null ? viewGroup3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChorusStageLynxViewLoadParams(context=");
        sb.append(this.LIZ);
        sb.append(", roomId=");
        sb.append(this.LIZIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZJ);
        sb.append(", isFeed=");
        sb.append(this.LIZLLL);
        sb.append(", isVideoChorus=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", rootContainer=");
        sb.append(this.LJI);
        sb.append(", lyricContainer=");
        sb.append(this.LJII);
        sb.append(", lynxContainer=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C648310POg(Context context, String roomId, String anchorId, boolean z, boolean z2, String str, ViewGroup viewGroup, ViewGroup viewGroup2, ViewGroup viewGroup3) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        this.LIZ = context;
        this.LIZIZ = roomId;
        this.LIZJ = anchorId;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = str;
        this.LJI = viewGroup;
        this.LJII = viewGroup2;
        this.LJIIIIZZ = viewGroup3;
    }
}
