package com.bytedance.android.livesdk.interactivity.api.monitorV2.business;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class SendFailed {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SendFailed[] $VALUES;
    public static final SendFailed NotLogin;
    public static final SendFailed Overlength;
    public static final SendFailed TeenagerProtect;
    public final String reason;

    public static EnumEntries<SendFailed> getEntries() {
        return $ENTRIES;
    }

    public final String getReason() {
        return this.reason;
    }

    public static SendFailed[] values() {
        return (SendFailed[]) $VALUES.clone();
    }

    static {
        SendFailed sendFailed = new SendFailed("NotLogin", 0, "not_login");
        NotLogin = sendFailed;
        SendFailed sendFailed2 = new SendFailed("TeenagerProtect", 1, "teenager_protect");
        TeenagerProtect = sendFailed2;
        SendFailed sendFailed3 = new SendFailed("Overlength", 2, "danmaku_overlength");
        Overlength = sendFailed3;
        SendFailed[] sendFailedArr = {sendFailed, sendFailed2, sendFailed3};
        $VALUES = sendFailedArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sendFailedArr);
    }

    public static SendFailed valueOf(String str) {
        return (SendFailed) Enum.valueOf(SendFailed.class, str);
    }

    public SendFailed(String str, int i, String str2) {
        this.reason = str2;
    }
}
