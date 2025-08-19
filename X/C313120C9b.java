package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0C9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313120C9b {
    public final IRoom LIZ;
    public final IBaseUser LIZIZ;
    public int LIZJ;
    public final int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public long LJI;
    public Integer LJII;
    public boolean LJIIIIZZ = true;

    public final String LIZ() {
        IBaseUser iBaseUser = this.LIZIZ;
        if (iBaseUser != null) {
            return iBaseUser.getSecUid();
        }
        return "";
    }

    public final String LIZIZ() {
        IBaseUser iBaseUser = this.LIZIZ;
        if (iBaseUser != null) {
            return iBaseUser.getIdString();
        }
        return "";
    }

    public final String toString() {
        String idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InviteAudienceParams{, user=");
        IBaseUser iBaseUser = this.LIZIZ;
        if (iBaseUser == null) {
            idString = "null";
        } else {
            idString = iBaseUser.getIdString();
        }
        sb.append(idString);
        sb.append(", position=");
        sb.append(this.LIZLLL);
        sb.append(", teamId=");
        sb.append(this.LJ);
        sb.append(", fromList=");
        sb.append(this.LJFF);
        sb.append(", messageBoardItemId=");
        sb.append(this.LJI);
        sb.append(", inviteSource=");
        sb.append(this.LJII);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C313120C9b(IRoom iRoom, IBaseUser iBaseUser, int i) {
        this.LIZ = iRoom;
        this.LIZIZ = iBaseUser;
        this.LIZLLL = i;
    }
}
