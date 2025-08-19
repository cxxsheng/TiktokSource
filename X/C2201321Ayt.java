package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Ayt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2201321Ayt {
    public final int LIZ = R.id._0_res_0x7f0a0017;
    public final int LIZIZ = R.drawable.__res_0x7f080073;
    public final String LIZJ = "awe_media_player_service";
    public final String LIZLLL = "媒体播放服务";
    public final String LJ = "AWE_MEDIA_PLAY_SERVICE";
    public final String LJFF = "AWE_MEDIA_PLAY_SERVICE";

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2201321Ayt) {
            return CheckNpe.checkEqual(((C2201321Ayt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NotificationConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }
}
