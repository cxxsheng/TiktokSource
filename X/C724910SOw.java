package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C724910SOw {
    public final C723090SHw LIZ;
    public final int LIZIZ;
    public final MusicBuzModel LIZJ;
    public String LIZLLL;
    public final C725230SQc[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C724910SOw)) {
            return false;
        }
        C724910SOw c724910SOw = (C724910SOw) obj;
        return Intrinsics.areEqual(this.LIZ, c724910SOw.LIZ) && this.LIZIZ == c724910SOw.LIZIZ && Intrinsics.areEqual(this.LIZJ, c724910SOw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c724910SOw.LIZLLL) && Intrinsics.areEqual(this.LJ, c724910SOw.LJ);
    }

    public final int hashCode() {
        C723090SHw c723090SHw = this.LIZ;
        int iHashCode = (((c723090SHw == null ? 0 : c723090SHw.hashCode()) * 31) + this.LIZIZ) * 31;
        MusicBuzModel musicBuzModel = this.LIZJ;
        return ((((iHashCode + (musicBuzModel != null ? musicBuzModel.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + Arrays.hashCode(this.LJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ADVSoundEffectPanelUIState(chosenMusic=");
        sb.append(this.LIZ);
        sb.append(", panelState=");
        sb.append(this.LIZIZ);
        sb.append(", replaceMusic=");
        sb.append(this.LIZJ);
        sb.append(", lastShowCategoryId=");
        sb.append(this.LIZLLL);
        sb.append(", tabList=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C724910SOw LIZ(C724910SOw c724910SOw, int i, MusicBuzModel musicBuzModel, int i2) {
        C723090SHw c723090SHw;
        String lastShowCategoryId;
        MusicBuzModel musicBuzModel2 = musicBuzModel;
        int i3 = i;
        C725230SQc[] tabList = null;
        if ((i2 & 1) != 0) {
            c723090SHw = c724910SOw.LIZ;
        } else {
            c723090SHw = null;
        }
        if ((i2 & 2) != 0) {
            i3 = c724910SOw.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            musicBuzModel2 = c724910SOw.LIZJ;
        }
        if ((i2 & 8) != 0) {
            lastShowCategoryId = c724910SOw.LIZLLL;
        } else {
            lastShowCategoryId = null;
        }
        if ((i2 & 16) != 0) {
            tabList = c724910SOw.LJ;
        }
        c724910SOw.getClass();
        Intrinsics.checkNotNullParameter(lastShowCategoryId, "lastShowCategoryId");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        return new C724910SOw(c723090SHw, i3, musicBuzModel2, lastShowCategoryId, tabList);
    }

    public C724910SOw(C723090SHw c723090SHw, int i, MusicBuzModel musicBuzModel, String lastShowCategoryId, C725230SQc[] tabList) {
        Intrinsics.checkNotNullParameter(lastShowCategoryId, "lastShowCategoryId");
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        this.LIZ = c723090SHw;
        this.LIZIZ = i;
        this.LIZJ = musicBuzModel;
        this.LIZLLL = lastShowCategoryId;
        this.LJ = tabList;
    }
}
