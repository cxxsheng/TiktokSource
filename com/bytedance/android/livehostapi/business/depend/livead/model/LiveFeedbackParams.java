package com.bytedance.android.livehostapi.business.depend.livead.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class LiveFeedbackParams {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveFeedbackParams)) {
            return false;
        }
        LiveFeedbackParams liveFeedbackParams = (LiveFeedbackParams) obj;
        return Intrinsics.areEqual(this.LIZ, liveFeedbackParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, liveFeedbackParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, liveFeedbackParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, liveFeedbackParams.LIZLLL) && Intrinsics.areEqual(this.LJ, liveFeedbackParams.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveFeedbackParams(enterMethod=");
        sb.append(this.LIZ);
        sb.append(", creativeId=");
        sb.append(this.LIZIZ);
        sb.append(", adId=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", tag=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public LiveFeedbackParams(String enterMethod, String creativeId, String adId, String str, String tag) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        Intrinsics.checkNotNullParameter(adId, "adId");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = enterMethod;
        this.LIZIZ = creativeId;
        this.LIZJ = adId;
        this.LIZLLL = str;
        this.LJ = tag;
    }
}
