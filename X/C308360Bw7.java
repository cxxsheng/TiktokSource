package X;

import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bw7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308360Bw7 {
    public ILinkMicTeamFightInfo LIZ;
    public int LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C308360Bw7) {
            return CheckNpe.checkEqual(((C308360Bw7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LastTeamFightDynamicInfo:%s,%s,%s,%s", LIZ());
    }

    public C308360Bw7(ILinkMicTeamFightInfo teamFightInfo, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(teamFightInfo, "teamFightInfo");
        this.LIZ = teamFightInfo;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
