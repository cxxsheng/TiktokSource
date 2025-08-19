package com.bytedance.android.live.soloktv.permission;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class BaseCheckException extends RuntimeException {
    public final CheckType checkType;
    public final String detailMessage;

    public final CheckType getCheckType() {
        return this.checkType;
    }

    public final String getDetailMessage() {
        return this.detailMessage;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class CheckType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CheckType[] $VALUES;
        public static final CheckType AndroidPermission;
        public static final CheckType BluetoothPermission;

        public static EnumEntries<CheckType> getEntries() {
            return $ENTRIES;
        }

        public static CheckType[] values() {
            return (CheckType[]) $VALUES.clone();
        }

        static {
            CheckType checkType = new CheckType("AndroidPermission", 0);
            AndroidPermission = checkType;
            CheckType checkType2 = new CheckType("BluetoothPermission", 1);
            BluetoothPermission = checkType2;
            CheckType[] checkTypeArr = {checkType, checkType2};
            $VALUES = checkTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(checkTypeArr);
        }

        public static CheckType valueOf(String str) {
            return (CheckType) Enum.valueOf(CheckType.class, str);
        }

        public CheckType(String str, int i) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCheckException(CheckType checkType, String detailMessage) {
        super(detailMessage);
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        this.checkType = checkType;
        this.detailMessage = detailMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCheckException(CheckType checkType, String detailMessage, Throwable throwable) {
        super(detailMessage, throwable);
        Intrinsics.checkNotNullParameter(checkType, "checkType");
        Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.checkType = checkType;
        this.detailMessage = detailMessage;
    }
}
