package X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.bytedance.android.livesdk.player.LivePlayerBuilder;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.TTLivePlayer;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.WtnPlayCallback;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import defpackage.p5;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905480ZXj implements InterfaceC1429805bx {
    public long A;
    public int B;
    public LifecycleRegistry C;
    public LiveStreamData D;
    public String E;
    public final C0ZYK F;
    public final p5 G;
    public int H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public volatile boolean f2670J;
    public String K;
    public C0ZUV L;
    public Pair<C670380QBd, ? extends WtnPlayCallback> M;
    public Context a;
    public LivePlayerBuilder b;
    public SurfaceTexture c;
    public Surface d;
    public C0ZYS e;
    public final PlayerEventHub f;
    public final LivePlayerClient g;
    public final boolean h;
    public LiveRequest i;
    public WeakReference<IRenderView> j;
    public IRenderView k;
    public SurfaceHolder.Callback l;

    /* renamed from: m, reason: collision with root package name */
    public ITTLivePlayer f2671m;
    public boolean n;
    public boolean o;
    public final Map<String, String> p;
    public boolean q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public int f2672t;
    public int u;
    public int v;
    public int w;
    public SurfaceHolder x;
    public LiveStreamData y;
    public boolean z;

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.C;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    public final IRenderView LIZ() {
        if (this.h) {
            WeakReference<IRenderView> weakReference = this.j;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return this.k;
    }

    public final void LJFF() {
        Map<String, String> liveStreamBaseInfo;
        ITTLivePlayer iTTLivePlayer = this.f2671m;
        if (iTTLivePlayer != null && (liveStreamBaseInfo = iTTLivePlayer.getLiveStreamBaseInfo()) != null) {
            this.p.putAll(liveStreamBaseInfo);
            Map<String, String> map = this.p;
            map.put("resolution", this.g.getCurrentResolution());
            map.put("stream_format", this.g.getStreamFormat());
            String string = this.g.getVideoSize().toString();
            if (string == null) {
                string = "";
            }
            map.put("video_size", string);
        }
    }

    public final void LJ(IRenderView iRenderView) {
        if (this.h) {
            this.j = new WeakReference<>(iRenderView);
        } else {
            this.k = iRenderView;
        }
    }

    public final void LIZLLL(TTLivePlayer tTLivePlayer) {
        int iHashCode;
        this.f2671m = tTLivePlayer;
        int iHashCode2 = this.g.hashCode();
        ITTLivePlayer iTTLivePlayer = this.f2671m;
        if (iTTLivePlayer != null) {
            iHashCode = iTTLivePlayer.hashCode();
        } else {
            iHashCode = 0;
        }
        C0ZZ2.LIZIZ.put(Integer.valueOf(iHashCode), Integer.valueOf(iHashCode2));
    }

    public final void LIZIZ(String msg, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IPlayerLogger iPlayerLoggerLogger = this.g.logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logPlayerClient(msg, null, z, "");
        }
    }

    public C905480ZXj(Context context, PlayerEventHub eventHub, LivePlayerClient client, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(eventHub, "eventHub");
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = context;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = eventHub;
        this.g = client;
        this.h = z;
        this.o = true;
        this.p = new LinkedHashMap();
        LiveRequest liveRequest = this.i;
        if (liveRequest != null) {
            z2 = liveRequest.LJIIJ;
        } else {
            z2 = false;
        }
        this.r = z2;
        this.s = "";
        this.u = -1;
        this.v = -2;
        this.w = -1;
        this.C = new LifecycleRegistry(this);
        this.E = "";
        this.F = new C0ZYK();
        this.G = new p5();
        this.I = -1L;
        this.K = GeckoXAdapter.INVALID_BUCKET_ID;
    }
}
