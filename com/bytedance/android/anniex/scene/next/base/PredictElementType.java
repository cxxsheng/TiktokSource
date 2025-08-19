package com.bytedance.android.anniex.scene.next.base;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PredictElementType {
    public static final /* synthetic */ PredictElementType[] $VALUES;
    public static final PredictElementType SceneId;
    public final String tag = "SceneId";

    public static PredictElementType valueOf(String str) {
        return (PredictElementType) Enum.valueOf(PredictElementType.class, str);
    }

    public static PredictElementType[] values() {
        return (PredictElementType[]) $VALUES.clone();
    }

    public final String getTag() {
        return this.tag;
    }

    static {
        PredictElementType predictElementType = new PredictElementType();
        SceneId = predictElementType;
        $VALUES = new PredictElementType[]{predictElementType};
    }
}
