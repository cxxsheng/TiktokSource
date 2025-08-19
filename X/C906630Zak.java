package X;

import Y.AObjectS160S0100000_22;
import android.os.Handler;
import android.os.Message;
import android.view.ViewParent;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.monitor.PlayerTimer;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906630Zak implements InterfaceC907220Zbh, Handler.Callback {
    public final AObjectS160S0100000_22 A;
    public final AObjectS160S0100000_22 B;
    public final AObjectS160S0100000_22 C;
    public final AObjectS160S0100000_22 D;
    public final AObjectS160S0100000_22 E;
    public final AObjectS160S0100000_22 F;
    public final LivePlayerClient a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2675m;
    public final PlayerBlackScreenMonitorConfig n;
    public IRoomEventHub o;
    public int p;
    public TransmitHandler q;
    public final int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f2676t;
    public long u;
    public boolean v;
    public boolean w;
    public final AObjectS160S0100000_22 x;
    public final AObjectS160S0100000_22 y;
    public final AObjectS160S0100000_22 z;

    public final void LIZIZ() {
        PlayerTimer playerTimer = this.a.getPlayerTimer();
        if (playerTimer != null) {
            playerTimer.LJIILL(this);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == this.r) {
                LIZ("scene_change", false);
            }
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public C906630Zak(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        this.f2675m = true;
        new ConcurrentHashMap();
        this.n = (PlayerBlackScreenMonitorConfig) LivePlayerService.INSTANCE.getConfig(PlayerBlackScreenMonitorConfig.class);
        this.r = 100;
        this.x = new AObjectS160S0100000_22(this, 150);
        this.y = new AObjectS160S0100000_22(this, 145);
        this.z = new AObjectS160S0100000_22(this, 151);
        this.A = new AObjectS160S0100000_22(this, 149);
        this.B = new AObjectS160S0100000_22(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        this.C = new AObjectS160S0100000_22(this, 146);
        this.D = new AObjectS160S0100000_22(this, 153);
        this.E = new AObjectS160S0100000_22(this, 152);
        this.F = new AObjectS160S0100000_22(this, 148);
    }

    @Override // X.InterfaceC907220Zbh
    public final void LIZLLL(long j) {
        ViewParent parent;
        if (j % this.n.getBlackScreenKeepAliveInterval() == 0) {
            if (this.p <= this.n.getBlackScreenMaxKeepAliveDetectCount() && !this.s) {
                IRenderView renderView = this.a.getRenderView();
                LivePlayerView livePlayerView = null;
                if (renderView != null) {
                    parent = renderView.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof LivePlayerView) {
                    livePlayerView = (LivePlayerView) parent;
                }
                if ((livePlayerView != null && livePlayerView.isInDelayStopOrRelease()) || this.w || this.v) {
                    return;
                }
                LIZ("keep_alive", false);
                this.p++;
                return;
            }
            LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:274:0x037f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 916
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C906630Zak.LIZ(java.lang.String, boolean):boolean");
    }
}
