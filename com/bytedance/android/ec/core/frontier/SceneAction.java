package com.bytedance.android.ec.core.frontier;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SceneAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SceneAction[] $VALUES;
    public static final SceneAction SceneActionEnter;
    public static final SceneAction SceneActionLeave;
    public static final SceneAction SceneMessageAck;
    public final int num;

    public static EnumEntries<SceneAction> getEntries() {
        return $ENTRIES;
    }

    public final int getNum() {
        return this.num;
    }

    public static SceneAction[] values() {
        return (SceneAction[]) $VALUES.clone();
    }

    static {
        SceneAction sceneAction = new SceneAction("SceneActionEnter", 0, 10);
        SceneActionEnter = sceneAction;
        SceneAction sceneAction2 = new SceneAction("SceneActionLeave", 1, 20);
        SceneActionLeave = sceneAction2;
        SceneAction sceneAction3 = new SceneAction("SceneMessageAck", 2, 40);
        SceneMessageAck = sceneAction3;
        SceneAction[] sceneActionArr = {sceneAction, sceneAction2, sceneAction3};
        $VALUES = sceneActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sceneActionArr);
    }

    public static SceneAction valueOf(String str) {
        return (SceneAction) Enum.valueOf(SceneAction.class, str);
    }

    public SceneAction(String str, int i, int i2) {
        this.num = i2;
    }
}
