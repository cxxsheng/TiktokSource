package com.bytedance.android.live.recharge.platform.business.viewholder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class RechargeItem {

    public static final class CustomItem extends RechargeItem {
        public long LIZ;
        public long LIZIZ;
        public String LIZJ;
        public Mode LIZLLL;

        public CustomItem() {
            this(0);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes13.dex */
        public static final class Mode {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Mode[] $VALUES;
            public static final Mode DIAMOND;
            public static final Mode INPUT;

            public static EnumEntries<Mode> getEntries() {
                return $ENTRIES;
            }

            public static Mode[] values() {
                return (Mode[]) $VALUES.clone();
            }

            static {
                Mode mode = new Mode("INPUT", 0);
                INPUT = mode;
                Mode mode2 = new Mode("DIAMOND", 1);
                DIAMOND = mode2;
                Mode[] modeArr = {mode, mode2};
                $VALUES = modeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
            }

            public static Mode valueOf(String str) {
                return (Mode) Enum.valueOf(Mode.class, str);
            }

            public Mode(String str, int i) {
            }
        }

        public CustomItem(int i) {
            Mode mode = Mode.INPUT;
            Intrinsics.checkNotNullParameter(mode, "mode");
            this.LIZ = 0L;
            this.LIZIZ = 100L;
            this.LIZJ = "";
            this.LIZLLL = mode;
        }
    }
}
