package com.bytedance.android.ec.common.api.card;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExternalCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExternalCardStatus[] $VALUES;
    public static final ExternalCardStatus ANIM_HIDING;
    public static final ExternalCardStatus ANIM_SHOWING;
    public static final ExternalCardStatus FINISHED;
    public static final ExternalCardStatus INTERRUPTED;
    public static final ExternalCardStatus LOADING;
    public static final ExternalCardStatus PENDING;
    public static final ExternalCardStatus SCHEDULED;
    public static final ExternalCardStatus SHOWING;
    public static final ExternalCardStatus UNINITIALIZED;
    public final int statusCode;

    public static EnumEntries<ExternalCardStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public static ExternalCardStatus[] values() {
        return (ExternalCardStatus[]) $VALUES.clone();
    }

    static {
        ExternalCardStatus externalCardStatus = new ExternalCardStatus("UNINITIALIZED", 0, 0);
        UNINITIALIZED = externalCardStatus;
        ExternalCardStatus externalCardStatus2 = new ExternalCardStatus("PENDING", 1, 100);
        PENDING = externalCardStatus2;
        ExternalCardStatus externalCardStatus3 = new ExternalCardStatus("SCHEDULED", 2, CameraPositionSearchWaitTime.DEFAULT);
        SCHEDULED = externalCardStatus3;
        ExternalCardStatus externalCardStatus4 = new ExternalCardStatus("LOADING", 3, 300);
        LOADING = externalCardStatus4;
        ExternalCardStatus externalCardStatus5 = new ExternalCardStatus("ANIM_SHOWING", 4, 400);
        ANIM_SHOWING = externalCardStatus5;
        ExternalCardStatus externalCardStatus6 = new ExternalCardStatus("SHOWING", 5, LivePhotoEditExperiments.DEFAULT);
        SHOWING = externalCardStatus6;
        ExternalCardStatus externalCardStatus7 = new ExternalCardStatus("ANIM_HIDING", 6, 600);
        ANIM_HIDING = externalCardStatus7;
        ExternalCardStatus externalCardStatus8 = new ExternalCardStatus("FINISHED", 7, 700);
        FINISHED = externalCardStatus8;
        ExternalCardStatus externalCardStatus9 = new ExternalCardStatus("INTERRUPTED", 8, 800);
        INTERRUPTED = externalCardStatus9;
        ExternalCardStatus[] externalCardStatusArr = {externalCardStatus, externalCardStatus2, externalCardStatus3, externalCardStatus4, externalCardStatus5, externalCardStatus6, externalCardStatus7, externalCardStatus8, externalCardStatus9};
        $VALUES = externalCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(externalCardStatusArr);
    }

    public static ExternalCardStatus valueOf(String str) {
        return (ExternalCardStatus) Enum.valueOf(ExternalCardStatus.class, str);
    }

    public ExternalCardStatus(String str, int i, int i2) {
        this.statusCode = i2;
    }
}
