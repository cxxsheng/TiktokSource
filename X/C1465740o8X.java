package X;

import com.bytedance.android.live.broadcastgame.api.xplay.XplayGuestType;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o8X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1465740o8X {
    public final String LIZ;
    public boolean LIZIZ;
    public Map<String, String> LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public XplayGuestType LJIIIIZZ;
    public boolean LJIIIZ;
    public Long LJIIJ;

    public C1465740o8X(boolean z, boolean z2, Long l, int i) {
        String toolbarSchema;
        Map<String, String> extraToServer;
        XplayGuestType roomGuestType;
        if ((i & 1) != 0) {
            toolbarSchema = "";
        } else {
            toolbarSchema = null;
        }
        if ((i & 4) != 0) {
            extraToServer = MapsKt__MapsKt.emptyMap();
        } else {
            extraToServer = null;
        }
        String openId = (i & 8) == 0 ? null : "";
        z = (i & 64) != 0 ? false : z;
        z2 = (i & 128) != 0 ? false : z2;
        if ((i & 256) != 0) {
            roomGuestType = XplayGuestType.DEFAULT;
        } else {
            roomGuestType = null;
        }
        l = (i & 1024) != 0 ? null : l;
        Intrinsics.checkNotNullParameter(toolbarSchema, "toolbarSchema");
        Intrinsics.checkNotNullParameter(extraToServer, "extraToServer");
        Intrinsics.checkNotNullParameter(openId, "openId");
        Intrinsics.checkNotNullParameter(roomGuestType, "roomGuestType");
        this.LIZ = toolbarSchema;
        this.LIZIZ = false;
        this.LIZJ = extraToServer;
        this.LIZLLL = openId;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = roomGuestType;
        this.LJIIIZ = false;
        this.LJIIJ = l;
    }
}
