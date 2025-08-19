package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbySyncData;
import com.ss.android.ugc.aweme.feed.struct.LifeMallMessageStruct;
import com.ss.android.ugc.aweme.feed.struct.LifeNoticeStruct;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1004000c7n {
    public final int LIZ;
    public final LifeNoticeStruct LIZIZ;
    public final LifeMallMessageStruct LIZJ;
    public final NearbySyncData LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1004000c7n) {
            return CheckNpe.checkEqual(((C1004000c7n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BubbleCacheData:%s,%s,%s,%s", LIZ());
    }

    public C1004000c7n(int i, NearbySyncData nearbySyncData, LifeMallMessageStruct mallStruct, LifeNoticeStruct noticeStruct) {
        Intrinsics.checkNotNullParameter(noticeStruct, "noticeStruct");
        Intrinsics.checkNotNullParameter(mallStruct, "mallStruct");
        Intrinsics.checkNotNullParameter(nearbySyncData, "nearbySyncData");
        this.LIZ = i;
        this.LIZIZ = noticeStruct;
        this.LIZJ = mallStruct;
        this.LIZLLL = nearbySyncData;
    }
}
