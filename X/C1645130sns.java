package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645130sns {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final List<PluginInfo> LJ;
    public final long LJFF;
    public final String LJI;
    public final SendGiftSource LJII;
    public final IBaseUser LJIIIIZZ;
    public final List<IBaseUser> LJIIIZ;

    public C1645130sns(int i, String str, String str2, int i2, List list, long j, String cardName) {
        IBaseUser toUser = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        Intrinsics.checkNotNullParameter(cardName, "cardName");
        Intrinsics.checkNotNullParameter(toUser, "toUser");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i2;
        this.LJ = list;
        this.LJFF = j;
        this.LJI = cardName;
        this.LJII = null;
        this.LJIIIIZZ = toUser;
        this.LJIIIZ = null;
    }
}
