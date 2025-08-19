package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1390280mAp {
    public final InfiniClipOriginalData LIZ;
    public final List<FrameItem> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1390280mAp) {
            return CheckNpe.checkEqual(((C1390280mAp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MaterialFrameModel:%s,%s", LIZ());
    }

    public C1390280mAp(InfiniClipOriginalData originData, List<FrameItem> frameList) {
        Intrinsics.checkNotNullParameter(originData, "originData");
        Intrinsics.checkNotNullParameter(frameList, "frameList");
        this.LIZ = originData;
        this.LIZIZ = frameList;
    }
}
