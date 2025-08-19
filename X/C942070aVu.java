package X;

import android.widget.FrameLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntLivePlayer;
import com.ss.android.ugc.aweme.lvideo.theater.newui.player.EntVideoPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942070aVu {
    public static AbstractC942050aVs LIZ(Object playerData, FrameLayout viewContainer) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        boolean z = playerData instanceof Aweme;
        if (z && (aweme = (Aweme) playerData) != null) {
            AwemeService.LJIJI().LLIIIZ(aweme);
        }
        if (playerData instanceof Episode) {
            C942010aVo c942010aVo = new C942010aVo();
            c942010aVo.LJFF(playerData, viewContainer);
            ALog.d("ent_mix_player", "createEntPlayer episode player");
            return c942010aVo;
        }
        if (playerData instanceof Room) {
            EntLivePlayer entLivePlayer = new EntLivePlayer();
            try {
                entLivePlayer.LJFF(playerData, viewContainer);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.pl.fac.EntPlayerFactory", "createEntPlayer", "java/lang/Exception", ProfileManager.VERSION);
                ALog.d("ent_mix_player", e.getMessage());
            }
            ALog.d("ent_mix_player", "createEntPlayer live player");
            return entLivePlayer;
        }
        if (!z) {
            return null;
        }
        EntVideoPlayer entVideoPlayer = new EntVideoPlayer();
        try {
            entVideoPlayer.LJFF(playerData, viewContainer);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.new5.pl.fac.EntPlayerFactory", "createEntPlayer", "java/lang/Exception", ProfileManager.VERSION);
            ALog.d("ent_mix_player", e2.getMessage());
        }
        ALog.d("ent_mix_player", "createEntPlayer ent player");
        return entVideoPlayer;
    }
}
