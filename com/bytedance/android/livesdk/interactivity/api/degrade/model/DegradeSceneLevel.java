package com.bytedance.android.livesdk.interactivity.api.degrade.model;

import X.C1609810rsu;
import X.C1609820rsv;
import X.C1609830rsw;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface DegradeSceneLevel {
    String logName();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlatformFlowLikeDegradeLevel implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlatformFlowLikeDegradeLevel[] $VALUES;
        public static final C1609810rsu Companion;
        public static final PlatformFlowLikeDegradeLevel LEVEL_ONE;
        public static final PlatformFlowLikeDegradeLevel LEVEL_THREE;
        public static final PlatformFlowLikeDegradeLevel LEVEL_TWO;
        public final int level;

        public static EnumEntries<PlatformFlowLikeDegradeLevel> getEntries() {
            return $ENTRIES;
        }

        public final int getLevel() {
            return this.level;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static PlatformFlowLikeDegradeLevel[] values() {
            return (PlatformFlowLikeDegradeLevel[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.0rsu] */
        static {
            PlatformFlowLikeDegradeLevel platformFlowLikeDegradeLevel = new PlatformFlowLikeDegradeLevel("LEVEL_ONE", 0, 1);
            LEVEL_ONE = platformFlowLikeDegradeLevel;
            PlatformFlowLikeDegradeLevel platformFlowLikeDegradeLevel2 = new PlatformFlowLikeDegradeLevel("LEVEL_TWO", 1, 2);
            LEVEL_TWO = platformFlowLikeDegradeLevel2;
            PlatformFlowLikeDegradeLevel platformFlowLikeDegradeLevel3 = new PlatformFlowLikeDegradeLevel("LEVEL_THREE", 2, 3);
            LEVEL_THREE = platformFlowLikeDegradeLevel3;
            PlatformFlowLikeDegradeLevel[] platformFlowLikeDegradeLevelArr = {platformFlowLikeDegradeLevel, platformFlowLikeDegradeLevel2, platformFlowLikeDegradeLevel3};
            $VALUES = platformFlowLikeDegradeLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(platformFlowLikeDegradeLevelArr);
            Companion = new Object() { // from class: X.0rsu
            };
        }

        public static PlatformFlowLikeDegradeLevel valueOf(String str) {
            return (PlatformFlowLikeDegradeLevel) Enum.valueOf(PlatformFlowLikeDegradeLevel.class, str);
        }

        public PlatformFlowLikeDegradeLevel(String str, int i, int i2) {
            this.level = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PlatformTapLikeDegradeLevel implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PlatformTapLikeDegradeLevel[] $VALUES;
        public static final C1609820rsv Companion;
        public static final PlatformTapLikeDegradeLevel LEVEL_ONE;
        public static final PlatformTapLikeDegradeLevel LEVEL_TWO;
        public final int level;

        public static EnumEntries<PlatformTapLikeDegradeLevel> getEntries() {
            return $ENTRIES;
        }

        public final int getLevel() {
            return this.level;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static PlatformTapLikeDegradeLevel[] values() {
            return (PlatformTapLikeDegradeLevel[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [X.0rsv] */
        static {
            PlatformTapLikeDegradeLevel platformTapLikeDegradeLevel = new PlatformTapLikeDegradeLevel("LEVEL_ONE", 0, 1);
            LEVEL_ONE = platformTapLikeDegradeLevel;
            PlatformTapLikeDegradeLevel platformTapLikeDegradeLevel2 = new PlatformTapLikeDegradeLevel("LEVEL_TWO", 1, 2);
            LEVEL_TWO = platformTapLikeDegradeLevel2;
            PlatformTapLikeDegradeLevel[] platformTapLikeDegradeLevelArr = {platformTapLikeDegradeLevel, platformTapLikeDegradeLevel2};
            $VALUES = platformTapLikeDegradeLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(platformTapLikeDegradeLevelArr);
            Companion = new Object() { // from class: X.0rsv
            };
        }

        public static PlatformTapLikeDegradeLevel valueOf(String str) {
            return (PlatformTapLikeDegradeLevel) Enum.valueOf(PlatformTapLikeDegradeLevel.class, str);
        }

        public PlatformTapLikeDegradeLevel(String str, int i, int i2) {
            this.level = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AudienceExpLevel implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AudienceExpLevel[] $VALUES;
        public static final AudienceExpLevel Degrade;
        public static final AudienceExpLevel Enhance;
        public static final AudienceExpLevel Normal;

        public static EnumEntries<AudienceExpLevel> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static AudienceExpLevel[] values() {
            return (AudienceExpLevel[]) $VALUES.clone();
        }

        static {
            AudienceExpLevel audienceExpLevel = new AudienceExpLevel("Normal", 0);
            Normal = audienceExpLevel;
            AudienceExpLevel audienceExpLevel2 = new AudienceExpLevel("Degrade", 1);
            Degrade = audienceExpLevel2;
            AudienceExpLevel audienceExpLevel3 = new AudienceExpLevel("Enhance", 2);
            Enhance = audienceExpLevel3;
            AudienceExpLevel[] audienceExpLevelArr = {audienceExpLevel, audienceExpLevel2, audienceExpLevel3};
            $VALUES = audienceExpLevelArr;
            $ENTRIES = EnumEntriesKt.enumEntries(audienceExpLevelArr);
        }

        public static AudienceExpLevel valueOf(String str) {
            return (AudienceExpLevel) Enum.valueOf(AudienceExpLevel.class, str);
        }

        public AudienceExpLevel(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Default implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Default[] $VALUES;
        public static final Default NONE;

        public static EnumEntries<Default> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static Default[] values() {
            return (Default[]) $VALUES.clone();
        }

        static {
            Default r2 = new Default();
            NONE = r2;
            Default[] defaultArr = {r2};
            $VALUES = defaultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(defaultArr);
        }

        public static Default valueOf(String str) {
            return (Default) Enum.valueOf(Default.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Ecom implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Ecom[] $VALUES;
        public static final Ecom HAPPEN;

        public static EnumEntries<Ecom> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static Ecom[] values() {
            return (Ecom[]) $VALUES.clone();
        }

        static {
            Ecom ecom = new Ecom();
            HAPPEN = ecom;
            Ecom[] ecomArr = {ecom};
            $VALUES = ecomArr;
            $ENTRIES = EnumEntriesKt.enumEntries(ecomArr);
        }

        public static Ecom valueOf(String str) {
            return (Ecom) Enum.valueOf(Ecom.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EnterRoomDuration implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnterRoomDuration[] $VALUES;
        public static final EnterRoomDuration InEnterRoomDuration;
        public static final EnterRoomDuration OutEnterRoomDuration;

        public static EnumEntries<EnterRoomDuration> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static EnterRoomDuration[] values() {
            return (EnterRoomDuration[]) $VALUES.clone();
        }

        static {
            EnterRoomDuration enterRoomDuration = new EnterRoomDuration("InEnterRoomDuration", 0);
            InEnterRoomDuration = enterRoomDuration;
            EnterRoomDuration enterRoomDuration2 = new EnterRoomDuration("OutEnterRoomDuration", 1);
            OutEnterRoomDuration = enterRoomDuration2;
            EnterRoomDuration[] enterRoomDurationArr = {enterRoomDuration, enterRoomDuration2};
            $VALUES = enterRoomDurationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enterRoomDurationArr);
        }

        public static EnterRoomDuration valueOf(String str) {
            return (EnterRoomDuration) Enum.valueOf(EnterRoomDuration.class, str);
        }

        public EnterRoomDuration(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Game implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Game[] $VALUES;
        public static final Game HAPPEN;

        public static EnumEntries<Game> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static Game[] values() {
            return (Game[]) $VALUES.clone();
        }

        static {
            Game game = new Game();
            HAPPEN = game;
            Game[] gameArr = {game};
            $VALUES = gameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameArr);
        }

        public static Game valueOf(String str) {
            return (Game) Enum.valueOf(Game.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LowPerformancePhone implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LowPerformancePhone[] $VALUES;
        public static final LowPerformancePhone HAPPEN;

        public static EnumEntries<LowPerformancePhone> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static LowPerformancePhone[] values() {
            return (LowPerformancePhone[]) $VALUES.clone();
        }

        static {
            LowPerformancePhone lowPerformancePhone = new LowPerformancePhone();
            HAPPEN = lowPerformancePhone;
            LowPerformancePhone[] lowPerformancePhoneArr = {lowPerformancePhone};
            $VALUES = lowPerformancePhoneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lowPerformancePhoneArr);
        }

        public static LowPerformancePhone valueOf(String str) {
            return (LowPerformancePhone) Enum.valueOf(LowPerformancePhone.class, str);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PerformanceFrame implements DegradeSceneLevel {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PerformanceFrame[] $VALUES;
        public static final PerformanceFrame ANCHOR_OVERHEAT;
        public static final PerformanceFrame CLOSE;
        public static final PerformanceFrame LEVEL_ONE;
        public static final PerformanceFrame LEVEL_TWO;
        public static final PerformanceFrame LOW_BATTERY;

        public static EnumEntries<PerformanceFrame> getEntries() {
            return $ENTRIES;
        }

        @Override // com.bytedance.android.livesdk.interactivity.api.degrade.model.DegradeSceneLevel
        public String logName() {
            return C1609830rsw.LIZ(this);
        }

        public static PerformanceFrame[] values() {
            return (PerformanceFrame[]) $VALUES.clone();
        }

        static {
            PerformanceFrame performanceFrame = new PerformanceFrame("LEVEL_ONE", 0);
            LEVEL_ONE = performanceFrame;
            PerformanceFrame performanceFrame2 = new PerformanceFrame("LEVEL_TWO", 1);
            LEVEL_TWO = performanceFrame2;
            PerformanceFrame performanceFrame3 = new PerformanceFrame("LOW_BATTERY", 2);
            LOW_BATTERY = performanceFrame3;
            PerformanceFrame performanceFrame4 = new PerformanceFrame("ANCHOR_OVERHEAT", 3);
            ANCHOR_OVERHEAT = performanceFrame4;
            PerformanceFrame performanceFrame5 = new PerformanceFrame("CLOSE", 4);
            CLOSE = performanceFrame5;
            PerformanceFrame[] performanceFrameArr = {performanceFrame, performanceFrame2, performanceFrame3, performanceFrame4, performanceFrame5};
            $VALUES = performanceFrameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(performanceFrameArr);
        }

        public static PerformanceFrame valueOf(String str) {
            return (PerformanceFrame) Enum.valueOf(PerformanceFrame.class, str);
        }

        public PerformanceFrame(String str, int i) {
        }
    }
}
