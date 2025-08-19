package com.bytedance.android.livesdk.link.model;

import X.C0AUA;
import X.C267710AUk;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRivalExtraInfo extends FlexModel<IRivalExtraInfo> {
    public static final C267710AUk Companion = C267710AUk.LIZ;

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IGameInfo extends FlexModel<IGameInfo> {
        public static final C0AUA Companion = C0AUA.LIZ;

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        String getGameName();

        String getGameText();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorBattleUserSettings getAnchorBattleSetting();

    int getAnchorLayer();

    IAnchorLinkmicUserSettings getAnchorLinkmicUserSettings();

    IGameInfo getGameInfo();

    String getLabel();

    ILinkerInfo getLinkerInfo();

    String getRecommendInfo();

    int getServerInviteType();

    String getSignExtra();

    String getText();

    int getText_type();

    long getVideoShowScore();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class TextType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TextType[] $VALUES;
        public static final TextType CurRoomFanTicket;
        public static final TextType Distance;
        public static final TextType DistanceCity;
        public static final TextType TextTypeUnknown;
        public static final TextType TotalDiamondCount;

        public static EnumEntries<TextType> getEntries() {
            return $ENTRIES;
        }

        public static TextType[] values() {
            return (TextType[]) $VALUES.clone();
        }

        static {
            TextType textType = new TextType("TextTypeUnknown", 0);
            TextTypeUnknown = textType;
            TextType textType2 = new TextType("CurRoomFanTicket", 1);
            CurRoomFanTicket = textType2;
            TextType textType3 = new TextType("TotalDiamondCount", 2);
            TotalDiamondCount = textType3;
            TextType textType4 = new TextType("Distance", 3);
            Distance = textType4;
            TextType textType5 = new TextType("DistanceCity", 4);
            DistanceCity = textType5;
            TextType[] textTypeArr = {textType, textType2, textType3, textType4, textType5};
            $VALUES = textTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(textTypeArr);
        }

        public static TextType valueOf(String str) {
            return (TextType) Enum.valueOf(TextType.class, str);
        }

        public TextType(String str, int i) {
        }
    }
}
