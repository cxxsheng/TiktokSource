package com.bytedance.android.live.ai.impl.services.liveProfileCardPreload;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ProfileCardPreloadPredictResult {
    public final int code;
    public final String message;
    public final ProfileCardPreloadPredictResultStrategy strategy;

    public final ProfileCardPreloadPredictResult copy(int i, String message, ProfileCardPreloadPredictResultStrategy profileCardPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ProfileCardPreloadPredictResult(i, message, profileCardPreloadPredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProfileCardPreloadPredictResult)) {
            return false;
        }
        ProfileCardPreloadPredictResult profileCardPreloadPredictResult = (ProfileCardPreloadPredictResult) obj;
        return this.code == profileCardPreloadPredictResult.code && Intrinsics.areEqual(this.message, profileCardPreloadPredictResult.message) && Intrinsics.areEqual(this.strategy, profileCardPreloadPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        ProfileCardPreloadPredictResultStrategy profileCardPreloadPredictResultStrategy = this.strategy;
        return iHashCode + (profileCardPreloadPredictResultStrategy == null ? 0 : profileCardPreloadPredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileCardPreloadPredictResult(code=");
        sb.append(this.code);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", strategy=");
        sb.append(this.strategy);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public final ProfileCardPreloadPredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public ProfileCardPreloadPredictResult() {
        this(0, "", null);
    }

    public ProfileCardPreloadPredictResult(int i, String message, ProfileCardPreloadPredictResultStrategy profileCardPreloadPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = profileCardPreloadPredictResultStrategy;
    }
}
