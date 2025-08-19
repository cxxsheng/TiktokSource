package com.bytedance.android.livesdk.gift.model;

import X.C264960AJv;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IGiftExposureAnimInfo extends FlexModel<IGiftExposureAnimInfo> {
    public static final C264960AJv Companion = C264960AJv.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getAssetUrl();

    String getFrequencyKey();

    int getInterval();

    Long getShowTime();

    void setAssetUrl(IImageModel iImageModel);

    void setFrequencyKey(String str);

    void setInterval(int i);

    void setShowTime(Long l);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FreqCtlIntervalEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FreqCtlIntervalEnum[] $VALUES;
        public static final FreqCtlIntervalEnum FreqCtlIntervalEnumDay;
        public static final FreqCtlIntervalEnum FreqCtlIntervalEnumMonth;
        public static final FreqCtlIntervalEnum FreqCtlIntervalEnumUnknown;
        public static final FreqCtlIntervalEnum FreqCtlIntervalEnumWeek;
        public static final FreqCtlIntervalEnum FreqCtlIntervalEnumYear;
        public int value;

        public static EnumEntries<FreqCtlIntervalEnum> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static FreqCtlIntervalEnum[] values() {
            return (FreqCtlIntervalEnum[]) $VALUES.clone();
        }

        static {
            FreqCtlIntervalEnum freqCtlIntervalEnum = new FreqCtlIntervalEnum("FreqCtlIntervalEnumUnknown", 0, 0);
            FreqCtlIntervalEnumUnknown = freqCtlIntervalEnum;
            FreqCtlIntervalEnum freqCtlIntervalEnum2 = new FreqCtlIntervalEnum("FreqCtlIntervalEnumDay", 1, 1);
            FreqCtlIntervalEnumDay = freqCtlIntervalEnum2;
            FreqCtlIntervalEnum freqCtlIntervalEnum3 = new FreqCtlIntervalEnum("FreqCtlIntervalEnumWeek", 2, 2);
            FreqCtlIntervalEnumWeek = freqCtlIntervalEnum3;
            FreqCtlIntervalEnum freqCtlIntervalEnum4 = new FreqCtlIntervalEnum("FreqCtlIntervalEnumMonth", 3, 3);
            FreqCtlIntervalEnumMonth = freqCtlIntervalEnum4;
            FreqCtlIntervalEnum freqCtlIntervalEnum5 = new FreqCtlIntervalEnum("FreqCtlIntervalEnumYear", 4, 4);
            FreqCtlIntervalEnumYear = freqCtlIntervalEnum5;
            FreqCtlIntervalEnum[] freqCtlIntervalEnumArr = {freqCtlIntervalEnum, freqCtlIntervalEnum2, freqCtlIntervalEnum3, freqCtlIntervalEnum4, freqCtlIntervalEnum5};
            $VALUES = freqCtlIntervalEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(freqCtlIntervalEnumArr);
        }

        public final void setValue(int i) {
            this.value = i;
        }

        public static FreqCtlIntervalEnum valueOf(String str) {
            return (FreqCtlIntervalEnum) Enum.valueOf(FreqCtlIntervalEnum.class, str);
        }

        public FreqCtlIntervalEnum(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
