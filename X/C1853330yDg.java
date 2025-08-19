package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853330yDg {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final AppImageUri LJFF;
    public final int LJI;
    public boolean LJII;
    public final long LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853330yDg)) {
            return false;
        }
        C1853330yDg c1853330yDg = (C1853330yDg) obj;
        return Intrinsics.areEqual(this.LIZ, c1853330yDg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1853330yDg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1853330yDg.LIZJ) && this.LIZLLL == c1853330yDg.LIZLLL && Intrinsics.areEqual(this.LJ, c1853330yDg.LJ) && Intrinsics.areEqual(this.LJFF, c1853330yDg.LJFF) && this.LJI == c1853330yDg.LJI && this.LJII == c1853330yDg.LJII && this.LJIIIIZZ == c1853330yDg.LJIIIIZZ && this.LJIIIZ == c1853330yDg.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1853330yDg.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        AppImageUri appImageUri = this.LJFF;
        int iHashCode5 = (((iHashCode4 + (appImageUri == null ? 0 : appImageUri.hashCode())) * 31) + this.LJI) * 31;
        int i = this.LJII ? 1231 : 1237;
        long j = this.LJIIIIZZ;
        int i2 = (((((iHashCode5 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = this.LJIIJ;
        return i2 + (function5 != null ? function5.hashCode() : 0);
    }

    public final String toString() {
        return "FriendTabTopData(id=" + this.LIZ + ", uid=" + this.LIZIZ + ", secUid=" + this.LIZJ + ", type=" + this.LIZLLL + ", name=" + this.LJ + ", avatar=" + this.LJFF + ", unreadCount=" + this.LJI + ", onLineState=" + this.LJII + ", sortOrder=" + this.LJIIIIZZ + ", isMute=" + this.LJIIIZ + ", click=" + this.LJIIJ + ')';
    }

    public C1853330yDg(String id, String str, String str2, String str3, AppImageUri appImageUri, boolean z, Function5 function5) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = 0;
        this.LJ = str3;
        this.LJFF = appImageUri;
        this.LJI = 0;
        this.LJII = z;
        this.LJIIIIZZ = 0L;
        this.LJIIIZ = false;
        this.LJIIJ = function5;
    }
}
