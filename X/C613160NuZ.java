package X;

import android.content.Context;
import android.graphics.Rect;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.utils.playable.impl.video.ECWindowRemoteVideoPlayable$bindVideoViewWithPlayer$2;
import com.bytedance.android.ec.window.base.view.ECWindowRemoteVideoView;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.utils.Error;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NuZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613160NuZ extends AbstractC611490Nrs<String> {
    public final ECWindowRemoteVideoView c;
    public final C612600Ntf<ECVideoPlayer> d;
    public boolean e;
    public String f;
    public Long g;
    public InterfaceC611610Ns4 h;
    public final C613240Nuh i;

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.h;
    }

    public final ECVideoPlayer LIZIZ() {
        return this.c.getVideoView().getPlayer();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        ECVideoPlayer eCVideoPlayerLIZIZ;
        boolean zS = s();
        if (zS && (eCVideoPlayerLIZIZ = LIZIZ()) != null) {
            eCVideoPlayerLIZIZ.LJIIJJI();
        }
        return zS;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ == null || eCVideoPlayerLIZIZ.LJ()) {
            return;
        }
        eCVideoPlayerLIZIZ.LJIIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        if (C613310Nuo.LIZ(this.c)) {
            return null;
        }
        Rect rect = new Rect();
        if (!this.c.getGlobalVisibleRect(rect)) {
            return null;
        }
        return rect;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ == null) {
            return false;
        }
        if (!eCVideoPlayerLIZIZ.LJFF() && eCVideoPlayerLIZIZ.h.LIZLLL != 8 && eCVideoPlayerLIZIZ.h.LIZLLL != 7) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        Boolean boolValueOf;
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ != null) {
            boolValueOf = Boolean.valueOf(eCVideoPlayerLIZIZ.LJ());
        } else {
            boolValueOf = null;
        }
        return C337620D5h.LJIIIIZZ(boolValueOf);
    }

    public final ECVideoPlayer LIZ() {
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ == null) {
            ECVideoView videoView = this.c.getVideoView();
            eCVideoPlayerLIZIZ = LIZIZ();
            if (eCVideoPlayerLIZIZ == null) {
                C612600Ntf<ECVideoPlayer> c612600Ntf = this.d;
                if (c612600Ntf == null || (eCVideoPlayerLIZIZ = c612600Ntf.LIZ(new ECWindowRemoteVideoPlayable$bindVideoViewWithPlayer$2(this))) == null) {
                    Context context = this.c.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    eCVideoPlayerLIZIZ = new ECVideoPlayer(context, AVScene.WINDOW_INNER_FLOW);
                    eCVideoPlayerLIZIZ.LJIILL(this.e);
                }
                videoView.setPlayer(eCVideoPlayerLIZIZ);
            }
        }
        return eCVideoPlayerLIZIZ;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        InterfaceC613340Nur interfaceC613340Nur = this.b;
        if (interfaceC613340Nur != null) {
            interfaceC613340Nur.onStopPlay();
        }
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ != null) {
            eCVideoPlayerLIZIZ.LJIJ();
            this.c.getVideoView().LIZIZ();
            C612600Ntf<ECVideoPlayer> c612600Ntf = this.d;
            if (c612600Ntf != null) {
                c612600Ntf.LIZIZ(eCVideoPlayerLIZIZ);
            }
            eCVideoPlayerLIZIZ.LJIILIIL(this.i);
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放范围");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execStart:");
        sb.append(this.f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        String str = this.f;
        if (str != null) {
            ECVideoPlayer eCVideoPlayerLIZ = LIZ();
            eCVideoPlayerLIZ.LJIILL(this.e);
            eCVideoPlayerLIZ.LIZ(this.i);
            eCVideoPlayerLIZ.LJIJ();
            eCVideoPlayerLIZ.LJIIZILJ(str);
            if (this.a != null) {
                eCVideoPlayerLIZ.LJIILLIIL(!r0.invoke().booleanValue());
            }
            eCVideoPlayerLIZ.LJIIJJI();
        }
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.h = c611450Nro;
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放范围");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECRemoteVideoPlayable:");
        sb.append(this.f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (!C596670NLq.LIZ(visibleArea, this.c)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Nuh] */
    public C613160NuZ(ECWindowRemoteVideoView videoView, C612600Ntf c612600Ntf, Function0 function0) {
        super(function0);
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.c = videoView;
        this.d = c612600Ntf;
        this.e = true;
        this.i = new InterfaceC20268814Cl() { // from class: X.0Nuh
            @Override // X.InterfaceC20268814Cl
            public final void onBuffering() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onIdle() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPaused() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPlaying() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPreparing() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onRelease() {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onVideoSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20268814Cl
            public final void onRenderStart() {
                InterfaceC613340Nur interfaceC613340Nur = this.a.b;
                if (interfaceC613340Nur != null) {
                    interfaceC613340Nur.onStartPlay();
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPlayCompleted() {
                InterfaceC611610Ns4 interfaceC611610Ns4;
                C613160NuZ c613160NuZ = this.a;
                if (!c613160NuZ.e && (interfaceC611610Ns4 = c613160NuZ.h) != null) {
                    interfaceC611610Ns4.LIZLLL(c613160NuZ);
                }
                InterfaceC613340Nur interfaceC613340Nur = this.a.b;
                if (interfaceC613340Nur != null) {
                    interfaceC613340Nur.onPlayCompleted();
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onError(Error error) {
                InterfaceC613340Nur interfaceC613340Nur = this.a.b;
                if (interfaceC613340Nur != null) {
                    interfaceC613340Nur.onPlayCompleted();
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onProgressUpdate(int i, int i2) {
                long j = i;
                this.a.g = Long.valueOf(j);
                InterfaceC613340Nur interfaceC613340Nur = this.a.b;
                if (interfaceC613340Nur != null) {
                    interfaceC613340Nur.LIZ(j, i2);
                }
            }
        };
    }
}
