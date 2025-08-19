package com.bytedance.android.livesdk.link.model;

import X.C268340AWv;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IBattleRivalTag extends FlexModel<IBattleRivalTag> {
    public static final C268340AWv Companion = C268340AWv.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBackgroundImage();

    String getContent();

    String getFontColor();

    IImageModel getIconImage();

    String getTagDesc();

    int getTagType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TagType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TagType[] $VALUES;
        public static final TagType TypeDefault;
        public static final TagType TypeFollow;
        public static final TagType TypeOftenBattleWithMe;
        public static final TagType TypePower;
        public static final TagType TypeRank;
        public static final TagType TypeRelation;
        public static final TagType TypeRoomContent;

        public static EnumEntries<TagType> getEntries() {
            return $ENTRIES;
        }

        public static TagType[] values() {
            return (TagType[]) $VALUES.clone();
        }

        static {
            TagType tagType = new TagType("TypeDefault", 0);
            TypeDefault = tagType;
            TagType tagType2 = new TagType("TypeRank", 1);
            TypeRank = tagType2;
            TagType tagType3 = new TagType("TypeFollow", 2);
            TypeFollow = tagType3;
            TagType tagType4 = new TagType("TypeRoomContent", 3);
            TypeRoomContent = tagType4;
            TagType tagType5 = new TagType("TypeOftenBattleWithMe", 4);
            TypeOftenBattleWithMe = tagType5;
            TagType tagType6 = new TagType("TypeRelation", 5);
            TypeRelation = tagType6;
            TagType tagType7 = new TagType("TypePower", 6);
            TypePower = tagType7;
            TagType[] tagTypeArr = {tagType, tagType2, tagType3, tagType4, tagType5, tagType6, tagType7};
            $VALUES = tagTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
        }

        public static TagType valueOf(String str) {
            return (TagType) Enum.valueOf(TagType.class, str);
        }

        public TagType(String str, int i) {
        }
    }
}
