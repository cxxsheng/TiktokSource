package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.launcher.PkAnchorLauncher;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.livesdk.link.model.IAudioPunishInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.IBattleStatsMeta;
import com.bytedance.android.livesdk.link.model.IBattleTitleConfig;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IBreakthroughConfig;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.16lg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20912116lg {
    int Aa0();

    MutableLiveData<Long> BJ();

    C20917316mW DA0();

    boolean FM();

    boolean Gh0();

    MutableLiveData Ia0();

    AbstractC20915216mB Jb0();

    long LJJJJLL();

    boolean LJJLI();

    boolean LLLF();

    IBreakthroughConfig MU();

    IBattleTitleConfig NU0();

    boolean Np0(boolean z);

    boolean OJ0(String str);

    boolean OQ0();

    MutableLiveData<IAudioPunishInfo> Oa1();

    AbstractC20930516oe Ov0();

    String TD();

    LiveData<String> Tf();

    long Tn();

    MutableLiveData<Boolean> V00();

    IBreakthroughInfo XW0();

    IBattleShellConfig Xj();

    IBattleConfigSetting Xr0();

    boolean ZS();

    MutableLiveData cP0();

    Map<String, PkBaseResult> dE();

    C20959116tG dc1();

    LiveData<String> getBattleEffectInfo();

    InterfaceC20910516lQ getBattleSettings();

    LiveData<IBattleStatsMeta> getBattleStatsMeta();

    Map<String, String> getCommonLogParams();

    String getFlexActivityId();

    MutableLiveData getTeamMode();

    C20919516ms getTitleConfig();

    Map<String, IBattleUserInfo> getUserInfoMap();

    IVoteSetting getVoteSetting();

    boolean hm();

    String i80();

    Map<String, Long> j0();

    AbstractC20915216mB kT0();

    Map<String, String> kj0();

    long lM();

    LiveData<AbstractC20930516oe> n61();

    int oJ();

    boolean oz0();

    @Deprecated(message = "逐步弃用，用BattlePlayMode判断玩法")
    PkBaseDataContext.PKModType pB0();

    List<String> q30();

    boolean qi();

    int ql0();

    IBattleTitleConfig qv0();

    MutableLiveData ry0();

    int tz0();

    long u91();

    LiveData<String> v20();

    long x61();

    boolean xf1();

    LiveData<C20965616uJ> y6();

    PkAnchorLauncher zk1();
}
