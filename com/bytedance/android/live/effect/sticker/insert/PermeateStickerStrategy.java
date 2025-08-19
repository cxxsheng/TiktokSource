package com.bytedance.android.live.effect.sticker.insert;

import X.C1427430n8k;
import com.bytedance.android.livesdkapi.depend.model.InsertEffectType;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface PermeateStickerStrategy {
    boolean LIZ();

    void LIZIZ();

    void LIZJ();

    String LIZLLL();

    long LJ();

    void LJFF(C1427430n8k c1427430n8k);

    InsertEffectType LJI();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class InsertEffectReadyStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ InsertEffectReadyStatus[] $VALUES;
        public static final InsertEffectReadyStatus FAIL;
        public static final InsertEffectReadyStatus SUCCESS;
        public static final InsertEffectReadyStatus WAITING;

        public static EnumEntries<InsertEffectReadyStatus> getEntries() {
            return $ENTRIES;
        }

        public static InsertEffectReadyStatus[] values() {
            return (InsertEffectReadyStatus[]) $VALUES.clone();
        }

        static {
            InsertEffectReadyStatus insertEffectReadyStatus = new InsertEffectReadyStatus("SUCCESS", 0);
            SUCCESS = insertEffectReadyStatus;
            InsertEffectReadyStatus insertEffectReadyStatus2 = new InsertEffectReadyStatus("FAIL", 1);
            FAIL = insertEffectReadyStatus2;
            InsertEffectReadyStatus insertEffectReadyStatus3 = new InsertEffectReadyStatus("WAITING", 2);
            WAITING = insertEffectReadyStatus3;
            InsertEffectReadyStatus[] insertEffectReadyStatusArr = {insertEffectReadyStatus, insertEffectReadyStatus2, insertEffectReadyStatus3};
            $VALUES = insertEffectReadyStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(insertEffectReadyStatusArr);
        }

        public static InsertEffectReadyStatus valueOf(String str) {
            return (InsertEffectReadyStatus) Enum.valueOf(InsertEffectReadyStatus.class, str);
        }

        public InsertEffectReadyStatus(String str, int i) {
        }
    }
}
