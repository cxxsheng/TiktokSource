package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zwr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919780zwr {

    @SerializedName("room_id")
    public long LIZ;

    @SerializedName("anchor_user_id")
    public long LIZIZ;

    @SerializedName("anchor_name")
    public String LIZJ;

    @SerializedName("anchor_avatar")
    public UrlStruct LIZLLL;

    @SerializedName("interpose_room_id")
    public List<String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919780zwr)) {
            return false;
        }
        C1919780zwr c1919780zwr = (C1919780zwr) obj;
        return this.LIZ == c1919780zwr.LIZ && this.LIZIZ == c1919780zwr.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1919780zwr.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1919780zwr.LIZLLL) && Intrinsics.areEqual(this.LJ, c1919780zwr.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        UrlStruct urlStruct = this.LIZLLL;
        int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        List<String> list = this.LJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTabNewRoomInfoStruct(roomId=");
        sb.append(this.LIZ);
        sb.append(", anchorUserId=");
        sb.append(this.LIZIZ);
        sb.append(", anchorName=");
        sb.append(this.LIZJ);
        sb.append(", anchorAvatar=");
        sb.append(this.LIZLLL);
        sb.append(", itemIdList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LJ;
    }

    public C1919780zwr() {
        this(0L, 0L, null, null, null);
    }

    public C1919780zwr(long j, long j2, String str, UrlStruct urlStruct, List<String> list) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = urlStruct;
        this.LJ = list;
    }
}
