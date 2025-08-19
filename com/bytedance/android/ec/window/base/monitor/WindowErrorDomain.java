package com.bytedance.android.ec.window.base.monitor;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class WindowErrorDomain {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WindowErrorDomain[] $VALUES;
    public static final WindowErrorDomain CONTAINER;
    public static final WindowErrorDomain HYBRID_DATA_CHECK;
    public static final WindowErrorDomain NATIVE;
    public static final WindowErrorDomain NET;
    public final int code;

    public static EnumEntries<WindowErrorDomain> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static WindowErrorDomain[] values() {
        return (WindowErrorDomain[]) $VALUES.clone();
    }

    static {
        WindowErrorDomain windowErrorDomain = new WindowErrorDomain("NET", 0, 100);
        NET = windowErrorDomain;
        WindowErrorDomain windowErrorDomain2 = new WindowErrorDomain("CONTAINER", 1, CameraPositionSearchWaitTime.DEFAULT);
        CONTAINER = windowErrorDomain2;
        WindowErrorDomain windowErrorDomain3 = new WindowErrorDomain("NATIVE", 2, 300);
        NATIVE = windowErrorDomain3;
        WindowErrorDomain windowErrorDomain4 = new WindowErrorDomain("HYBRID_DATA_CHECK", 3, 400);
        HYBRID_DATA_CHECK = windowErrorDomain4;
        WindowErrorDomain[] windowErrorDomainArr = {windowErrorDomain, windowErrorDomain2, windowErrorDomain3, windowErrorDomain4};
        $VALUES = windowErrorDomainArr;
        $ENTRIES = EnumEntriesKt.enumEntries(windowErrorDomainArr);
    }

    public static WindowErrorDomain valueOf(String str) {
        return (WindowErrorDomain) Enum.valueOf(WindowErrorDomain.class, str);
    }

    public WindowErrorDomain(String str, int i, int i2) {
        this.code = i2;
    }
}
