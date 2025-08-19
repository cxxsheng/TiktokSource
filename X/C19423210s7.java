package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10s7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19423210s7 {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final FeedParam LIZJ;
    public final Function0<Boolean> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19423210s7)) {
            return false;
        }
        C19423210s7 c19423210s7 = (C19423210s7) obj;
        return Intrinsics.areEqual(this.LIZ, c19423210s7.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19423210s7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19423210s7.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19423210s7.LIZLLL);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        FeedParam feedParam = this.LIZJ;
        return ((iHashCode2 + (feedParam != null ? feedParam.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckShowNewFamiliarActionInFullSceneParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", feedParam=");
        sb.append(this.LIZJ);
        sb.append(", skipCheckInteractionFrequency=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19423210s7(Aweme aweme, String str, FeedParam feedParam) {
        this(aweme, str, feedParam, AFLambdaS336S0000000_38.get$arr$(273));
    }

    public C19423210s7(Aweme aweme, String str, FeedParam feedParam, Function0<Boolean> skipCheckInteractionFrequency) {
        Intrinsics.checkNotNullParameter(skipCheckInteractionFrequency, "skipCheckInteractionFrequency");
        this.LIZ = aweme;
        this.LIZIZ = str;
        this.LIZJ = feedParam;
        this.LIZLLL = skipCheckInteractionFrequency;
    }
}
