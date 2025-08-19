package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import com.ss.android.ugc.aweme.feed.presenter.SkylightRequestType;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141A, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C141A {
    public final FollowSkylightRefreshStatusAndAction LIZ;
    public final List<Long> LIZIZ;
    public final SkylightRequestType LIZJ;
    public final String LIZLLL;
    public final List<Long> LJ;
    public final boolean LJFF;
    public final String LJI;
    public final long LJII;

    public C141A() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C141A)) {
            return false;
        }
        C141A c141a = (C141A) obj;
        return Intrinsics.areEqual(this.LIZ, c141a.LIZ) && Intrinsics.areEqual(this.LIZIZ, c141a.LIZIZ) && this.LIZJ == c141a.LIZJ && Intrinsics.areEqual(this.LIZLLL, c141a.LIZLLL) && Intrinsics.areEqual(this.LJ, c141a.LJ) && this.LJFF == c141a.LJFF && Intrinsics.areEqual(this.LJI, c141a.LJI) && this.LJII == c141a.LJII;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        List<Long> list = this.LJ;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI.hashCode()) * 31;
        long j = this.LJII;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowSkylightRequestModel(refreshStatusAndAction=");
        sb.append(this.LIZ);
        sb.append(", insertRooms=");
        sb.append(this.LIZIZ);
        sb.append(", requestType=");
        sb.append(this.LIZJ);
        sb.append(", insertOftenWatches=");
        sb.append(this.LIZLLL);
        sb.append(", liveReadIds=");
        sb.append(this.LJ);
        sb.append(", isSkylightShowing=");
        sb.append(this.LJFF);
        sb.append(", liveRefreshCallBackTag=");
        sb.append(this.LJI);
        sb.append(", refreshRoomId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C141A(FollowSkylightRefreshStatusAndAction refreshStatusAndAction, List insertRooms, SkylightRequestType requestType, boolean z, String liveRefreshCallBackTag, long j, int i) {
        String insertOftenWatches;
        insertRooms = (i & 2) != 0 ? new ArrayList() : insertRooms;
        requestType = (i & 4) != 0 ? SkylightRequestType.TYPE_LIVE : requestType;
        if ((i & 8) != 0) {
            insertOftenWatches = "";
        } else {
            insertOftenWatches = null;
        }
        z = (i & 32) != 0 ? true : z;
        liveRefreshCallBackTag = (i & 64) != 0 ? "" : liveRefreshCallBackTag;
        j = (i & 128) != 0 ? 0L : j;
        Intrinsics.checkNotNullParameter(refreshStatusAndAction, "refreshStatusAndAction");
        Intrinsics.checkNotNullParameter(insertRooms, "insertRooms");
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(insertOftenWatches, "insertOftenWatches");
        Intrinsics.checkNotNullParameter(liveRefreshCallBackTag, "liveRefreshCallBackTag");
        this.LIZ = refreshStatusAndAction;
        this.LIZIZ = insertRooms;
        this.LIZJ = requestType;
        this.LIZLLL = insertOftenWatches;
        this.LJ = null;
        this.LJFF = z;
        this.LJI = liveRefreshCallBackTag;
        this.LJII = j;
    }
}
