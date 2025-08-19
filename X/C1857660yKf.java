package X;

import android.view.View;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.FastMediaState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1857660yKf implements InterfaceC1860950yPy {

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
    public UnreadState LJI;

    @SerializedName("sticky")
    public final C1860750yPe LJII;

    @SerializedName("fastMediaState")
    public final FastMediaState LJIIIIZZ;
    public transient Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> LJIIIZ;

    @SerializedName("roleTag")
    public final String LJIIJ;

    @SerializedName("sessionTag")
    public final String LJIIJJI;

    @SerializedName("readState")
    public final C1860780yPh LJIIL;

    @SerializedName("isSessionMute")
    public final boolean LJIILIIL;
    public final transient boolean LJIILJJIL;
    public final transient boolean LJIILL;
    public final transient C1860180yOj LJIILLIIL;
    public final transient int LJIIZILJ;
    public final transient String LJIJ;
    public final transient boolean LJIJI;
    public final transient C1857720yKl LJIJJ;

    @Override // X.InterfaceC1857730yKm
    public final Function5<View, View, Integer, Integer, Map<String, String>, Unit> LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final UnreadState LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1860950yPy
    public final C1857720yKl LIZJ() {
        return this.LJIJJ;
    }

    @Override // X.InterfaceC1860950yPy
    public final C1860750yPe LJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1857730yKm
    public final String LJFF() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1860950yPy
    public final boolean LJI() {
        return this.LJIILIIL;
    }

    public final FastMediaState LJII() {
        return this.LJIIIIZZ;
    }

    public final C1860780yPh LJIIIIZZ() {
        return this.LJIIL;
    }

    public final String LJIIIZ() {
        return this.LJIIJ;
    }

    public final String LJIIJ() {
        return this.LJIIJJI;
    }

    public boolean LJIIJJI() {
        return this.LJIILJJIL;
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

    @Override // X.InterfaceC1860950yPy
    public final boolean isSelected() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC1857730yKm
    public final void LIZLLL(Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5) {
        this.LJIIIZ = function5;
    }

    public C1857660yKf(String id, int i, String title, AppImageUri appImageUri, ContentState content, String str, UnreadState unreadState, C1860750yPe stickyTopState, FastMediaState fastMediaState, Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5, String str2, String str3, C1860780yPh readState, boolean z, boolean z2, boolean z3, C1860180yOj liveStatus, int i2, String str4, boolean z4, C1857720yKl c1857720yKl) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(stickyTopState, "stickyTopState");
        Intrinsics.checkNotNullParameter(readState, "readState");
        Intrinsics.checkNotNullParameter(liveStatus, "liveStatus");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = title;
        this.LIZLLL = appImageUri;
        this.LJ = content;
        this.LJFF = str;
        this.LJI = unreadState;
        this.LJII = stickyTopState;
        this.LJIIIIZZ = fastMediaState;
        this.LJIIIZ = function5;
        this.LJIIJ = str2;
        this.LJIIJJI = str3;
        this.LJIIL = readState;
        this.LJIILIIL = z;
        this.LJIILJJIL = z2;
        this.LJIILL = z3;
        this.LJIILLIIL = liveStatus;
        this.LJIIZILJ = i2;
        this.LJIJ = str4;
        this.LJIJI = z4;
        this.LJIJJ = c1857720yKl;
    }
}
