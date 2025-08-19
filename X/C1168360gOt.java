package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168360gOt {
    public final FeedModel LIZ;
    public final SearchEnterParam LIZIZ;
    public final IntermediateSettingsHistory LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1168360gOt)) {
            return false;
        }
        C1168360gOt c1168360gOt = (C1168360gOt) obj;
        return Intrinsics.areEqual(this.LIZ, c1168360gOt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1168360gOt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1168360gOt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1168360gOt.LIZLLL);
    }

    public final int hashCode() {
        FeedModel feedModel = this.LIZ;
        int iHashCode = (feedModel == null ? 0 : feedModel.hashCode()) * 31;
        SearchEnterParam searchEnterParam = this.LIZIZ;
        int iHashCode2 = (iHashCode + (searchEnterParam == null ? 0 : searchEnterParam.hashCode())) * 31;
        IntermediateSettingsHistory intermediateSettingsHistory = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (intermediateSettingsHistory == null ? 0 : intermediateSettingsHistory.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntermediateData(model=");
        sb.append(this.LIZ);
        sb.append(", enterParam=");
        sb.append(this.LIZIZ);
        sb.append(", historyConfig=");
        sb.append(this.LIZJ);
        sb.append(", historyNumber=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1168360gOt() {
        this(null, null, null, null);
    }

    public C1168360gOt(FeedModel feedModel, SearchEnterParam searchEnterParam, IntermediateSettingsHistory intermediateSettingsHistory, Integer num) {
        this.LIZ = feedModel;
        this.LIZIZ = searchEnterParam;
        this.LIZJ = intermediateSettingsHistory;
        this.LIZLLL = num;
    }
}
