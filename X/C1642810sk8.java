package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftStrategy;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0sk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642810sk8 {
    public final long LIZ;
    public final SendGiftSource LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;
    public final SendGiftStrategy LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public final boolean LJIIL;
    public final String LJIILIIL;
    public final List<IBaseUser> LJIILJJIL;
    public final IGift LJIILL;
    public final String LJIILLIIL;
    public final JSONObject LJIIZILJ;
    public final Map<String, Boolean> LJIJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1642810sk8(long j, SendGiftSource sendGiftFrom, String toUserId, String toRoomId, int i, int i2, boolean z, SendGiftStrategy sendGiftStrategy, int i3, boolean z2, long j2, int i4, boolean z3, String extra, List<? extends IBaseUser> list, IGift iGift, String str, JSONObject jSONObject, Map<String, Boolean> map) {
        Intrinsics.checkNotNullParameter(sendGiftFrom, "sendGiftFrom");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(toRoomId, "toRoomId");
        Intrinsics.checkNotNullParameter(sendGiftStrategy, "sendGiftStrategy");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = j;
        this.LIZIZ = sendGiftFrom;
        this.LIZJ = toUserId;
        this.LIZLLL = toRoomId;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = sendGiftStrategy;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = z2;
        this.LJIIJ = j2;
        this.LJIIJJI = i4;
        this.LJIIL = z3;
        this.LJIILIIL = extra;
        this.LJIILJJIL = list;
        this.LJIILL = iGift;
        this.LJIILLIIL = str;
        this.LJIIZILJ = jSONObject;
        this.LJIJ = map;
    }
}
