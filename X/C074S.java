package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.074S, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C074S {
    public final DataCenter LIZ;
    public final TransmitHandler LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public boolean LJIILIIL;
    public final C074T LJIILJJIL;

    public final void LIZIZ() {
        if (this.LJFF) {
            return;
        }
        this.LJIILIIL = true;
        if (this.LJIIJJI != -1 && !this.LJIIIIZZ) {
            this.LJIIL = SystemClock.elapsedRealtime();
            QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
            this.LJII = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.074T] */
    public C074S(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ReplayRoomLogger_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LJIIIZ = true;
        this.LJIIJJI = -1L;
        this.LJIIL = -1L;
        this.LJIILJJIL = new Runnable() { // from class: X.074T
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long j;
                if (this.a.LJII) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C074S c074s = this.a;
                    j = 60000 - (((jElapsedRealtime - c074s.LJIIJJI) - c074s.LJIIJ) % 60000);
                    c074s.LJII = false;
                } else {
                    j = 60000;
                }
                this.a.LIZIZ.postDelayed(this, j);
                C074S c074s2 = this.a;
                if (!c074s2.LJIIIZ && j == 60000) {
                    C1721806hx.LIZ(c074s2.LIZ).LIZLLL("watch_onemin", null, new Object[0]);
                } else {
                    c074s2.LJIIIZ = false;
                }
            }
        };
    }

    public final void LIZJ(boolean z) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtMl1;
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtMl12;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtMl13;
        if (this.LJFF) {
            return;
        }
        this.LJIILIIL = false;
        if (this.LJIIL != -1 && !this.LJIIIIZZ) {
            if (z) {
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter = this.LIZ;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtMl13 = replayDataContextLIZIZ.ml1()) != null) {
                    jLongValue = interfaceC1162204ZtMl13.getValue().longValue();
                } else {
                    jLongValue = this.LJIIJ;
                }
                this.LJIIJ = (jLongValue + SystemClock.elapsedRealtime()) - this.LJIIL;
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(this.LIZ);
                if (replayDataContextLIZIZ2 != null && (interfaceC1162204ZtMl12 = replayDataContextLIZIZ2.ml1()) != null) {
                    interfaceC1162204ZtMl12.setValue(Long.valueOf(this.LJIIJ));
                }
            } else {
                this.LJIIJ = 0L;
                C1704406f9 c1704406f92 = ReplayDataContext.Q;
                DataCenter dataCenter2 = this.LIZ;
                c1704406f92.getClass();
                ReplayDataContext replayDataContextLIZIZ3 = C1704406f9.LIZIZ(dataCenter2);
                if (replayDataContextLIZIZ3 != null && (interfaceC1162204ZtMl1 = replayDataContextLIZIZ3.ml1()) != null) {
                    interfaceC1162204ZtMl1.setValue(Long.valueOf(this.LJIIJ));
                }
            }
            this.LJIIL = -1L;
            this.LIZIZ.post(this.LJIILJJIL);
        }
    }

    public final void LIZ(boolean z, boolean z2) {
        String string;
        Episode episode;
        IMainEpisode iMainEpisode;
        C2556109tE c2556109tESubscribeReplayInfo;
        String str;
        String str2;
        Episode episode2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        if (this.LIZJ && this.LIZLLL) {
            return;
        }
        if (z) {
            this.LIZJ = z;
        }
        if (z2) {
            this.LIZLLL = z2;
        }
        if (this.LIZJ && this.LIZLLL && !this.LJ) {
            this.LJ = true;
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = this.LIZ;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            Pair[] pairArr = new Pair[1];
            if (replayDataContextLIZIZ != null && (interfaceC1162204ZtKl1 = replayDataContextLIZIZ.kl1()) != null) {
                string = Integer.valueOf(interfaceC1162204ZtKl1.getValue().intValue()).toString();
            } else {
                string = null;
            }
            pairArr[0] = TuplesKt.to("seek_type", String.valueOf(string));
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            C1819006xd c1819006xdLIZ = C06JH.LIZ();
            if (c1819006xdLIZ != null && (episode = c1819006xdLIZ.a) != null && (iMainEpisode = (IMainEpisode) episode.castToOrNull(IMainEpisode.class)) != null && (c2556109tESubscribeReplayInfo = iMainEpisode.subscribeReplayInfo()) != null) {
                C2513809mP c2513809mP = c2556109tESubscribeReplayInfo.d;
                if (c2513809mP != null && c2513809mP.LIZ()) {
                    str = "active";
                } else {
                    str = "inactive";
                }
                mapMutableMapOf.put("member_status", str);
                C1819006xd c1819006xdLIZ2 = C06JH.LIZ();
                if (c1819006xdLIZ2 != null && (episode2 = c1819006xdLIZ2.a) != null && C1708206fl.LIZ(episode2).equals(C1696306dq.LIZ().getCurrentUserId())) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                mapMutableMapOf.put("is_anchor", str2);
            }
            C1721806hx.LIZ(this.LIZ).LIZLLL("play", mapMutableMapOf, new Object[0]);
        }
    }
}
