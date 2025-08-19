package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04J0, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04J0 {
    public final Boolean LIZ;
    public final View LIZIZ;
    public final Boolean LIZJ;
    public final Integer LIZLLL;
    public final Boolean LJ;
    public final Bundle LJFF;
    public final C1119504Ji LJI;
    public final C04JB LJII;
    public final Configuration LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C04J0() {
        this(null, 0 == true ? 1 : 0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04J0)) {
            return false;
        }
        C04J0 c04j0 = (C04J0) obj;
        return Intrinsics.areEqual(this.LIZ, c04j0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04j0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c04j0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c04j0.LIZLLL) && Intrinsics.areEqual(this.LJ, c04j0.LJ) && Intrinsics.areEqual(this.LJFF, c04j0.LJFF) && Intrinsics.areEqual(this.LJI, c04j0.LJI) && Intrinsics.areEqual(this.LJII, c04j0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c04j0.LJIIIIZZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Bundle bundle = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        C1119504Ji c1119504Ji = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1119504Ji == null ? 0 : c1119504Ji.hashCode())) * 31;
        C04JB c04jb = this.LJII;
        int iHashCode8 = (iHashCode7 + (c04jb == null ? 0 : c04jb.hashCode())) * 31;
        Configuration configuration = this.LJIIIIZZ;
        return iHashCode8 + (configuration != null ? configuration.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnContainerChangerData(isContainerResumed=");
        sb.append(this.LIZ);
        sb.append(", rootView=");
        sb.append(this.LIZIZ);
        sb.append(", isNeedDestroyStopRoom=");
        sb.append(this.LIZJ);
        sb.append(", state=");
        sb.append(this.LIZLLL);
        sb.append(", isVisibleToUser=");
        sb.append(this.LJ);
        sb.append(", outState=");
        sb.append(this.LJFF);
        sb.append(", picData=");
        sb.append(this.LJI);
        sb.append(", configurationChangedData=");
        sb.append(this.LJII);
        sb.append(", newConfig=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C04J0(Integer num, Boolean bool, int i) {
        Boolean bool2;
        Boolean bool3;
        Boolean bool4 = bool;
        Integer num2 = num;
        if ((i & 1) != 0) {
            bool2 = Boolean.FALSE;
        } else {
            bool2 = null;
        }
        if ((i & 4) != 0) {
            bool3 = Boolean.FALSE;
        } else {
            bool3 = null;
        }
        this(bool2, null, bool3, (i & 8) != 0 ? null : num2, (i & 16) != 0 ? null : bool4, null, null, null, null);
    }

    public C04J0(Boolean bool, View view, Boolean bool2, Integer num, Boolean bool3, Bundle bundle, C1119504Ji c1119504Ji, C04JB c04jb, Configuration configuration) {
        this.LIZ = bool;
        this.LIZIZ = view;
        this.LIZJ = bool2;
        this.LIZLLL = num;
        this.LJ = bool3;
        this.LJFF = bundle;
        this.LJI = c1119504Ji;
        this.LJII = c04jb;
        this.LJIIIIZZ = configuration;
    }
}
