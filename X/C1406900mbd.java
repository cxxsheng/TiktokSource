package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1406900mbd {
    public final String LIZ;
    public final User LIZIZ;
    public final String LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final View LJI;
    public final Function0<Unit> LJII;
    public final boolean LJIIIIZZ;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public C1406900mbd() {
        int i = MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME;
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1406900mbd)) {
            return false;
        }
        C1406900mbd c1406900mbd = (C1406900mbd) obj;
        return Intrinsics.areEqual(this.LIZ, c1406900mbd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1406900mbd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1406900mbd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1406900mbd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1406900mbd.LJ) && Intrinsics.areEqual(this.LJFF, c1406900mbd.LJFF) && Intrinsics.areEqual(this.LJI, c1406900mbd.LJI) && Intrinsics.areEqual(this.LJII, c1406900mbd.LJII) && this.LJIIIIZZ == c1406900mbd.LJIIIIZZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        User user = this.LIZIZ;
        int iHashCode2 = (iHashCode + (user == null ? 0 : user.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        View view = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (view == null ? 0 : view.hashCode())) * 31;
        View view2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (view2 == null ? 0 : view2.hashCode())) * 31;
        View view3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (view3 == null ? 0 : view3.hashCode())) * 31;
        View view4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (view4 == null ? 0 : view4.hashCode())) * 31;
        Function0<Unit> function0 = this.LJII;
        return ((iHashCode7 + (function0 != null ? function0.hashCode() : 0)) * 31) + (this.LJIIIIZZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentNotesModel(uid=");
        sb.append(this.LIZ);
        sb.append(", user=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", avatarView=");
        sb.append(this.LIZLLL);
        sb.append(", virtualAvatarView=");
        sb.append(this.LJ);
        sb.append(", viewToAnimAvatar=");
        sb.append(this.LJFF);
        sb.append(", viewToAnimContent=");
        sb.append(this.LJI);
        sb.append(", clickCallback=");
        sb.append(this.LJII);
        sb.append(", isMessagePageActivity=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1406900mbd(String str, User user, AvatarImageView avatarImageView, RemoteImageView remoteImageView, View view, View view2, boolean z, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : user, null, (i & 8) != 0 ? null : avatarImageView, (i & 16) != 0 ? null : remoteImageView, (i & 32) != 0 ? null : view, (i & 64) != 0 ? null : view2, null, (i & 256) != 0 ? false : z);
    }

    public C1406900mbd(String str, User user, String str2, View view, View view2, View view3, View view4, Function0<Unit> function0, boolean z) {
        this.LIZ = str;
        this.LIZIZ = user;
        this.LIZJ = str2;
        this.LIZLLL = view;
        this.LJ = view2;
        this.LJFF = view3;
        this.LJI = view4;
        this.LJII = function0;
        this.LJIIIIZZ = z;
    }
}
