package com.bytedance.android.live.ai.api.business.drawerPredict;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class DrawerPredictResult {
    public final int code;
    public final String message;
    public final DrawerPredictResultStrategy strategy;

    public final DrawerPredictResult copy(int i, String message, DrawerPredictResultStrategy drawerPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new DrawerPredictResult(i, message, drawerPredictResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawerPredictResult)) {
            return false;
        }
        DrawerPredictResult drawerPredictResult = (DrawerPredictResult) obj;
        return this.code == drawerPredictResult.code && Intrinsics.areEqual(this.message, drawerPredictResult.message) && Intrinsics.areEqual(this.strategy, drawerPredictResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        DrawerPredictResultStrategy drawerPredictResultStrategy = this.strategy;
        return iHashCode + (drawerPredictResultStrategy == null ? 0 : drawerPredictResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DrawerPredictResult(code=");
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

    public final DrawerPredictResultStrategy getStrategy() {
        return this.strategy;
    }

    public DrawerPredictResult() {
        this(0, "", null);
    }

    public DrawerPredictResult(int i, String message, DrawerPredictResultStrategy drawerPredictResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = drawerPredictResultStrategy;
    }
}
