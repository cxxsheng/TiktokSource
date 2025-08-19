package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005590cAM {

    @SerializedName("notice_struct")
    public final LifeNoticeStruct LIZ;

    @SerializedName("sync_data")
    public final NearbySyncData LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1005590cAM)) {
            return false;
        }
        C1005590cAM c1005590cAM = (C1005590cAM) obj;
        return Intrinsics.areEqual(this.LIZ, c1005590cAM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1005590cAM.LIZIZ);
    }

    public final int hashCode() {
        LifeNoticeStruct lifeNoticeStruct = this.LIZ;
        int iHashCode = (lifeNoticeStruct == null ? 0 : lifeNoticeStruct.hashCode()) * 31;
        NearbySyncData nearbySyncData = this.LIZIZ;
        return iHashCode + (nearbySyncData != null ? nearbySyncData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RawCacheData(noticeStruct=");
        sb.append(this.LIZ);
        sb.append(", syncData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LifeNoticeStruct LIZ() {
        return this.LIZ;
    }

    public final NearbySyncData LIZIZ() {
        return this.LIZIZ;
    }

    public C1005590cAM() {
        this(null, null);
    }

    public C1005590cAM(LifeNoticeStruct lifeNoticeStruct, NearbySyncData nearbySyncData) {
        this.LIZ = lifeNoticeStruct;
        this.LIZIZ = nearbySyncData;
    }
}
