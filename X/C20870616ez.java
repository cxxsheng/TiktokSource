package X;

import com.bytedance.android.livesdk.link.model.ILinkMicBattleSetting;
import com.bytedance.android.livesdk.link.model.IRoomLinkInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20870616ez {
    public final String LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final IRoomLinkInfo LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20870616ez)) {
            return false;
        }
        C20870616ez c20870616ez = (C20870616ez) obj;
        return Intrinsics.areEqual(this.LIZ, c20870616ez.LIZ) && this.LIZIZ == c20870616ez.LIZIZ && this.LIZJ == c20870616ez.LIZJ && this.LIZLLL == c20870616ez.LIZLLL && Intrinsics.areEqual(this.LJ, c20870616ez.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        return (((((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        String strLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PKInfo{guestUserID=");
        sb.append(this.LIZ);
        sb.append(", channelId=");
        sb.append(this.LIZIZ);
        sb.append(", dimension=");
        sb.append(this.LIZJ);
        sb.append(", layout=");
        sb.append(this.LIZLLL);
        sb.append(", battleSetting=");
        ILinkMicBattleSetting battleSetting = this.LJ.getBattleSetting();
        if (battleSetting != null) {
            strLIZ = C0PH7.LIZ(battleSetting);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20870616ez(String str, long j, int i, int i2, IRoomLinkInfo roomLinkInfo) {
        Intrinsics.checkNotNullParameter(roomLinkInfo, "roomLinkInfo");
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = roomLinkInfo;
    }
}
