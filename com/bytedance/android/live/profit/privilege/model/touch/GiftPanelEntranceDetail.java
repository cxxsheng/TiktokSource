package com.bytedance.android.live.profit.privilege.model.touch;

import X.C21206917s8;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface GiftPanelEntranceDetail extends FlexModel<GiftPanelEntranceDetail> {
    public static final C21206917s8 Companion = C21206917s8.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    List<RichText> getAwardTips();

    IImageModel getBubbleBackgroundImg();

    List<RichText> getBubbleText();

    String getBubbleUrl();

    DynamicInfo getDynamicInfo();

    Map<String, String> getExtra();

    LightInfo getLightInfo();

    List<RichText> getPanelDetail();

    String getPanelUrl();

    void setAwardTips(List<? extends RichText> list);

    void setBubbleBackgroundImg(IImageModel iImageModel);

    void setBubbleText(List<? extends RichText> list);

    void setBubbleUrl(String str);

    void setDynamicInfo(DynamicInfo dynamicInfo);

    void setExtra(Map<String, String> map);

    void setLightInfo(LightInfo lightInfo);

    void setPanelDetail(List<? extends RichText> list);

    void setPanelUrl(String str);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class RichTextType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RichTextType[] $VALUES;
        public static final RichTextType RichTextTypeImg;
        public static final RichTextType RichTextTypeText;
        public static final RichTextType RichTextTypeUnknown;
        public final int value;

        public static EnumEntries<RichTextType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static RichTextType[] values() {
            return (RichTextType[]) $VALUES.clone();
        }

        static {
            RichTextType richTextType = new RichTextType("RichTextTypeUnknown", 0, 0);
            RichTextTypeUnknown = richTextType;
            RichTextType richTextType2 = new RichTextType("RichTextTypeText", 1, 1);
            RichTextTypeText = richTextType2;
            RichTextType richTextType3 = new RichTextType("RichTextTypeImg", 2, 2);
            RichTextTypeImg = richTextType3;
            RichTextType[] richTextTypeArr = {richTextType, richTextType2, richTextType3};
            $VALUES = richTextTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(richTextTypeArr);
        }

        public static RichTextType valueOf(String str) {
            return (RichTextType) Enum.valueOf(RichTextType.class, str);
        }

        public RichTextType(String str, int i, int i2) {
            this.value = i2;
        }
    }
}
