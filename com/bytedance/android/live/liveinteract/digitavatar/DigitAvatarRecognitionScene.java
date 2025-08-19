package com.bytedance.android.live.liveinteract.digitavatar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class DigitAvatarRecognitionScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DigitAvatarRecognitionScene[] $VALUES;
    public static final DigitAvatarRecognitionScene VIDEO_TALK;

    public static EnumEntries<DigitAvatarRecognitionScene> getEntries() {
        return $ENTRIES;
    }

    public static DigitAvatarRecognitionScene[] values() {
        return (DigitAvatarRecognitionScene[]) $VALUES.clone();
    }

    static {
        DigitAvatarRecognitionScene digitAvatarRecognitionScene = new DigitAvatarRecognitionScene();
        VIDEO_TALK = digitAvatarRecognitionScene;
        DigitAvatarRecognitionScene[] digitAvatarRecognitionSceneArr = {digitAvatarRecognitionScene};
        $VALUES = digitAvatarRecognitionSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(digitAvatarRecognitionSceneArr);
    }

    public static DigitAvatarRecognitionScene valueOf(String str) {
        return (DigitAvatarRecognitionScene) Enum.valueOf(DigitAvatarRecognitionScene.class, str);
    }
}
