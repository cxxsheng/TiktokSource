package com.bytedance.android.live.ai.impl.services.gamepush;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GamePushResultStrategy {

    @SerializedName("type")
    public final int type;

    @SerializedName("value")
    public final Map<String, Float> value;

    public final GamePushResultStrategy copy(int i, Map<String, Float> map) {
        return new GamePushResultStrategy(i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GamePushResultStrategy)) {
            return false;
        }
        GamePushResultStrategy gamePushResultStrategy = (GamePushResultStrategy) obj;
        return this.type == gamePushResultStrategy.type && Intrinsics.areEqual(this.value, gamePushResultStrategy.value);
    }

    public int hashCode() {
        int i = this.type * 31;
        Map<String, Float> map = this.value;
        return i + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePushResultStrategy(type=");
        sb.append(this.type);
        sb.append(", value=");
        sb.append(this.value);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getType() {
        return this.type;
    }

    public final Map<String, Float> getValue() {
        return this.value;
    }

    public GamePushResultStrategy() {
        this(0, new LinkedHashMap());
    }

    public GamePushResultStrategy(int i, Map<String, Float> map) {
        this.type = i;
        this.value = map;
    }
}
