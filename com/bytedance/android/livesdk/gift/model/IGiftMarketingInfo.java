package com.bytedance.android.livesdk.gift.model;

import X.C0AKX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IGiftMarketingInfo extends FlexModel<IGiftMarketingInfo> {
    public static final C0AKX Companion = C0AKX.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getBuffMergeType();

    IGiftMarketingBtn getGiftMarketingButton();

    IImageModel getIcon();

    IImageModel getJumpIcon();

    int getLeftCount();

    List<IRichText> getMainTitle();

    String getMainTitleAfterMission();

    IImageModel getMainTitleImg();

    String getMarketingType();

    List<Long> getRelatedGiftIds();

    String getSubMarketingType();

    String getSubTitle();

    String getSubTitleSchema();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BuffMergeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BuffMergeType[] $VALUES;
        public static final BuffMergeType Both;
        public static final BuffMergeType OnlyBuff;
        public static final BuffMergeType OnlyMarketing;
        public int value;

        public static EnumEntries<BuffMergeType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static BuffMergeType[] values() {
            return (BuffMergeType[]) $VALUES.clone();
        }

        static {
            BuffMergeType buffMergeType = new BuffMergeType("OnlyBuff", 0, 0);
            OnlyBuff = buffMergeType;
            BuffMergeType buffMergeType2 = new BuffMergeType("OnlyMarketing", 1, 1);
            OnlyMarketing = buffMergeType2;
            BuffMergeType buffMergeType3 = new BuffMergeType("Both", 2, 2);
            Both = buffMergeType3;
            BuffMergeType[] buffMergeTypeArr = {buffMergeType, buffMergeType2, buffMergeType3};
            $VALUES = buffMergeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(buffMergeTypeArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static BuffMergeType valueOf(String str) {
            return (BuffMergeType) Enum.valueOf(BuffMergeType.class, str);
        }

        public BuffMergeType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
