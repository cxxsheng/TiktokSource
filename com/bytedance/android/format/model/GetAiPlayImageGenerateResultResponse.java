package com.bytedance.android.format.model;

import X.C2277641Dyh;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public final class GetAiPlayImageGenerateResultResponse implements Serializable {

    @SerializedName("generate_status")
    public final int generateStatus;

    @SerializedName("image_list")
    public final List<C2277641Dyh> imageList;

    @SerializedName("next_req_wait_time_s")
    public final int nextReqWaitInterval;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Status {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Status[] $VALUES;
        public static final Status FAIL;
        public static final Status ING;
        public static final Status SUCCESS;
        public static final Status UNKNOWN;
        public final int code;

        public static EnumEntries<Status> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public static Status[] values() {
            return (Status[]) $VALUES.clone();
        }

        static {
            Status status = new Status("UNKNOWN", 0, 0);
            UNKNOWN = status;
            Status status2 = new Status("ING", 1, 1);
            ING = status2;
            Status status3 = new Status("SUCCESS", 2, 2);
            SUCCESS = status3;
            Status status4 = new Status("FAIL", 3, 3);
            FAIL = status4;
            Status[] statusArr = {status, status2, status3, status4};
            $VALUES = statusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(statusArr);
        }

        public static Status valueOf(String str) {
            return (Status) Enum.valueOf(Status.class, str);
        }

        public Status(String str, int i, int i2) {
            this.code = i2;
        }
    }

    public final int getGenerateStatus() {
        return this.generateStatus;
    }

    public final List<C2277641Dyh> getImageList() {
        return this.imageList;
    }

    public final int getNextReqWaitInterval() {
        return this.nextReqWaitInterval;
    }
}
