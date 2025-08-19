package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draw.model.DrawTaskData;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OF, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OF implements C19OP {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Map<Long, DrawTaskData> LIZLLL;
    public final Function0<List<Aweme>> LJ;
    public final Function0<Boolean> LJFF;
    public final DrawTrackModel LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19OF)) {
            return false;
        }
        C19OF c19of = (C19OF) obj;
        return this.LIZ == c19of.LIZ && this.LIZIZ == c19of.LIZIZ && this.LIZJ == c19of.LIZJ && Intrinsics.areEqual(this.LIZLLL, c19of.LIZLLL) && Intrinsics.areEqual(this.LJ, c19of.LJ) && Intrinsics.areEqual(this.LJFF, c19of.LJFF) && Intrinsics.areEqual(this.LJI, c19of.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        DrawTrackModel drawTrackModel = this.LJI;
        return iHashCode + (drawTrackModel == null ? 0 : drawTrackModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantInfoV2(baseRewardAmount=");
        sb.append(this.LIZ);
        sb.append(", firstRoundTime=");
        sb.append(this.LIZIZ);
        sb.append(", maxRewardAmount=");
        sb.append(this.LIZJ);
        sb.append(", taskCache=");
        sb.append(this.LIZLLL);
        sb.append(", awemeListProvider=");
        sb.append(this.LJ);
        sb.append(", hasMoreCallback=");
        sb.append(this.LJFF);
        sb.append(", trackModel=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C19OP
    public final boolean isValid() {
        if (this.LIZIZ > 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19OF(int i, int i2, int i3, Map<Long, DrawTaskData> taskCache, Function0<? extends List<Aweme>> awemeListProvider, Function0<Boolean> hasMoreCallback, DrawTrackModel drawTrackModel) {
        Intrinsics.checkNotNullParameter(taskCache, "taskCache");
        Intrinsics.checkNotNullParameter(awemeListProvider, "awemeListProvider");
        Intrinsics.checkNotNullParameter(hasMoreCallback, "hasMoreCallback");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = taskCache;
        this.LJ = awemeListProvider;
        this.LJFF = hasMoreCallback;
        this.LJI = drawTrackModel;
    }
}
