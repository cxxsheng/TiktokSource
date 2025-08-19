package com.bytedance.android.live.recharge.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ApiResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApiResult[] $VALUES;
    public static final ApiResult RESPONSE_FAILD;
    public static final ApiResult RESPONSE_SUCCESS;
    public final String value;

    public static EnumEntries<ApiResult> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ApiResult[] values() {
        return (ApiResult[]) $VALUES.clone();
    }

    static {
        ApiResult apiResult = new ApiResult("RESPONSE_FAILD", 0, "0");
        RESPONSE_FAILD = apiResult;
        ApiResult apiResult2 = new ApiResult("RESPONSE_SUCCESS", 1, ProfileManager.VERSION);
        RESPONSE_SUCCESS = apiResult2;
        ApiResult[] apiResultArr = {apiResult, apiResult2};
        $VALUES = apiResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(apiResultArr);
    }

    public static ApiResult valueOf(String str) {
        return (ApiResult) Enum.valueOf(ApiResult.class, str);
    }

    public ApiResult(String str, int i, String str2) {
        this.value = str2;
    }
}
