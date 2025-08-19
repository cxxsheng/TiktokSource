package X;

import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15NZ implements InterfaceC20551115Na {
    public final int LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final Drawable LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final List<String> LJIIJ;
    public final Map<String, String> LJIIJJI;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C15NZ() {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        Object[] objArr5 = 0 == true ? 1 : 0;
        this(0, (String) null, (boolean) objArr, (int) objArr2, (String) (0 == true ? 1 : 0), (int) objArr3, (String) (0 == true ? 1 : 0), (Drawable) (0 == true ? 1 : 0), (boolean) objArr4, (boolean) objArr5, (List) (0 == true ? 1 : 0), 4095);
    }

    public static C15NZ LIZ(int i, String level, boolean z, int i2, String str, int i3, String iconUrl, Drawable drawable, boolean z2, boolean z3, List list, Map streakMobParams) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(streakMobParams, "streakMobParams");
        return new C15NZ(i, level, z, i2, str, i3, iconUrl, drawable, z2, z3, (List<String>) list, (Map<String, String>) streakMobParams);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15NZ)) {
            return false;
        }
        C15NZ c15nz = (C15NZ) obj;
        return this.LIZ == c15nz.LIZ && Intrinsics.areEqual(this.LIZIZ, c15nz.LIZIZ) && this.LIZJ == c15nz.LIZJ && this.LIZLLL == c15nz.LIZLLL && Intrinsics.areEqual(this.LJ, c15nz.LJ) && this.LJFF == c15nz.LJFF && Intrinsics.areEqual(this.LJI, c15nz.LJI) && Intrinsics.areEqual(this.LJII, c15nz.LJII) && this.LJIIIIZZ == c15nz.LJIIIIZZ && this.LJIIIZ == c15nz.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c15nz.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c15nz.LJIIJJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF) * 31) + this.LJI.hashCode()) * 31;
        Drawable drawable = this.LJII;
        int iHashCode3 = (((((iHashCode2 + (drawable == null ? 0 : drawable.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        List<String> list = this.LJIIJ;
        return ((iHashCode3 + (list != null ? list.hashCode() : 0)) * 31) + this.LJIIJJI.hashCode();
    }

    public final String toString() {
        return "StreakLabelUIState(streakState=" + this.LIZ + ", level=" + this.LIZIZ + ", visible=" + this.LIZJ + ", chatDays=" + this.LIZLLL + ", streakText=" + this.LJ + ", textColor=" + this.LJFF + ", iconUrl=" + this.LJI + ", iconPetDrawable=" + this.LJII + ", imageAnimation=" + this.LJIIIIZZ + ", textAnimation=" + this.LJIIIZ + ", textStyle=" + this.LJIIJ + ", streakMobParams=" + this.LJIIJJI + ')';
    }

    public C15NZ(int i, String level, boolean z, int i2, String str, int i3, String iconUrl, Drawable drawable, boolean z2, boolean z3, List<String> list, Map<String, String> streakMobParams) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(streakMobParams, "streakMobParams");
        this.LIZ = i;
        this.LIZIZ = level;
        this.LIZJ = z;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = i3;
        this.LJI = iconUrl;
        this.LJII = drawable;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = list;
        this.LJIIJJI = streakMobParams;
    }

    public /* synthetic */ C15NZ(int i, String str, boolean z, int i2, String str2, int i3, String str3, Drawable drawable, boolean z2, boolean z3, List list, int i4) {
        this((i4 & 1) != 0 ? StreakState.LIGHT_DOWN.getState() : i, (i4 & 2) != 0 ? StreakLevel.LEVEL_NO_LEVEL.getLevel() : str, (i4 & 4) != 0 ? true : z, (i4 & 8) != 0 ? 0 : i2, (i4 & 16) != 0 ? null : str2, (i4 & 32) != 0 ? -1 : i3, (i4 & 64) != 0 ? "" : str3, (i4 & 128) != 0 ? null : drawable, (i4 & 256) != 0 ? false : z2, (i4 & 512) != 0 ? false : z3, (List<String>) ((i4 & 1024) != 0 ? null : list), (Map<String, String>) ((i4 & 2048) != 0 ? MapsKt__MapsKt.emptyMap() : null));
    }
}
