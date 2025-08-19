package com.bytedance.android.gamecp.business.gamedetail.base.model;

import X.C192186100n;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class VideoRotation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VideoRotation[] $VALUES;
    public static final C192186100n Companion;
    public static final VideoRotation Horizontal;
    public static final VideoRotation Vertical;
    public final int value;

    public static EnumEntries<VideoRotation> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static VideoRotation[] values() {
        return (VideoRotation[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.100n] */
    static {
        VideoRotation videoRotation = new VideoRotation("Vertical", 0, 0);
        Vertical = videoRotation;
        VideoRotation videoRotation2 = new VideoRotation("Horizontal", 1, 1);
        Horizontal = videoRotation2;
        VideoRotation[] videoRotationArr = {videoRotation, videoRotation2};
        $VALUES = videoRotationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(videoRotationArr);
        Companion = new Object() { // from class: X.100n
        };
    }

    public static VideoRotation valueOf(String str) {
        return (VideoRotation) Enum.valueOf(VideoRotation.class, str);
    }

    public VideoRotation(String str, int i, int i2) {
        this.value = i2;
    }
}
