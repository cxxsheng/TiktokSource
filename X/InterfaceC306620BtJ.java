package X;

import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.playmode.SceneType;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.gson.JsonObject;
import java.util.List;

/* renamed from: X.0BtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC306620BtJ {
    C307460Buf Ce();

    void I(DataCenter dataCenter);

    void LLIIIZ(Object obj, SceneType sceneType);

    ILinkMicTeamFightInfo LLJLILLLLZIIL();

    void LLJLLIL(String str);

    TeamFightContext LLJZIJLIL();

    JsonObject LLLLZIL(JsonObject jsonObject);

    String LLZLLIL();

    C307460Buf Ua(String str, List list, long j);

    boolean a();

    boolean a4();

    void b0(JsonObject jsonObject);

    boolean ce();

    void ef(int i);

    boolean f4();

    C306680BtP h();

    boolean isTeamFightShowing();

    void updateTeamFightCamp(int i, int i2, long j, String str);
}
