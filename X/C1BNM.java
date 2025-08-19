package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonElement;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BNM, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BNM {
    public final int LIZ;
    public Context LIZIZ;
    public WeakReference<Fragment> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final JsonElement LJIIIIZZ;
    public final Integer LJIIIZ;
    public final C1BNE LJIIJ;

    public C1BNM() {
        this(0, null, null, null, null, null, null, null, null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BNM)) {
            return false;
        }
        C1BNM c1bnm = (C1BNM) obj;
        return this.LIZ == c1bnm.LIZ && Intrinsics.areEqual(this.LIZIZ, c1bnm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bnm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bnm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1bnm.LJ) && Intrinsics.areEqual(this.LJFF, c1bnm.LJFF) && Intrinsics.areEqual(this.LJI, c1bnm.LJI) && Intrinsics.areEqual(this.LJII, c1bnm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1bnm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1bnm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1bnm.LJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Context context = this.LIZIZ;
        int iHashCode = (i + (context == null ? 0 : context.hashCode())) * 31;
        WeakReference<Fragment> weakReference = this.LIZJ;
        int iHashCode2 = (iHashCode + (weakReference == null ? 0 : weakReference.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        JsonElement jsonElement = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        C1BNE c1bne = this.LJIIJ;
        return iHashCode9 + (c1bne != null ? c1bne.hashCode() : 0);
    }

    public final String toString() {
        return "TabContext(feedListType=" + this.LIZ + ", context=" + this.LIZIZ + ", fragment=" + this.LIZJ + ", tabType=" + this.LIZLLL + ", tabId=" + this.LJ + ", tabTitle=" + this.LJFF + ", enterFrom=" + this.LJI + ", enterMethod=" + this.LJII + ", extra=" + this.LJIIIIZZ + ", limitTitleModify=" + this.LJIIIZ + ", tabIconUrl=" + this.LJIIJ + ')';
    }

    public C1BNM(int i, Context context, String str, String str2, String str3, String str4, JsonElement jsonElement, Integer num, C1BNE c1bne, int i2) {
        i = (i2 & 1) != 0 ? -1 : i;
        context = (i2 & 2) != 0 ? null : context;
        str = (i2 & 8) != 0 ? null : str;
        str2 = (i2 & 16) != 0 ? null : str2;
        str3 = (i2 & 32) != 0 ? null : str3;
        str4 = (i2 & 64) != 0 ? null : str4;
        jsonElement = (i2 & 256) != 0 ? null : jsonElement;
        num = (i2 & 512) != 0 ? null : num;
        c1bne = (i2 & 1024) != 0 ? null : c1bne;
        this.LIZ = i;
        this.LIZIZ = context;
        this.LIZJ = null;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = null;
        this.LJIIIIZZ = jsonElement;
        this.LJIIIZ = num;
        this.LJIIJ = c1bne;
    }
}
