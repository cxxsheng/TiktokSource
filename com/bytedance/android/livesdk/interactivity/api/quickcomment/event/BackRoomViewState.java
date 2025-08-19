package com.bytedance.android.livesdk.interactivity.api.quickcomment.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class BackRoomViewState {
    public final ChangeType LIZ;
    public final int LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ChangeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ChangeType[] $VALUES;
        public static final ChangeType GONE;
        public static final ChangeType VISIBLE;

        public static EnumEntries<ChangeType> getEntries() {
            return $ENTRIES;
        }

        public static ChangeType[] values() {
            return (ChangeType[]) $VALUES.clone();
        }

        static {
            ChangeType changeType = new ChangeType("VISIBLE", 0);
            VISIBLE = changeType;
            ChangeType changeType2 = new ChangeType("GONE", 1);
            GONE = changeType2;
            ChangeType[] changeTypeArr = {changeType, changeType2};
            $VALUES = changeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(changeTypeArr);
        }

        public static ChangeType valueOf(String str) {
            return (ChangeType) Enum.valueOf(ChangeType.class, str);
        }

        public ChangeType(String str, int i) {
        }
    }

    public BackRoomViewState(ChangeType changeType, int i) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = changeType;
        this.LIZIZ = i;
    }
}
