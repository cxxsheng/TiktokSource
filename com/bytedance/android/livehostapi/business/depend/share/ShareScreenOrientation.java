package com.bytedance.android.livehostapi.business.depend.share;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class ShareScreenOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareScreenOrientation[] $VALUES;
    public static final ShareScreenOrientation Landscape;
    public static final ShareScreenOrientation Portrait;
    public static final ShareScreenOrientation unknown;
    public final int status;

    public static EnumEntries<ShareScreenOrientation> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static ShareScreenOrientation[] values() {
        return (ShareScreenOrientation[]) $VALUES.clone();
    }

    static {
        ShareScreenOrientation shareScreenOrientation = new ShareScreenOrientation("unknown", 0, 0);
        unknown = shareScreenOrientation;
        ShareScreenOrientation shareScreenOrientation2 = new ShareScreenOrientation("Landscape", 1, 1);
        Landscape = shareScreenOrientation2;
        ShareScreenOrientation shareScreenOrientation3 = new ShareScreenOrientation("Portrait", 2, 2);
        Portrait = shareScreenOrientation3;
        ShareScreenOrientation[] shareScreenOrientationArr = {shareScreenOrientation, shareScreenOrientation2, shareScreenOrientation3};
        $VALUES = shareScreenOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareScreenOrientationArr);
    }

    public static ShareScreenOrientation valueOf(String str) {
        return (ShareScreenOrientation) Enum.valueOf(ShareScreenOrientation.class, str);
    }

    public ShareScreenOrientation(String str, int i, int i2) {
        this.status = i2;
    }
}
