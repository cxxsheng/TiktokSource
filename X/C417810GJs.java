package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.loading.UnifyAIGCEditLoadingRetryState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417810GJs {
    public final UnifyAIGCEditLoadingRetryState LIZ;
    public final C416920GGh LIZIZ;
    public String LIZJ;

    public C417810GJs() {
        this(null, null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C417810GJs)) {
            return false;
        }
        C417810GJs c417810GJs = (C417810GJs) obj;
        return this.LIZ == c417810GJs.LIZ && Intrinsics.areEqual(this.LIZIZ, c417810GJs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c417810GJs.LIZJ);
    }

    public final int hashCode() {
        UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState = this.LIZ;
        int iHashCode = (unifyAIGCEditLoadingRetryState == null ? 0 : unifyAIGCEditLoadingRetryState.hashCode()) * 31;
        C416920GGh c416920GGh = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c416920GGh == null ? 0 : c416920GGh.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryActionModel(retryState=");
        sb.append(this.LIZ);
        sb.append(", retryData=");
        sb.append(this.LIZIZ);
        sb.append(", cancelFrom=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C417810GJs(UnifyAIGCEditLoadingRetryState unifyAIGCEditLoadingRetryState, C416920GGh c416920GGh, int i) {
        unifyAIGCEditLoadingRetryState = (i & 1) != 0 ? null : unifyAIGCEditLoadingRetryState;
        c416920GGh = (i & 2) != 0 ? null : c416920GGh;
        this.LIZ = unifyAIGCEditLoadingRetryState;
        this.LIZIZ = c416920GGh;
        this.LIZJ = null;
    }
}
