package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20453514tu {
    public final String LIZ;
    public final Room LIZIZ;
    public final C2249371CuC LIZJ;
    public final SessionInfo LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20453514tu)) {
            return false;
        }
        C20453514tu c20453514tu = (C20453514tu) obj;
        return Intrinsics.areEqual(this.LIZ, c20453514tu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20453514tu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20453514tu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20453514tu.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Room room = this.LIZIZ;
        int iHashCode2 = (iHashCode + (room == null ? 0 : room.hashCode())) * 31;
        C2249371CuC c2249371CuC = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c2249371CuC == null ? 0 : c2249371CuC.hashCode())) * 31;
        SessionInfo sessionInfo = this.LIZLLL;
        return iHashCode3 + (sessionInfo != null ? sessionInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImRoomStatusEvent(uid=");
        sb.append(this.LIZ);
        sb.append(", room=");
        sb.append(this.LIZIZ);
        sb.append(", liveCardInfo=");
        sb.append(this.LIZJ);
        sb.append(", sessionInfo=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20453514tu(String uid, Room room, C2249371CuC c2249371CuC, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = uid;
        this.LIZIZ = room;
        this.LIZJ = c2249371CuC;
        this.LIZLLL = sessionInfo;
    }
}
