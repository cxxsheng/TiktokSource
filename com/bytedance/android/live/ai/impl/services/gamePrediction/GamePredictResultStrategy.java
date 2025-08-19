package com.bytedance.android.live.ai.impl.services.gamePrediction;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class GamePredictResultStrategy {

    @SerializedName("type")
    public final int type;

    @SerializedName("value")
    public final Map<String, Float> value;

    public final GamePredictResultStrategy copy(int i, Map<String, Float> map) {
        return new GamePredictResultStrategy(i, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GamePredictResultStrategy)) {
            return false;
        }
        GamePredictResultStrategy gamePredictResultStrategy = (GamePredictResultStrategy) obj;
        return this.type == gamePredictResultStrategy.type && Intrinsics.areEqual(this.value, gamePredictResultStrategy.value);
    }

    public int hashCode() {
        int i = this.type * 31;
        Map<String, Float> map = this.value;
        return i + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePredictResultStrategy(type=");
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

    public GamePredictResultStrategy() {
        this(0, new LinkedHashMap());
    }

    public GamePredictResultStrategy(int i, Map<String, Float> map) {
        this.type = i;
        this.value = map;
    }
}
