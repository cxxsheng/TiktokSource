package X;

import com.bytedance.android.livesdk.link.model.IBattleBarConfig;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;

/* renamed from: X.16lQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20910516lQ {
    IBattleBarConfig getBarConfig();

    IBattleConfigSetting getBattleConfigSetting();

    long getBattleId();

    int getBattleType();

    long getChannelId();

    boolean getDisplayLastResult();

    long getDuration();

    int getInviteType();

    String getLynxData();

    long getMatchType();

    int getMode();

    boolean getNeedCloseLinkmic();

    IBattleTitleConfig getPunishConfig();

    long getPunishDuration();

    boolean getPunishOptimizeOn();

    long getPunishStartTimeMs();

    long getStartTimeMs();

    long getStatusDisplayDuration();

    long getStealTowerDuration();

    String getTheme();

    IBattleTitleConfig getTitleConfig();

    long get_bloodDisplayDuration();

    void setPunishDuration(long j);
}
