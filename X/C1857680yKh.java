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

/* renamed from: X.0yKh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857680yKh implements InterfaceC1857730yKm {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("avatar")
    public final AppImageUri LIZLLL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final ContentState LJ;

    @SerializedName("time")
    public final String LJFF;

    @SerializedName("unread")
    public final UnreadState LJI;
    public transient Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> LJII;
    public final transient boolean LJIIIIZZ;
    public final transient C1857720yKl LJIIIZ;

    @SerializedName("sticky")
    public final C1860750yPe LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857680yKh)) {
            return false;
        }
        C1857680yKh c1857680yKh = (C1857680yKh) obj;
        return Intrinsics.areEqual(this.LIZ, c1857680yKh.LIZ) && this.LIZIZ == c1857680yKh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1857680yKh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1857680yKh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1857680yKh.LJ) && Intrinsics.areEqual(this.LJFF, c1857680yKh.LJFF) && Intrinsics.areEqual(this.LJI, c1857680yKh.LJI) && Intrinsics.areEqual(this.LJII, c1857680yKh.LJII) && this.LJIIIIZZ == c1857680yKh.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c1857680yKh.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1857680yKh.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        AppImageUri appImageUri = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (appImageUri == null ? 0 : appImageUri.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = this.LJII;
        int iHashCode4 = (((iHashCode3 + (function5 == null ? 0 : function5.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31;
        C1857720yKl c1857720yKl = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (c1857720yKl == null ? 0 : c1857720yKl.hashCode())) * 31;
        C1860750yPe c1860750yPe = this.LJIIJ;
        return iHashCode5 + (c1860750yPe != null ? c1860750yPe.hashCode() : 0);
    }

    public final String toString() {
        return "SimpleSessionItemState(id=" + this.LIZ + ", type=" + this.LIZIZ + ", title=" + this.LIZJ + ", avatar=" + this.LIZLLL + ", content=" + this.LJ + ", timeDescription=" + this.LJFF + ", unreadState=" + this.LJI + ", click=" + this.LJII + ", isSelected=" + this.LJIIIIZZ + ", selectedResInfo=" + this.LJIIIZ + ", stickyTopState=" + this.LJIIJ + ')';
    }

    @Override // X.InterfaceC1857730yKm
    public final Function5<View, View, Integer, Integer, Map<String, String>, Unit> LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1857730yKm
    public final UnreadState LIZIZ() {
        return this.LJI;
    }

    public final C1860750yPe LJ() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String LJFF() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1857730yKm
    public final AppImageUri getAvatar() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1857730yKm
    public final ContentState getContent() {
        return this.LJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getTitle() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final int getType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final void LIZLLL(Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5) {
        this.LJII = function5;
    }

    public static C1857680yKh LJII(C1857680yKh c1857680yKh, UnreadState unreadState) {
        String id = c1857680yKh.LIZ;
        int i = c1857680yKh.LIZIZ;
        String title = c1857680yKh.LIZJ;
        AppImageUri appImageUri = c1857680yKh.LIZLLL;
        ContentState content = c1857680yKh.LJ;
        String str = c1857680yKh.LJFF;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = c1857680yKh.LJII;
        boolean z = c1857680yKh.LJIIIIZZ;
        C1857720yKl c1857720yKl = c1857680yKh.LJIIIZ;
        C1860750yPe c1860750yPe = c1857680yKh.LJIIJ;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(unreadState, "unreadState");
        return new C1857680yKh(id, i, title, appImageUri, content, str, unreadState, function5, z, c1857720yKl, c1860750yPe);
    }

    public C1857680yKh(String id, int i, String title, AppImageUri appImageUri, ContentState content, String str, UnreadState unreadState, Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5, boolean z, C1857720yKl c1857720yKl, C1860750yPe c1860750yPe) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(unreadState, "unreadState");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = title;
        this.LIZLLL = appImageUri;
        this.LJ = content;
        this.LJFF = str;
        this.LJI = unreadState;
        this.LJII = function5;
        this.LJIIIIZZ = z;
        this.LJIIIZ = c1857720yKl;
        this.LJIIJ = c1860750yPe;
    }
}
