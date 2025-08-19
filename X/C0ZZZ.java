package X;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService;
import com.bytedance.android.livesdkapi.roomplayer.WtnPlayCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZZZ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZZZ {
    public final C905480ZXj LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public SurfaceHolder LJ;
    public Surface LJFF;
    public boolean LJI;
    public InterfaceC906250Za8 LJII;
    public final SurfaceHolderCallbackC905930ZZc LJIIIIZZ;
    public final C905940ZZd LJIIIZ;

    public final void LIZIZ() {
        Surface surface;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveRTCPlayer:attachToSurface ");
        sb.append(this.LJFF);
        sb.append(' ');
        sb.append(this.LJ);
        LIZ(StringBuilderCache.release(sb));
        ILiveRTCPlayerService iLiveRTCPlayerService = (ILiveRTCPlayerService) ServiceManager.getService(ILiveRTCPlayerService.class);
        if (iLiveRTCPlayerService != null) {
            Surface surface2 = this.LJFF;
            if (surface2 != null) {
                iLiveRTCPlayerService.setWtnStreamPlaySurface(this.LIZIZ, surface2);
            } else {
                SurfaceHolder surfaceHolder = this.LJ;
                if (surfaceHolder != null) {
                    SurfaceHolderCallbackC905930ZZc surfaceHolderCallbackC905930ZZc = this.LJIIIIZZ;
                    if (surfaceHolderCallbackC905930ZZc != null) {
                        CallbackContextCarrier.captureAndSet(surfaceHolderCallbackC905930ZZc);
                    }
                    surfaceHolder.addCallback(surfaceHolderCallbackC905930ZZc);
                    String str = this.LIZIZ;
                    SurfaceHolder surfaceHolder2 = this.LJ;
                    if (surfaceHolder2 != null) {
                        surface = surfaceHolder2.getSurface();
                    } else {
                        surface = null;
                    }
                    iLiveRTCPlayerService.setWtnStreamPlaySurface(str, surface);
                }
            }
        }
        this.LJI = true;
        LIZJ(this, 2);
    }

    public final void LIZLLL() {
        if (this.LIZJ) {
            this.LIZ.LIZIZ("LiveRTCPlayer:stopWtnPlay: isInWtnPlay", true);
            this.LIZJ = false;
            this.LJI = false;
            ILiveRTCPlayerService iLiveRTCPlayerService = (ILiveRTCPlayerService) ServiceManager.getService(ILiveRTCPlayerService.class);
            if (iLiveRTCPlayerService != null) {
                if (this.LIZLLL) {
                    this.LIZLLL = false;
                    SurfaceHolder surfaceHolder = this.LJ;
                    if (surfaceHolder != null) {
                        surfaceHolder.removeCallback(this.LJIIIIZZ);
                    }
                    iLiveRTCPlayerService.setWtnStreamPlaySurface(this.LIZIZ, null);
                    this.LIZ.LIZIZ("LiveRTCPlayer:stopWtnPlay: success", true);
                }
                iLiveRTCPlayerService.stopPlayWtnStream(this.LIZIZ, true, true);
                iLiveRTCPlayerService.releaseWtnStream(this.LIZIZ);
            }
            LIZJ(this, 3);
        }
    }

    public final void LIZ(String str) {
        this.LIZ.LIZIZ(str, true);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ZZc] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZZd] */
    public C0ZZZ(C905480ZXj playerContext) {
        Intrinsics.checkNotNullParameter(playerContext, "playerContext");
        this.LIZ = playerContext;
        this.LJIIIIZZ = new SurfaceHolder.Callback() { // from class: X.0ZZc
            public AsyncContext _async_context;

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceCreated(SurfaceHolder surfaceHolder) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(surfaceHolder);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(SurfaceHolder holder) {
                ILiveRTCPlayerService iLiveRTCPlayerService;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C0ZZZ c0zzz = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveRTCPlayer: surfaceCreated ");
                sb.append(this.a.LIZLLL);
                c0zzz.LIZ(StringBuilderCache.release(sb));
                if (this.a.LIZLLL && (iLiveRTCPlayerService = (ILiveRTCPlayerService) ServiceManager.getService(ILiveRTCPlayerService.class)) != null) {
                    iLiveRTCPlayerService.setWtnStreamPlaySurface(this.a.LIZIZ, holder.getSurface());
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceDestroyed(SurfaceHolder holder) {
                ILiveRTCPlayerService iLiveRTCPlayerService;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C0ZZZ c0zzz = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveRTCPlayer: surfaceDestroyed ");
                sb.append(this.a.LIZLLL);
                c0zzz.LIZ(StringBuilderCache.release(sb));
                if (this.a.LIZLLL && (iLiveRTCPlayerService = (ILiveRTCPlayerService) ServiceManager.getService(ILiveRTCPlayerService.class)) != null) {
                    iLiveRTCPlayerService.setWtnStreamPlaySurface(this.a.LIZIZ, null);
                }
            }

            @Override // android.view.SurfaceHolder.Callback
            public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
                ILiveRTCPlayerService iLiveRTCPlayerService;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C0ZZZ c0zzz = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveRTCPlayer: surfaceChanged ");
                sb.append(this.a.LIZLLL);
                c0zzz.LIZ(StringBuilderCache.release(sb));
                if (this.a.LIZLLL && (iLiveRTCPlayerService = (ILiveRTCPlayerService) ServiceManager.getService(ILiveRTCPlayerService.class)) != null) {
                    iLiveRTCPlayerService.setWtnStreamPlaySurface(this.a.LIZIZ, holder.getSurface());
                }
            }
        };
        this.LJIIIZ = new InterfaceC642010P0a() { // from class: X.0ZZd
            @Override // X.InterfaceC642010P0a
            public final void LIZ(String str, ByteBuffer byteBuffer) {
                C0ZZZ c0zzz = this.LIZ;
                if (c0zzz.LIZJ && Intrinsics.areEqual(str, c0zzz.LIZIZ) && byteBuffer != null) {
                    C0ZZZ c0zzz2 = this.LIZ;
                    String string = StandardCharsets.UTF_8.decode(byteBuffer).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    InterfaceC906250Za8 interfaceC906250Za8 = c0zzz2.LJII;
                    if (interfaceC906250Za8 != null) {
                        interfaceC906250Za8.onSeiUpdate(string);
                    }
                }
            }

            @Override // X.InterfaceC642010P0a
            public final void LIZIZ(Object obj, String str) {
                WtnPlayCallback second;
                this.LIZ.LIZ.LIZIZ("LiveRTCPlayer:onWTNFirstRemoteVideoFrameDecoded", true);
                C0ZZZ c0zzz = this.LIZ;
                if (c0zzz.LIZJ && Intrinsics.areEqual(c0zzz.LIZIZ, str)) {
                    C0ZZZ c0zzz2 = this.LIZ;
                    if (!c0zzz2.LIZLLL) {
                        c0zzz2.LIZLLL = true;
                        InterfaceC906250Za8 interfaceC906250Za8 = c0zzz2.LJII;
                        if (interfaceC906250Za8 != null) {
                            interfaceC906250Za8.onFirstFrame();
                        }
                        Pair<C670380QBd, ? extends WtnPlayCallback> pair = this.LIZ.LIZ.M;
                        if (pair != null && (second = pair.getSecond()) != null) {
                            second.onSuccess(str, new HashMap<>());
                        }
                        this.LIZ.LIZ.LIZIZ("LiveRTCPlayer:onWTNFirstRemoteVideoFrameDecoded wtnPlaySuccess callback", true);
                    }
                }
            }
        };
    }

    public static void LIZJ(C0ZZZ c0zzz, int i) {
        c0zzz.LIZ.f.LJJL.postValue(new C906210Za4(i, null));
    }
}
