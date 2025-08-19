package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0POv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648460POv {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C648460POv) {
            return CheckNpe.checkEqual(((C648460POv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TuningPanelParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C648460POv() {
        this("", "", "", "0", "0", "0", "0", "0", "0", "0");
    }

    public C648460POv(String tabName, String totalTime, String currentTime, String originalSongChecked, String headphoneMonitorChecked, String isSupportEarMonitor, String showNetworkImprovement, String showOppoHeadphoneGuide, String networkImprovementChecked, String showPlaybackControls) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(totalTime, "totalTime");
        Intrinsics.checkNotNullParameter(currentTime, "currentTime");
        Intrinsics.checkNotNullParameter(originalSongChecked, "originalSongChecked");
        Intrinsics.checkNotNullParameter(headphoneMonitorChecked, "headphoneMonitorChecked");
        Intrinsics.checkNotNullParameter(isSupportEarMonitor, "isSupportEarMonitor");
        Intrinsics.checkNotNullParameter(showNetworkImprovement, "showNetworkImprovement");
        Intrinsics.checkNotNullParameter(showOppoHeadphoneGuide, "showOppoHeadphoneGuide");
        Intrinsics.checkNotNullParameter(networkImprovementChecked, "networkImprovementChecked");
        Intrinsics.checkNotNullParameter(showPlaybackControls, "showPlaybackControls");
        this.LIZ = tabName;
        this.LIZIZ = totalTime;
        this.LIZJ = currentTime;
        this.LIZLLL = originalSongChecked;
        this.LJ = headphoneMonitorChecked;
        this.LJFF = isSupportEarMonitor;
        this.LJI = showNetworkImprovement;
        this.LJII = showOppoHeadphoneGuide;
        this.LJIIIIZZ = networkImprovementChecked;
        this.LJIIIZ = showPlaybackControls;
    }
}
