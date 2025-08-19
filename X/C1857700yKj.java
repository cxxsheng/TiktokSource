package X;

import android.view.View;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857700yKj implements InterfaceC1860950yPy {

    @SerializedName("sticky")
    public final C1860750yPe LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName("type")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("avatar")
    public final AppImageUri LJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final ContentState LJFF;

    @SerializedName("time")
    public final String LJI;

    @SerializedName("unread")
    public final UnreadState LJII;

    @SerializedName("isSessionMute")
    public final boolean LJIIIIZZ;
    public transient Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> LJIIIZ;

    @SerializedName("labelName")
    public final String LJIIJ;

    @SerializedName("readState")
    public final C1860780yPh LJIIJJI;
    public final transient boolean LJIIL;
    public final transient C1857720yKl LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857700yKj)) {
            return false;
        }
        C1857700yKj c1857700yKj = (C1857700yKj) obj;
        return Intrinsics.areEqual(this.LIZ, c1857700yKj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1857700yKj.LIZIZ) && this.LIZJ == c1857700yKj.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1857700yKj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1857700yKj.LJ) && Intrinsics.areEqual(this.LJFF, c1857700yKj.LJFF) && Intrinsics.areEqual(this.LJI, c1857700yKj.LJI) && Intrinsics.areEqual(this.LJII, c1857700yKj.LJII) && this.LJIIIIZZ == c1857700yKj.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1857700yKj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1857700yKj.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1857700yKj.LJIIJJI) && this.LJIIL == c1857700yKj.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1857700yKj.LJIILIIL);
    }

    public final int hashCode() {
        C1860750yPe c1860750yPe = this.LIZ;
        int iHashCode = (c1860750yPe == null ? 0 : c1860750yPe.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AppImageUri appImageUri = this.LJ;
        int iHashCode4 = (iHashCode3 + (appImageUri == null ? 0 : appImageUri.hashCode())) * 31;
        ContentState contentState = this.LJFF;
        int iHashCode5 = (iHashCode4 + (contentState == null ? 0 : contentState.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UnreadState unreadState = this.LJII;
        int iHashCode7 = (((iHashCode6 + (unreadState == null ? 0 : unreadState.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (function5 == null ? 0 : function5.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1860780yPh c1860780yPh = this.LJIIJJI;
        int iHashCode10 = (((iHashCode9 + (c1860780yPh == null ? 0 : c1860780yPh.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        C1857720yKl c1857720yKl = this.LJIILIIL;
        return iHashCode10 + (c1857720yKl != null ? c1857720yKl.hashCode() : 0);
    }

    public final String toString() {
        return "BusinessSessionItemState(stickyTopState=" + this.LIZ + ", id=" + this.LIZIZ + ", type=" + this.LIZJ + ", title=" + this.LIZLLL + ", avatar=" + this.LJ + ", content=" + this.LJFF + ", timeDescription=" + this.LJI + ", unreadState=" + this.LJII + ", isSessionMute=" + this.LJIIIIZZ + ", click=" + this.LJIIIZ + ", labelName=" + this.LJIIJ + ", readState=" + this.LJIIJJI + ", isSelected=" + this.LJIIL + ", selectedResInfo=" + this.LJIILIIL + ')';
    }

    @Override // X.InterfaceC1857730yKm
    public final Function5<View, View, Integer, Integer, Map<String, String>, Unit> LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final UnreadState LIZIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1860950yPy
    public final C1857720yKl LIZJ() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC1860950yPy
    public final C1860750yPe LJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String LJFF() {
        return this.LJI;
    }

    @Override // X.InterfaceC1860950yPy
    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJIIJ;
    }

    public final C1860780yPh LJIIIIZZ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1857730yKm
    public final AppImageUri getAvatar() {
        return this.LJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final ContentState getContent() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1857730yKm
    public final int getType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1860950yPy
    public final boolean isSelected() {
        return this.LJIIL;
    }

    public C1857700yKj() {
        this(new C1860750yPe(false, false, null, null), "", 0, "", null, new ContentState("", CollectionsKt__CollectionsKt.emptyList()), null, new UnreadState(0, UnreadState.UnreadStyle.Number, 0, 0), false, null, "", null, false, null);
    }

    @Override // X.InterfaceC1857730yKm
    public final void LIZLLL(Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5) {
        this.LJIIIZ = function5;
    }

    public C1857700yKj(C1860750yPe c1860750yPe, String str, int i, String str2, AppImageUri appImageUri, ContentState contentState, String str3, UnreadState unreadState, boolean z, Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5, String str4, C1860780yPh c1860780yPh, boolean z2, C1857720yKl c1857720yKl) {
        this.LIZ = c1860750yPe;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = appImageUri;
        this.LJFF = contentState;
        this.LJI = str3;
        this.LJII = unreadState;
        this.LJIIIIZZ = z;
        this.LJIIIZ = function5;
        this.LJIIJ = str4;
        this.LJIIJJI = c1860780yPh;
        this.LJIIL = z2;
        this.LJIILIIL = c1857720yKl;
    }
}
