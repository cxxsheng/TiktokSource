package com.bytedance.android.ec.model.response.anchorv3;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SourceType[] $VALUES;
    public static final Companion Companion;
    public final long type;
    public static final SourceType TAOBAO = new SourceType("TAOBAO", 0, 1);
    public static final SourceType GAME = new SourceType("GAME", 1, 2);
    public static final SourceType EASY_GO = new SourceType("EASY_GO", 2, 3);
    public static final SourceType EASY_GO_SELECTED = new SourceType("EASY_GO_SELECTED", 3, 4);
    public static final SourceType TAOBAO_PHONE = new SourceType("TAOBAO_PHONE", 4, 5);
    public static final SourceType XIAO_DIAN = new SourceType("XIAO_DIAN", 5, 6);
    public static final SourceType TAOBAO_COMMAND = new SourceType("TAOBAO_COMMAND", 6, 7);
    public static final SourceType JINGDONG = new SourceType("JINGDONG", 7, 8);
    public static final SourceType KAOLA = new SourceType("KAOLA", 8, 9);
    public static final SourceType UNKNOWN = new SourceType("UNKNOWN", 9, -1);
    public static final SourceType LIVEROOM = new SourceType("LIVEROOM", 10, 10);

    public static final /* synthetic */ SourceType[] $values() {
        return new SourceType[]{TAOBAO, GAME, EASY_GO, EASY_GO_SELECTED, TAOBAO_PHONE, XIAO_DIAN, TAOBAO_COMMAND, JINGDONG, KAOLA, UNKNOWN, LIVEROOM};
    }

    public static EnumEntries<SourceType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final boolean isJDGood(long j) {
        return Companion.isJDGood(j);
    }

    @JvmStatic
    public static final boolean isKaolaGood(long j) {
        return Companion.isKaolaGood(j);
    }

    @JvmStatic
    public static final boolean isSelfGood(long j) {
        return Companion.isSelfGood(j);
    }

    @JvmStatic
    public static final boolean isTaobaoGood(long j) {
        return Companion.isTaobaoGood(j);
    }

    public final long getType() {
        return this.type;
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    static {
        SourceType[] sourceTypeArr$values = $values();
        $VALUES = sourceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(sourceTypeArr$values);
        Companion = new Companion();
    }

    public static final class Companion {
        @JvmStatic
        public final boolean isJDGood(long j) {
            if (j == SourceType.JINGDONG.getType()) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public final boolean isKaolaGood(long j) {
            if (j == SourceType.KAOLA.getType()) {
                return true;
            }
            return false;
        }

        public final boolean isLiveRoom(long j) {
            if (j == SourceType.LIVEROOM.getType()) {
                return true;
            }
            return false;
        }

        public final boolean isOtherTypeGood(long j) {
            return !contains(Long.valueOf(j));
        }

        public final boolean contains(Long l) {
            if (l == null) {
                return false;
            }
            for (SourceType sourceType : SourceType.values()) {
                if (sourceType.getType() == l.longValue()) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isMiniProgramGood(long j) {
            if (j != SourceType.JINGDONG.getType() && j != SourceType.KAOLA.getType()) {
                return false;
            }
            return true;
        }

        public final boolean isThirdParty(long j) {
            if (j != SourceType.EASY_GO_SELECTED.getType() && j != SourceType.XIAO_DIAN.getType()) {
                return true;
            }
            return false;
        }

        @JvmStatic
        public final boolean isSelfGood(long j) {
            if (j != SourceType.GAME.getType() && j != SourceType.EASY_GO.getType() && j != SourceType.EASY_GO_SELECTED.getType() && j != SourceType.XIAO_DIAN.getType()) {
                return false;
            }
            return true;
        }

        @JvmStatic
        public final boolean isTaobaoGood(long j) {
            if (j != SourceType.TAOBAO.getType() && j != SourceType.TAOBAO_PHONE.getType() && j != SourceType.TAOBAO_COMMAND.getType()) {
                return false;
            }
            return true;
        }
    }

    public static SourceType valueOf(String str) {
        return (SourceType) Enum.valueOf(SourceType.class, str);
    }

    public SourceType(String str, int i, long j) {
        this.type = j;
    }
}
