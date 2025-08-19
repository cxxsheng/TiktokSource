package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IRoomLinkerContent;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.16qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20944516qu {
    IVoteSetting Cb();

    IRoom K9();

    String LIZ();

    String LJJJJZ();

    String LLLFF();

    IBaseUser R3();

    boolean S3();

    boolean T3();

    boolean U3();

    boolean V3();

    String W3();

    boolean X3();

    boolean Y3();

    int Z2();

    IUserVersionInfo Z3();

    C20916416mN a4();

    ArrayList<IBattleRivalTag> b4();

    boolean c4();

    IBattleConfigSetting getBattleConfigSetting();

    List<String> getCannotPkAnchorIds();

    long getChannelID();

    int getDuration();

    String getGameAppId();

    int getInviteType();

    boolean getInviteeWithAudience();

    boolean getInviterWithAudience();

    Map<Long, IRoomLinkerContent> getLinkerContentMap();

    int getMatchType();

    String getRtcInfo();

    String getTheme();
}
