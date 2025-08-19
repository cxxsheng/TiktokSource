package com.bytedance.android.livesdk.link.model;

import X.C268380AWz;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IProfitGameStatusMessage extends InterfaceC21248217yn<IProfitGameStatusMessageBridget>, IProfitGameStatusMessageBridget {
    public static final C268380AWz Companion = C268380AWz.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getAnchorOpenId();

    IBaseStreamUrl getAndStreamUrl();

    String getAppId();

    int getBizEndReasonType();

    int getBizType();

    long getChannelId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget, X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    String getGameExtra();

    Long getGameId();

    int getGameStatus();

    long getGameType();

    String getInitParam();

    Long getLinkGameId();

    String getLinkerExtra();

    int getPushStreamType();

    String getRoomId();

    boolean getServerRtcStream();

    IBaseStreamUrl getStreamUrl();

    Map<String, String> getTrackInfo();

    void setAnchorOpenId(String str);

    void setAndStreamUrl(IBaseStreamUrl iBaseStreamUrl);

    void setAppId(String str);

    void setBizEndReasonType(int i);

    void setBizType(int i);

    void setChannelId(long j);

    @Override // com.bytedance.android.livesdk.link.model.bridge.IProfitGameStatusMessageBridget
    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setGameExtra(String str);

    void setGameId(Long l);

    void setGameStatus(int i);

    void setGameType(long j);

    void setInitParam(String str);

    void setLinkGameId(Long l);

    void setLinkerExtra(String str);

    void setPushStreamType(int i);

    void setRoomId(String str);

    void setServerRtcStream(boolean z);

    void setStreamUrl(IBaseStreamUrl iBaseStreamUrl);

    void setTrackInfo(Map<String, String> map);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class GameStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GameStatus[] $VALUES;
        public static final GameStatus AppFinish;
        public static final GameStatus AppStart;
        public static final GameStatus BizEnd;
        public static final GameStatus BizStart;
        public static final GameStatus Default;
        public static final GameStatus GameFinish;
        public static final GameStatus GameStart;

        public static EnumEntries<GameStatus> getEntries() {
            return $ENTRIES;
        }

        public static GameStatus[] values() {
            return (GameStatus[]) $VALUES.clone();
        }

        static {
            GameStatus gameStatus = new GameStatus("Default", 0);
            Default = gameStatus;
            GameStatus gameStatus2 = new GameStatus("BizStart", 1);
            BizStart = gameStatus2;
            GameStatus gameStatus3 = new GameStatus("BizEnd", 2);
            BizEnd = gameStatus3;
            GameStatus gameStatus4 = new GameStatus("AppStart", 3);
            AppStart = gameStatus4;
            GameStatus gameStatus5 = new GameStatus("AppFinish", 4);
            AppFinish = gameStatus5;
            GameStatus gameStatus6 = new GameStatus("GameStart", 5);
            GameStart = gameStatus6;
            GameStatus gameStatus7 = new GameStatus("GameFinish", 6);
            GameFinish = gameStatus7;
            GameStatus[] gameStatusArr = {gameStatus, gameStatus2, gameStatus3, gameStatus4, gameStatus5, gameStatus6, gameStatus7};
            $VALUES = gameStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameStatusArr);
        }

        public static GameStatus valueOf(String str) {
            return (GameStatus) Enum.valueOf(GameStatus.class, str);
        }

        public GameStatus(String str, int i) {
        }
    }
}
