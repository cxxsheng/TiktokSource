package com.bytedance.android.ec.window.base.repository.vo;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ScrollStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollStatus[] $VALUES;
    public static final ScrollStatus CANT_SCROLL;
    public static final ScrollStatus CAN_BUT_NOT_SCROLL;
    public static final ScrollStatus SCROLLED;
    public final String status;

    public static EnumEntries<ScrollStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static ScrollStatus[] values() {
        return (ScrollStatus[]) $VALUES.clone();
    }

    static {
        ScrollStatus scrollStatus = new ScrollStatus("CANT_SCROLL", 0, "0");
        CANT_SCROLL = scrollStatus;
        ScrollStatus scrollStatus2 = new ScrollStatus("CAN_BUT_NOT_SCROLL", 1, ProfileManager.VERSION);
        CAN_BUT_NOT_SCROLL = scrollStatus2;
        ScrollStatus scrollStatus3 = new ScrollStatus("SCROLLED", 2, "2");
        SCROLLED = scrollStatus3;
        ScrollStatus[] scrollStatusArr = {scrollStatus, scrollStatus2, scrollStatus3};
        $VALUES = scrollStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollStatusArr);
    }

    public static ScrollStatus valueOf(String str) {
        return (ScrollStatus) Enum.valueOf(ScrollStatus.class, str);
    }

    public ScrollStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
