package X;

import android.view.View;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857690yKi implements InterfaceC1860950yPy {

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
    public final transient boolean LJIIJJI;
    public final transient C1857720yKl LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857690yKi)) {
            return false;
        }
        C1857690yKi c1857690yKi = (C1857690yKi) obj;
        return Intrinsics.areEqual(this.LIZ, c1857690yKi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1857690yKi.LIZIZ) && this.LIZJ == c1857690yKi.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1857690yKi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1857690yKi.LJ) && Intrinsics.areEqual(this.LJFF, c1857690yKi.LJFF) && Intrinsics.areEqual(this.LJI, c1857690yKi.LJI) && Intrinsics.areEqual(this.LJII, c1857690yKi.LJII) && this.LJIIIIZZ == c1857690yKi.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1857690yKi.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1857690yKi.LJIIJ) && this.LJIIJJI == c1857690yKi.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1857690yKi.LJIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        AppImageUri appImageUri = this.LJ;
        int iHashCode2 = (((iHashCode + (appImageUri == null ? 0 : appImageUri.hashCode())) * 31) + this.LJFF.hashCode()) * 31;
        String str = this.LJI;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = this.LJIIIZ;
        int iHashCode4 = (((((iHashCode3 + (function5 == null ? 0 : function5.hashCode())) * 31) + this.LJIIJ.hashCode()) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31;
        C1857720yKl c1857720yKl = this.LJIIL;
        return iHashCode4 + (c1857720yKl != null ? c1857720yKl.hashCode() : 0);
    }

    public final String toString() {
        return "NoticeSessionItemState(stickyTopState=" + this.LIZ + ", id=" + this.LIZIZ + ", type=" + this.LIZJ + ", title=" + this.LIZLLL + ", avatar=" + this.LJ + ", content=" + this.LJFF + ", timeDescription=" + this.LJI + ", unreadState=" + this.LJII + ", isSessionMute=" + this.LJIIIIZZ + ", click=" + this.LJIIIZ + ", labelName=" + this.LJIIJ + ", isSelected=" + this.LJIIJJI + ", selectedResInfo=" + this.LJIIL + ')';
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
        return this.LJIIL;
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

    public final String LJIIIIZZ() {
        return this.LJIIJ;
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
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC1857730yKm
    public final void LIZLLL(Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5) {
        this.LJIIIZ = function5;
    }

    public static C1857690yKi LJII(C1857690yKi c1857690yKi, UnreadState unreadState) {
        C1860750yPe stickyTopState = c1857690yKi.LIZ;
        String id = c1857690yKi.LIZIZ;
        int i = c1857690yKi.LIZJ;
        String title = c1857690yKi.LIZLLL;
        AppImageUri appImageUri = c1857690yKi.LJ;
        ContentState content = c1857690yKi.LJFF;
        String str = c1857690yKi.LJI;
        boolean z = c1857690yKi.LJIIIIZZ;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = c1857690yKi.LJIIIZ;
        String labelName = c1857690yKi.LJIIJ;
        boolean z2 = c1857690yKi.LJIIJJI;
        C1857720yKl c1857720yKl = c1857690yKi.LJIIL;
        Intrinsics.checkNotNullParameter(stickyTopState, "stickyTopState");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(unreadState, "unreadState");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        return new C1857690yKi(stickyTopState, id, i, title, appImageUri, content, str, unreadState, z, function5, labelName, z2, c1857720yKl);
    }

    public C1857690yKi(C1860750yPe stickyTopState, String id, int i, String title, AppImageUri appImageUri, ContentState content, String str, UnreadState unreadState, boolean z, Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5, String labelName, boolean z2, C1857720yKl c1857720yKl) {
        Intrinsics.checkNotNullParameter(stickyTopState, "stickyTopState");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(unreadState, "unreadState");
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        this.LIZ = stickyTopState;
        this.LIZIZ = id;
        this.LIZJ = i;
        this.LIZLLL = title;
        this.LJ = appImageUri;
        this.LJFF = content;
        this.LJI = str;
        this.LJII = unreadState;
        this.LJIIIIZZ = z;
        this.LJIIIZ = function5;
        this.LJIIJ = labelName;
        this.LJIIJJI = z2;
        this.LJIIL = c1857720yKl;
    }
}
