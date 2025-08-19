package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.search.mob.LivesdkLiveShowMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863160Xmp {
    public final LivesdkLiveShowMobEvent LIZ;
    public final LiveLogParam LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C863160Xmp)) {
            return false;
        }
        C863160Xmp c863160Xmp = (C863160Xmp) obj;
        return Intrinsics.areEqual(this.LIZ, c863160Xmp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c863160Xmp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c863160Xmp.LIZJ);
    }

    public final int hashCode() {
        LivesdkLiveShowMobEvent livesdkLiveShowMobEvent = this.LIZ;
        int iHashCode = (livesdkLiveShowMobEvent == null ? 0 : livesdkLiveShowMobEvent.hashCode()) * 31;
        LiveLogParam liveLogParam = this.LIZIZ;
        int iHashCode2 = (iHashCode + (liveLogParam == null ? 0 : liveLogParam.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarLiveRoomLogData(liveLogShow=");
        sb.append(this.LIZ);
        sb.append(", liveLogShowParams=");
        sb.append(this.LIZIZ);
        sb.append(", liveCircleBtm=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C863160Xmp() {
        this(null, null, null);
    }

    public C863160Xmp(LivesdkLiveShowMobEvent livesdkLiveShowMobEvent, LiveLogParam liveLogParam, String str) {
        this.LIZ = livesdkLiveShowMobEvent;
        this.LIZIZ = liveLogParam;
        this.LIZJ = str;
    }
}
