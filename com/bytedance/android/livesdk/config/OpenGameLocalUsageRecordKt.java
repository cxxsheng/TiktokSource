package com.bytedance.android.livesdk.config;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenGameLocalUsageRecordKt {
    public static final void record(List<OpenGameLocalUsageRecord> list, OpenGameLocalUsageRecord record) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(record, "record");
        for (OpenGameLocalUsageRecord openGameLocalUsageRecord : list) {
            if (Intrinsics.areEqual(openGameLocalUsageRecord.getAppId(), record.getAppId())) {
                openGameLocalUsageRecord.LIZ(record.getAppVersion());
                return;
            }
        }
        list.add(record);
    }
}
