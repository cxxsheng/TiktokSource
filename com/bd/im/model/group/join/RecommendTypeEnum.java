package com.bd.im.model.group.join;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class RecommendTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecommendTypeEnum[] $VALUES;
    public static final RecommendTypeEnum GAO_KAO_RECOMMEND;
    public static final RecommendTypeEnum GUIDE_CREATE_FIRST_GROUP_RECOMMEND;
    public static final RecommendTypeEnum MENTION_RECOMMEND_CREATE_GROUP;
    public static final RecommendTypeEnum RECOMMEND_CREATE_SCHOOL_GROUP;
    public static final RecommendTypeEnum SCHOOL_RECOMMEND;
    public static final RecommendTypeEnum SOCIAL_NETWORK_BY_ALGORITHM_GROUP;
    public final int value;

    public static EnumEntries<RecommendTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RecommendTypeEnum[] values() {
        return (RecommendTypeEnum[]) $VALUES.clone();
    }

    static {
        RecommendTypeEnum recommendTypeEnum = new RecommendTypeEnum("SCHOOL_RECOMMEND", 0, 1);
        SCHOOL_RECOMMEND = recommendTypeEnum;
        RecommendTypeEnum recommendTypeEnum2 = new RecommendTypeEnum("GAO_KAO_RECOMMEND", 1, 2);
        GAO_KAO_RECOMMEND = recommendTypeEnum2;
        RecommendTypeEnum recommendTypeEnum3 = new RecommendTypeEnum("GUIDE_CREATE_FIRST_GROUP_RECOMMEND", 2, 3);
        GUIDE_CREATE_FIRST_GROUP_RECOMMEND = recommendTypeEnum3;
        RecommendTypeEnum recommendTypeEnum4 = new RecommendTypeEnum("RECOMMEND_CREATE_SCHOOL_GROUP", 3, 4);
        RECOMMEND_CREATE_SCHOOL_GROUP = recommendTypeEnum4;
        RecommendTypeEnum recommendTypeEnum5 = new RecommendTypeEnum("MENTION_RECOMMEND_CREATE_GROUP", 4, 5);
        MENTION_RECOMMEND_CREATE_GROUP = recommendTypeEnum5;
        RecommendTypeEnum recommendTypeEnum6 = new RecommendTypeEnum("SOCIAL_NETWORK_BY_ALGORITHM_GROUP", 5, 8);
        SOCIAL_NETWORK_BY_ALGORITHM_GROUP = recommendTypeEnum6;
        RecommendTypeEnum[] recommendTypeEnumArr = {recommendTypeEnum, recommendTypeEnum2, recommendTypeEnum3, recommendTypeEnum4, recommendTypeEnum5, recommendTypeEnum6};
        $VALUES = recommendTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recommendTypeEnumArr);
    }

    public static RecommendTypeEnum valueOf(String str) {
        return (RecommendTypeEnum) Enum.valueOf(RecommendTypeEnum.class, str);
    }

    public RecommendTypeEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
