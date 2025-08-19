package X;

import android.view.View;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1860790yPi implements InterfaceC1857730yKm {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public C1860780yPh LIZLLL;
    public final int LJ;
    public final String LJFF;
    public final C1859540yNh LJI;
    public final AppImageUri LJII;
    public final UnreadState LJIIIIZZ;
    public boolean LJIIIZ;
    public final long LJIIJ;
    public final boolean LJIIJJI;
    public final String LJIIL;
    public final Map<String, String> LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final int LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final Integer LJIJI;
    public Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1860790yPi)) {
            return false;
        }
        C1860790yPi c1860790yPi = (C1860790yPi) obj;
        return Intrinsics.areEqual(this.LIZ, c1860790yPi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1860790yPi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1860790yPi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1860790yPi.LIZLLL) && this.LJ == c1860790yPi.LJ && Intrinsics.areEqual(this.LJFF, c1860790yPi.LJFF) && Intrinsics.areEqual(this.LJI, c1860790yPi.LJI) && Intrinsics.areEqual(this.LJII, c1860790yPi.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1860790yPi.LJIIIIZZ) && this.LJIIIZ == c1860790yPi.LJIIIZ && this.LJIIJ == c1860790yPi.LJIIJ && this.LJIIJJI == c1860790yPi.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1860790yPi.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1860790yPi.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1860790yPi.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1860790yPi.LJIILL) && this.LJIILLIIL == c1860790yPi.LJIILLIIL && this.LJIIZILJ == c1860790yPi.LJIIZILJ && this.LJIJ == c1860790yPi.LJIJ && Intrinsics.areEqual(this.LJIJI, c1860790yPi.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1860790yPi.LJIJJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1860780yPh c1860780yPh = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (c1860780yPh == null ? 0 : c1860780yPh.hashCode())) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1859540yNh c1859540yNh = this.LJI;
        int iHashCode6 = (iHashCode5 + (c1859540yNh == null ? 0 : c1859540yNh.hashCode())) * 31;
        AppImageUri appImageUri = this.LJII;
        int iHashCode7 = (iHashCode6 + (appImageUri == null ? 0 : appImageUri.hashCode())) * 31;
        UnreadState unreadState = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (unreadState == null ? 0 : unreadState.hashCode())) * 31;
        int i = this.LJIIIZ ? 1231 : 1237;
        long j = this.LJIIJ;
        int i2 = (((((iHashCode8 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        String str4 = this.LJIIL;
        int iHashCode9 = (((i2 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31;
        String str5 = this.LJIILJJIL;
        int iHashCode10 = (iHashCode9 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILL;
        int iHashCode11 = (((((((iHashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIILLIIL) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31;
        Integer num = this.LJIJI;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = this.LJIJJ;
        return iHashCode12 + (function5 != null ? function5.hashCode() : 0);
    }

    public final String toString() {
        return "GlobalPlaneSessionItemState(id=" + this.LIZ + ", uid=" + this.LIZIZ + ", secUid=" + this.LIZJ + ", readState=" + this.LIZLLL + ", type=" + this.LJ + ", title=" + this.LJFF + ", content=" + this.LJI + ", avatar=" + this.LJII + ", unreadState=" + this.LJIIIIZZ + ", onLineState=" + this.LJIIIZ + ", sortOrder=" + this.LJIIJ + ", isMute=" + this.LJIIJJI + ", timeDescription=" + this.LJIIL + ", mobParams=" + this.LJIILIIL + ", sessionTag=" + this.LJIILJJIL + ", roleTag=" + this.LJIILL + ", roleTagStyle=" + this.LJIILLIIL + ", showBlueVTag=" + this.LJIIZILJ + ", showYellowVTag=" + this.LJIJ + ", userVerifyIconResId=" + this.LJIJI + ", click=" + this.LJIJJ + ')';
    }

    @Override // X.InterfaceC1857730yKm
    public final Function5<View, View, Integer, Integer, Map<String, String>, Unit> LIZ() {
        return this.LJIJJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final UnreadState LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String LJFF() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC1857730yKm
    public final AppImageUri getAvatar() {
        return this.LJII;
    }

    @Override // X.InterfaceC1857730yKm
    public final ContentState getContent() {
        return this.LJI;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getTitle() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1857730yKm
    public final int getType() {
        return this.LJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final void LIZLLL(Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5) {
        this.LJIJJ = function5;
    }

    public C1860790yPi(String id, String str, String str2, C1860780yPh c1860780yPh, int i, String str3, C1859540yNh c1859540yNh, AppImageUri appImageUri, UnreadState unreadState, long j, boolean z, String str4, Map mobParams, String str5, String str6, int i2, boolean z2, boolean z3, Integer num, Function5 function5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = id;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c1860780yPh;
        this.LJ = i;
        this.LJFF = str3;
        this.LJI = c1859540yNh;
        this.LJII = appImageUri;
        this.LJIIIIZZ = unreadState;
        this.LJIIIZ = false;
        this.LJIIJ = j;
        this.LJIIJJI = z;
        this.LJIIL = str4;
        this.LJIILIIL = mobParams;
        this.LJIILJJIL = str5;
        this.LJIILL = str6;
        this.LJIILLIIL = i2;
        this.LJIIZILJ = z2;
        this.LJIJ = z3;
        this.LJIJI = num;
        this.LJIJJ = function5;
    }
}
