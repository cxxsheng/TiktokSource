package com.bytedance.android.live.ai.impl.services.asr;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class IASRModelManager$ModelStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IASRModelManager$ModelStatus[] $VALUES;
    public static final IASRModelManager$ModelStatus CHECKING;
    public static final IASRModelManager$ModelStatus FAILED;
    public static final IASRModelManager$ModelStatus INVALID;
    public static final IASRModelManager$ModelStatus NEED_EXTRACT;
    public static final IASRModelManager$ModelStatus UNKNOWN;
    public static final IASRModelManager$ModelStatus UPDATING;
    public static final IASRModelManager$ModelStatus VALID;

    public static EnumEntries<IASRModelManager$ModelStatus> getEntries() {
        return $ENTRIES;
    }

    public static IASRModelManager$ModelStatus[] values() {
        return (IASRModelManager$ModelStatus[]) $VALUES.clone();
    }

    static {
        IASRModelManager$ModelStatus iASRModelManager$ModelStatus = new IASRModelManager$ModelStatus("UNKNOWN", 0);
        UNKNOWN = iASRModelManager$ModelStatus;
        IASRModelManager$ModelStatus iASRModelManager$ModelStatus2 = new IASRModelManager$ModelStatus("CHECKING", 1);
        CHECKING = iASRModelManager$ModelStatus2;
        IASRModelManager$ModelStatus iASRModelManager$ModelStatus3 = new IASRModelManager$ModelStatus("VALID", 2);
        VALID = iASRModelManager$ModelStatus3;
        IASRModelManager$ModelStatus iASRModelManager$ModelStatus4 = new IASRModelManager$ModelStatus("INVALID", 3);
        INVALID = iASRModelManager$ModelStatus4;
        IASRModelManager$ModelStatus iASRModelManager$ModelStatus5 = new IASRModelManager$ModelStatus("NEED_EXTRACT", 4);
        NEED_EXTRACT = iASRModelManager$ModelStatus5;
        IASRModelManager$ModelStatus iASRModelManager$ModelStatus6 = new IASRModelManager$ModelStatus("UPDATING", 5);
        UPDATING = iASRModelManager$ModelStatus6;
        IASRModelManager$ModelStatus iASRModelManager$ModelStatus7 = new IASRModelManager$ModelStatus("FAILED", 6);
        FAILED = iASRModelManager$ModelStatus7;
        IASRModelManager$ModelStatus[] iASRModelManager$ModelStatusArr = {iASRModelManager$ModelStatus, iASRModelManager$ModelStatus2, iASRModelManager$ModelStatus3, iASRModelManager$ModelStatus4, iASRModelManager$ModelStatus5, iASRModelManager$ModelStatus6, iASRModelManager$ModelStatus7};
        $VALUES = iASRModelManager$ModelStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iASRModelManager$ModelStatusArr);
    }

    public static IASRModelManager$ModelStatus valueOf(String str) {
        return (IASRModelManager$ModelStatus) Enum.valueOf(IASRModelManager$ModelStatus.class, str);
    }

    public IASRModelManager$ModelStatus(String str, int i) {
    }
}
