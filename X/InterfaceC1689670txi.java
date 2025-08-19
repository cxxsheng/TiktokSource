package X;

import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.DashPlayInfo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;

/* renamed from: X.0txi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1689670txi extends InterfaceC1685740trN {
    ManualResolution LJI();

    int LJIILJJIL();

    float LJIJI();

    SimVideoUrlModel LJJII();

    boolean LJJIIJ(String str, String str2);

    int LJJIIZI();

    boolean LJJLIIIIJ();

    boolean LJJLL();

    DashPlayInfo LJLJJLL();

    String LJZI();

    long LLIILZL();

    boolean LLIZLLLIL(String str);

    long getCurrentPosition();

    IResolution getCurrentResolution();

    String getPlayerVersion();

    float getSpeed();

    String getTraceId();

    ISimPlayer.IVideoInfoProvider getVideoInfoProvider();

    boolean isLoop();

    boolean isMute();
}
