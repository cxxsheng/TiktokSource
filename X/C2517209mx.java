package X;

import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2517209mx {
    public final IAudioPunishInfo LIZ;
    public final Long LIZIZ;
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2517209mx)) {
            return false;
        }
        C2517209mx c2517209mx = (C2517209mx) obj;
        return Intrinsics.areEqual(this.LIZ, c2517209mx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2517209mx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2517209mx.LIZJ);
    }

    public final int hashCode() {
        IAudioPunishInfo iAudioPunishInfo = this.LIZ;
        int iHashCode = (iAudioPunishInfo == null ? 0 : iAudioPunishInfo.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkPunishInfo(audioPunishInfo=");
        sb.append(this.LIZ);
        sb.append(", audioPunishRemainTime=");
        sb.append(this.LIZIZ);
        sb.append(", audioPunishUserIds=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2517209mx(IAudioPunishInfo iAudioPunishInfo, Long l, List<String> list) {
        this.LIZ = iAudioPunishInfo;
        this.LIZIZ = l;
        this.LIZJ = list;
    }
}
