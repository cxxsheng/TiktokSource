package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJL, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SJL {
    public final Boolean LIZ;
    public final Pair<List<Effect>, Boolean> LIZIZ;
    public final Pair<List<EffectCategoryResponse>, List<Effect>> LIZJ;
    public final List<Effect> LIZLLL;
    public String LJ;
    public String LJFF;
    public int LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SJL)) {
            return false;
        }
        C0SJL c0sjl = (C0SJL) obj;
        return Intrinsics.areEqual(this.LIZ, c0sjl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0sjl.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0sjl.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0sjl.LIZLLL) && Intrinsics.areEqual(this.LJ, c0sjl.LJ) && Intrinsics.areEqual(this.LJFF, c0sjl.LJFF) && this.LJI == c0sjl.LJI && this.LJII == c0sjl.LJII && this.LJIIIIZZ == c0sjl.LJIIIIZZ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        return ((((((((((((((((bool == null ? 0 : bool.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAudioEffectStates(show=");
        sb.append(this.LIZ);
        sb.append(", updateData=");
        sb.append(this.LIZIZ);
        sb.append(", updateCategoryData=");
        sb.append(this.LIZJ);
        sb.append(", favoriteVoiceList=");
        sb.append(this.LIZLLL);
        sb.append(", enterTabMethod=");
        sb.append(this.LJ);
        sb.append(", tabName=");
        sb.append(this.LJFF);
        sb.append(", loadStatus=");
        sb.append(this.LJI);
        sb.append(", clickOutside=");
        sb.append(this.LJII);
        sb.append(", isUserSelectTab=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C0SJL LIZ(C0SJL c0sjl, Boolean bool, Pair pair, List list, int i, int i2) {
        Pair<List<Effect>, Boolean> updateData;
        String enterTabMethod;
        boolean z;
        boolean z2;
        int i3 = i;
        List favoriteVoiceList = list;
        Pair updateCategoryData = pair;
        Boolean bool2 = bool;
        if ((i2 & 1) != 0) {
            bool2 = c0sjl.LIZ;
        }
        String tabName = null;
        if ((i2 & 2) != 0) {
            updateData = c0sjl.LIZIZ;
        } else {
            updateData = null;
        }
        if ((i2 & 4) != 0) {
            updateCategoryData = c0sjl.LIZJ;
        }
        if ((i2 & 8) != 0) {
            favoriteVoiceList = c0sjl.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            enterTabMethod = c0sjl.LJ;
        } else {
            enterTabMethod = null;
        }
        if ((i2 & 32) != 0) {
            tabName = c0sjl.LJFF;
        }
        if ((i2 & 64) != 0) {
            i3 = c0sjl.LJI;
        }
        if ((i2 & 128) != 0) {
            z = c0sjl.LJII;
        } else {
            z = false;
        }
        if ((i2 & 256) != 0) {
            z2 = c0sjl.LJIIIIZZ;
        } else {
            z2 = false;
        }
        c0sjl.getClass();
        Intrinsics.checkNotNullParameter(updateData, "updateData");
        Intrinsics.checkNotNullParameter(updateCategoryData, "updateCategoryData");
        Intrinsics.checkNotNullParameter(favoriteVoiceList, "favoriteVoiceList");
        Intrinsics.checkNotNullParameter(enterTabMethod, "enterTabMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return new C0SJL(bool2, updateData, updateCategoryData, favoriteVoiceList, enterTabMethod, tabName, i3, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0SJL(Boolean bool, Pair<? extends List<? extends Effect>, Boolean> updateData, Pair<? extends List<? extends EffectCategoryResponse>, ? extends List<? extends Effect>> updateCategoryData, List<? extends Effect> favoriteVoiceList, String enterTabMethod, String tabName, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(updateData, "updateData");
        Intrinsics.checkNotNullParameter(updateCategoryData, "updateCategoryData");
        Intrinsics.checkNotNullParameter(favoriteVoiceList, "favoriteVoiceList");
        Intrinsics.checkNotNullParameter(enterTabMethod, "enterTabMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.LIZ = bool;
        this.LIZIZ = updateData;
        this.LIZJ = updateCategoryData;
        this.LIZLLL = favoriteVoiceList;
        this.LJ = enterTabMethod;
        this.LJFF = tabName;
        this.LJI = i;
        this.LJII = z;
        this.LJIIIIZZ = z2;
    }
}
