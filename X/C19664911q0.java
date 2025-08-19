package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19664911q0 implements InterfaceC19626311jm {
    public final C19649911na LIZ;
    public final C197290120v LIZIZ;
    public final C19685411tJ LIZJ;
    public final C19665211q3 LIZLLL;
    public final C19656711og LJ;
    public final C1759040vlb LJFF;
    public final C19685511tK LJI;
    public final C19623911jO LJII;
    public final C962170b2K LJIIIIZZ;
    public final C19629711kK LJIIIZ;
    public final C19661111pO LJIIJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19664911q0) {
            return CheckNpe.checkEqual(((C19664911q0) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameDetailPageStyleState:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZJ());
    }

    public C19664911q0(C19649911na titleBarStyle, C197290120v orderBarStyle, C19685411tJ gameDetailStyle, C19665211q3 gameMultiTabStyle, C19656711og gameDetailTabStyle, C1759040vlb gameTabStyle, C19685511tK orderGameDetailInfoStyle, C19623911jO downloadItemStyle, C962170b2K developerStyle, C19629711kK itemLayoutStyle, C19661111pO gameDetailDialogStyle, int i) {
        itemLayoutStyle = (i & 512) != 0 ? new C19629711kK(0) : itemLayoutStyle;
        gameDetailDialogStyle = (i & 1024) != 0 ? new C19661111pO(null, 4095) : gameDetailDialogStyle;
        Intrinsics.checkNotNullParameter(titleBarStyle, "titleBarStyle");
        Intrinsics.checkNotNullParameter(orderBarStyle, "orderBarStyle");
        Intrinsics.checkNotNullParameter(gameDetailStyle, "gameDetailStyle");
        Intrinsics.checkNotNullParameter(gameMultiTabStyle, "gameMultiTabStyle");
        Intrinsics.checkNotNullParameter(gameDetailTabStyle, "gameDetailTabStyle");
        Intrinsics.checkNotNullParameter(gameTabStyle, "gameTabStyle");
        Intrinsics.checkNotNullParameter(orderGameDetailInfoStyle, "orderGameDetailInfoStyle");
        Intrinsics.checkNotNullParameter(downloadItemStyle, "downloadItemStyle");
        Intrinsics.checkNotNullParameter(developerStyle, "developerStyle");
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        Intrinsics.checkNotNullParameter(gameDetailDialogStyle, "gameDetailDialogStyle");
        this.LIZ = titleBarStyle;
        this.LIZIZ = orderBarStyle;
        this.LIZJ = gameDetailStyle;
        this.LIZLLL = gameMultiTabStyle;
        this.LJ = gameDetailTabStyle;
        this.LJFF = gameTabStyle;
        this.LJI = orderGameDetailInfoStyle;
        this.LJII = downloadItemStyle;
        this.LJIIIIZZ = developerStyle;
        this.LJIIIZ = itemLayoutStyle;
        this.LJIIJ = gameDetailDialogStyle;
    }
}
