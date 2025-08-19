package com.bytedance.android.livehostapi.business.depend.gamecp.cloudgame;

import X.C1474950oNO;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveGameOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveGameOrientation[] $VALUES;
    public static final C1474950oNO Companion;
    public static final LiveGameOrientation LANDSCAPE;
    public static final LiveGameOrientation PORTRAIT;
    public final int type;

    public static EnumEntries<LiveGameOrientation> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static LiveGameOrientation[] values() {
        return (LiveGameOrientation[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0oNO] */
    static {
        LiveGameOrientation liveGameOrientation = new LiveGameOrientation("LANDSCAPE", 0, 0);
        LANDSCAPE = liveGameOrientation;
        LiveGameOrientation liveGameOrientation2 = new LiveGameOrientation("PORTRAIT", 1, 1);
        PORTRAIT = liveGameOrientation2;
        LiveGameOrientation[] liveGameOrientationArr = {liveGameOrientation, liveGameOrientation2};
        $VALUES = liveGameOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveGameOrientationArr);
        Companion = new Object() { // from class: X.0oNO
        };
    }

    public static LiveGameOrientation valueOf(String str) {
        return (LiveGameOrientation) Enum.valueOf(LiveGameOrientation.class, str);
    }

    public LiveGameOrientation(String str, int i, int i2) {
        this.type = i2;
    }
}
