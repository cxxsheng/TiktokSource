package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.redpacket.RedPacketDataSource;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17SY, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17SY {
    public final String LIZ;
    public final int LIZIZ;
    public final C21075617St LIZJ;
    public final C21075617St LIZLLL;
    public final C21075617St LJ;
    public final C21075617St LJFF;
    public final IBaseUser LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final int LJIIIZ;
    public final List<C21074517Si> LJIIJ;
    public final RedPacketDataSource LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final long LJIILJJIL;
    public final String LJIILL;
    public final Object LJIILLIIL;
    public final Map<String, Long> LJIIZILJ;
    public int LJIJ;
    public boolean LJIJI;

    public C17SY(String id, int i, C21075617St remoteCreatedAt, C21075617St waitDuration, C21075617St availableAt, C21075617St expireAt, IBaseUser sender, int i2, long j, int i3, List description, RedPacketDataSource dataSource, boolean z, String voucherActivityId, long j2, String str, Object original) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(remoteCreatedAt, "remoteCreatedAt");
        Intrinsics.checkNotNullParameter(waitDuration, "waitDuration");
        Intrinsics.checkNotNullParameter(availableAt, "availableAt");
        Intrinsics.checkNotNullParameter(expireAt, "expireAt");
        Intrinsics.checkNotNullParameter(sender, "sender");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(voucherActivityId, "voucherActivityId");
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = remoteCreatedAt;
        this.LIZLLL = waitDuration;
        this.LJ = availableAt;
        this.LJFF = expireAt;
        this.LJI = sender;
        this.LJII = i2;
        this.LJIIIIZZ = j;
        this.LJIIIZ = i3;
        this.LJIIJ = description;
        this.LJIIJJI = dataSource;
        this.LJIIL = z;
        this.LJIILIIL = voucherActivityId;
        this.LJIILJJIL = j2;
        this.LJIILL = str;
        this.LJIILLIIL = original;
        this.LJIIZILJ = new LinkedHashMap();
    }
}
