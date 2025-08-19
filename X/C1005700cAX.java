package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1005700cAX<T> {
    public final int LIZ;
    public final int LIZIZ;
    public final T LIZJ;
    public final NearbySyncData LIZLLL;
    public final LifeNoticeStruct LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1005700cAX)) {
            return false;
        }
        C1005700cAX c1005700cAX = (C1005700cAX) obj;
        return this.LIZ == c1005700cAX.LIZ && this.LIZIZ == c1005700cAX.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1005700cAX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1005700cAX.LIZLLL) && Intrinsics.areEqual(this.LJ, c1005700cAX.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        T t2 = this.LIZJ;
        int iHashCode = (((i + (t2 == null ? 0 : t2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        LifeNoticeStruct lifeNoticeStruct = this.LJ;
        return iHashCode + (lifeNoticeStruct != null ? lifeNoticeStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentCacheMsg(oldState=");
        sb.append(this.LIZ);
        sb.append(", newState=");
        sb.append(this.LIZIZ);
        sb.append(", struct=");
        sb.append(this.LIZJ);
        sb.append(", syncData=");
        sb.append(this.LIZLLL);
        sb.append(", noticeStruct=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1005700cAX(int i, int i2, T t2, NearbySyncData syncData, LifeNoticeStruct lifeNoticeStruct) {
        Intrinsics.checkNotNullParameter(syncData, "syncData");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = t2;
        this.LIZLLL = syncData;
        this.LJ = lifeNoticeStruct;
    }
}
