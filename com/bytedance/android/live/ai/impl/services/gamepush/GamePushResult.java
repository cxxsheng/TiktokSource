package com.bytedance.android.live.ai.impl.services.gamepush;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GamePushResult {
    public final int code;
    public final String message;
    public final GamePushResultStrategy strategy;

    public final GamePushResult copy(int i, String message, GamePushResultStrategy gamePushResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new GamePushResult(i, message, gamePushResultStrategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GamePushResult)) {
            return false;
        }
        GamePushResult gamePushResult = (GamePushResult) obj;
        return this.code == gamePushResult.code && Intrinsics.areEqual(this.message, gamePushResult.message) && Intrinsics.areEqual(this.strategy, gamePushResult.strategy);
    }

    public int hashCode() {
        int iHashCode = ((this.code * 31) + this.message.hashCode()) * 31;
        GamePushResultStrategy gamePushResultStrategy = this.strategy;
        return iHashCode + (gamePushResultStrategy == null ? 0 : gamePushResultStrategy.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePushResult(code=");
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

    public final GamePushResultStrategy getStrategy() {
        return this.strategy;
    }

    public GamePushResult() {
        this(0, "", null);
    }

    public GamePushResult(int i, String message, GamePushResultStrategy gamePushResultStrategy) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
        this.strategy = gamePushResultStrategy;
    }
}
