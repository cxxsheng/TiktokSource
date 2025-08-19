package com.bytedance.android.format.live.message;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes46.dex */
public final class LiveVideoSEIMsgLiveContent {

    @SerializedName("content_id")
    public final String LIZ;

    @SerializedName("mode")
    public final int LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("loading")
    public final boolean LIZLLL;

    @SerializedName("msg_id")
    public final String LJ;

    @SerializedName("resp_for_msg_id")
    public final String LJFF;

    @SerializedName("trigger_type")
    public final int LJI;

    @SerializedName("is_desc_text")
    public final boolean LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LiveContentPresentMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LiveContentPresentMode[] $VALUES;
        public static final LiveContentPresentMode LiveContentPresentMode_SelfTalk;
        public final int mode = 1;

        public static EnumEntries<LiveContentPresentMode> getEntries() {
            return $ENTRIES;
        }

        public final int getMode() {
            return this.mode;
        }

        public static LiveContentPresentMode[] values() {
            return (LiveContentPresentMode[]) $VALUES.clone();
        }

        static {
            LiveContentPresentMode liveContentPresentMode = new LiveContentPresentMode();
            LiveContentPresentMode_SelfTalk = liveContentPresentMode;
            LiveContentPresentMode[] liveContentPresentModeArr = {liveContentPresentMode};
            $VALUES = liveContentPresentModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(liveContentPresentModeArr);
        }

        public static LiveContentPresentMode valueOf(String str) {
            return (LiveContentPresentMode) Enum.valueOf(LiveContentPresentMode.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LiveContentTriggerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LiveContentTriggerType[] $VALUES;
        public static final LiveContentTriggerType LiveContentTriggerType_Interrupt;
        public static final LiveContentTriggerType LiveContentTriggerType_Invalid;
        public static final LiveContentTriggerType LiveContentTriggerType_Next;
        public final int mode;

        public static EnumEntries<LiveContentTriggerType> getEntries() {
            return $ENTRIES;
        }

        public final int getMode() {
            return this.mode;
        }

        public static LiveContentTriggerType[] values() {
            return (LiveContentTriggerType[]) $VALUES.clone();
        }

        static {
            LiveContentTriggerType liveContentTriggerType = new LiveContentTriggerType("LiveContentTriggerType_Invalid", 0, 0);
            LiveContentTriggerType_Invalid = liveContentTriggerType;
            LiveContentTriggerType liveContentTriggerType2 = new LiveContentTriggerType("LiveContentTriggerType_Next", 1, 1);
            LiveContentTriggerType_Next = liveContentTriggerType2;
            LiveContentTriggerType liveContentTriggerType3 = new LiveContentTriggerType("LiveContentTriggerType_Interrupt", 2, 2);
            LiveContentTriggerType_Interrupt = liveContentTriggerType3;
            LiveContentTriggerType[] liveContentTriggerTypeArr = {liveContentTriggerType, liveContentTriggerType2, liveContentTriggerType3};
            $VALUES = liveContentTriggerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(liveContentTriggerTypeArr);
        }

        public static LiveContentTriggerType valueOf(String str) {
            return (LiveContentTriggerType) Enum.valueOf(LiveContentTriggerType.class, str);
        }

        public LiveContentTriggerType(String str, int i, int i2) {
            this.mode = i2;
        }
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LJII;
    }
}
