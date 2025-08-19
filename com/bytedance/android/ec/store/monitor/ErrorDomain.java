package com.bytedance.android.ec.store.monitor;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ErrorDomain {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorDomain[] $VALUES;
    public static final ErrorDomain CONTAINER;
    public static final ErrorDomain HYBRID_DATA_CHECK;
    public static final ErrorDomain NATIVE;
    public static final ErrorDomain NET;
    public final int code;

    public static EnumEntries<ErrorDomain> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ErrorDomain[] values() {
        return (ErrorDomain[]) $VALUES.clone();
    }

    static {
        ErrorDomain errorDomain = new ErrorDomain("NET", 0, 100);
        NET = errorDomain;
        ErrorDomain errorDomain2 = new ErrorDomain("CONTAINER", 1, CameraPositionSearchWaitTime.DEFAULT);
        CONTAINER = errorDomain2;
        ErrorDomain errorDomain3 = new ErrorDomain("NATIVE", 2, 300);
        NATIVE = errorDomain3;
        ErrorDomain errorDomain4 = new ErrorDomain("HYBRID_DATA_CHECK", 3, 400);
        HYBRID_DATA_CHECK = errorDomain4;
        ErrorDomain[] errorDomainArr = {errorDomain, errorDomain2, errorDomain3, errorDomain4};
        $VALUES = errorDomainArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorDomainArr);
    }

    public static ErrorDomain valueOf(String str) {
        return (ErrorDomain) Enum.valueOf(ErrorDomain.class, str);
    }

    public ErrorDomain(String str, int i, int i2) {
        this.code = i2;
    }
}
