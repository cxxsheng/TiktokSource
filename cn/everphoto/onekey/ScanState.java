package cn.everphoto.onekey;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes8.dex */
public final class ScanState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScanState[] $VALUES;
    public static final ScanState FINISH;
    public static final ScanState START;

    public static EnumEntries<ScanState> getEntries() {
        return $ENTRIES;
    }

    public static ScanState[] values() {
        return (ScanState[]) $VALUES.clone();
    }

    static {
        ScanState scanState = new ScanState("START", 0);
        START = scanState;
        ScanState scanState2 = new ScanState("FINISH", 1);
        FINISH = scanState2;
        ScanState[] scanStateArr = {scanState, scanState2};
        $VALUES = scanStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scanStateArr);
    }

    public static ScanState valueOf(String str) {
        return (ScanState) Enum.valueOf(ScanState.class, str);
    }

    public ScanState(String str, int i) {
    }
}
