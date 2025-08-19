package X;

import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11pm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19663511pm implements InterfaceC19626311jm {
    public static final int LJIIIIZZ = GameStageType.RESERVATION.getType();
    public static final int LJIIIZ = GameStageType.DOWNLOAD.getType();
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Float LIZLLL;
    public final C19664311pu LJ;
    public final int LJFF;
    public final int LJI;
    public final boolean LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public C19663511pm() {
        int i = 0;
        this(null, i, i, i, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19663511pm)) {
            return false;
        }
        C19663511pm c19663511pm = (C19663511pm) obj;
        return Intrinsics.areEqual(this.LIZ, c19663511pm.LIZ) && this.LIZIZ == c19663511pm.LIZIZ && this.LIZJ == c19663511pm.LIZJ && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c19663511pm.LIZLLL) && Intrinsics.areEqual(this.LJ, c19663511pm.LJ) && this.LJFF == c19663511pm.LJFF && this.LJI == c19663511pm.LJI && this.LJII == c19663511pm.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Float f = this.LIZLLL;
        return ((((((((iHashCode + (f == null ? 0 : f.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31) + this.LJI) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudienceGameAppearance(currentTab=");
        sb.append(this.LIZ);
        sb.append(", gameStage=");
        sb.append(this.LIZIZ);
        sb.append(", dialogState=");
        sb.append(this.LIZJ);
        sb.append(", dialogSlideOffset=");
        sb.append(this.LIZLLL);
        sb.append(", outerRVScrollData=");
        sb.append(this.LJ);
        sb.append(", screenOrientation=");
        sb.append(this.LJFF);
        sb.append(", bottomBar=");
        sb.append(this.LJI);
        sb.append(", showBottomBar=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19663511pm(String str, int i, int i2, int i3, int i4) {
        C19664311pu c19664311pu;
        int i5;
        boolean z;
        int i6 = i3;
        int i7 = i2;
        int i8 = i;
        String str2 = (i4 & 1) != 0 ? "tab_game_detail" : str;
        i8 = (i4 & 2) != 0 ? LJIIIZ : i8;
        i7 = (i4 & 4) != 0 ? 1 : i7;
        if ((i4 & 16) != 0) {
            c19664311pu = new C19664311pu(0);
        } else {
            c19664311pu = null;
        }
        i6 = (i4 & 32) != 0 ? 1 : i6;
        if ((i4 & 64) != 0) {
            i5 = 1;
        } else {
            i5 = 0;
        }
        if ((i4 & 128) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(str2, i8, i7, null, c19664311pu, i6, i5, z);
    }

    public C19663511pm(String currentTab, int i, int i2, Float f, C19664311pu outerRVScrollData, int i3, int i4, boolean z) {
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        Intrinsics.checkNotNullParameter(outerRVScrollData, "outerRVScrollData");
        this.LIZ = currentTab;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = outerRVScrollData;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = z;
    }

    public static C19663511pm LIZJ(C19663511pm c19663511pm, String str, int i, Float f, C19664311pu c19664311pu, int i2, boolean z, int i3) {
        int i4;
        int i5;
        boolean z2 = z;
        int i6 = i2;
        C19664311pu outerRVScrollData = c19664311pu;
        Float f2 = f;
        int i7 = i;
        String currentTab = str;
        if ((i3 & 1) != 0) {
            currentTab = c19663511pm.LIZ;
        }
        if ((i3 & 2) != 0) {
            i4 = c19663511pm.LIZIZ;
        } else {
            i4 = 0;
        }
        if ((i3 & 4) != 0) {
            i7 = c19663511pm.LIZJ;
        }
        if ((i3 & 8) != 0) {
            f2 = c19663511pm.LIZLLL;
        }
        if ((i3 & 16) != 0) {
            outerRVScrollData = c19663511pm.LJ;
        }
        if ((i3 & 32) != 0) {
            i5 = c19663511pm.LJFF;
        } else {
            i5 = 0;
        }
        if ((i3 & 64) != 0) {
            i6 = c19663511pm.LJI;
        }
        if ((i3 & 128) != 0) {
            z2 = c19663511pm.LJII;
        }
        c19663511pm.getClass();
        Intrinsics.checkNotNullParameter(currentTab, "currentTab");
        Intrinsics.checkNotNullParameter(outerRVScrollData, "outerRVScrollData");
        return new C19663511pm(currentTab, i4, i7, f2, outerRVScrollData, i5, i6, z2);
    }
}
