package com.bytedance.android.livesdk.link.model;

import X.C2500809kJ;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPKIconBubble extends FlexModel<IPKIconBubble> {
    public static final C2500809kJ Companion = C2500809kJ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getActivityType();

    int getBubbleType();

    IImageModel getDisplayIcon();

    IText getDisplayTest();

    String getSchema();

    long getShowCount();

    long getShowTime();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class PKIconBubbleType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PKIconBubbleType[] $VALUES;
        public static final PKIconBubbleType PKIconBubbleCommon;
        public static final PKIconBubbleType PKIconBubbleTypeDefault;
        public static final PKIconBubbleType PKIconBubbleTypeFateMatch;
        public static final PKIconBubbleType PKIconBubbleTypeNewAnchor;
        public static final PKIconBubbleType PKIconBubbleTypeStarActivity;

        public static EnumEntries<PKIconBubbleType> getEntries() {
            return $ENTRIES;
        }

        public static PKIconBubbleType[] values() {
            return (PKIconBubbleType[]) $VALUES.clone();
        }

        static {
            PKIconBubbleType pKIconBubbleType = new PKIconBubbleType("PKIconBubbleTypeDefault", 0);
            PKIconBubbleTypeDefault = pKIconBubbleType;
            PKIconBubbleType pKIconBubbleType2 = new PKIconBubbleType("PKIconBubbleTypeStarActivity", 1);
            PKIconBubbleTypeStarActivity = pKIconBubbleType2;
            PKIconBubbleType pKIconBubbleType3 = new PKIconBubbleType("PKIconBubbleTypeFateMatch", 2);
            PKIconBubbleTypeFateMatch = pKIconBubbleType3;
            PKIconBubbleType pKIconBubbleType4 = new PKIconBubbleType("PKIconBubbleTypeNewAnchor", 3);
            PKIconBubbleTypeNewAnchor = pKIconBubbleType4;
            PKIconBubbleType pKIconBubbleType5 = new PKIconBubbleType("PKIconBubbleCommon", 4);
            PKIconBubbleCommon = pKIconBubbleType5;
            PKIconBubbleType[] pKIconBubbleTypeArr = {pKIconBubbleType, pKIconBubbleType2, pKIconBubbleType3, pKIconBubbleType4, pKIconBubbleType5};
            $VALUES = pKIconBubbleTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pKIconBubbleTypeArr);
        }

        public static PKIconBubbleType valueOf(String str) {
            return (PKIconBubbleType) Enum.valueOf(PKIconBubbleType.class, str);
        }

        public PKIconBubbleType(String str, int i) {
        }
    }
}
