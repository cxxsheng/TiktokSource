package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.multianchor.ui.TeamPkMatchView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.174d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210116174d {
    public final IImageModel LIZ;
    public final String LIZIZ;
    public final TeamPkMatchView.Gender LIZJ;
    public final int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final int LJI;
    public final IBaseUser LJII;
    public final boolean LJIIIIZZ;

    public C210116174d(IImageModel avatar, String nickName, TeamPkMatchView.Gender gender, int i, boolean z, boolean z2, int i2, IBaseUser user, boolean z3) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(nickName, "nickName");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZ = avatar;
        this.LIZIZ = nickName;
        this.LIZJ = gender;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = i2;
        this.LJII = user;
        this.LJIIIIZZ = z3;
    }
}
