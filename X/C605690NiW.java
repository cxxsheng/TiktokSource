package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.store.utils.playable.impl.video.ECRemoteVideoPlayable$bindVideoViewWithPlayer$2;
import com.bytedance.android.ec.store.view.ECRemoteVideoView;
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
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NiW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605690NiW extends AbstractC605260Nhp<String> {
    public final ECRemoteVideoView c;
    public final C605710NiY<ECVideoPlayer> d;
    public boolean e;
    public String f;
    public C0NNF g;
    public final C605520NiF h;

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        return this.g;
    }

    public final ECVideoPlayer LIZIZ() {
        return this.c.getVideoView().getPlayer();
    }

    @Override // X.C0NN9
    public final void LJJIJ() {
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ == null || eCVideoPlayerLIZIZ.LJ()) {
            return;
        }
        eCVideoPlayerLIZIZ.LJIIJ();
    }

    @Override // X.C0NN9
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

    public final ECVideoPlayer LIZ() {
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ == null) {
            ECVideoView videoView = this.c.getVideoView();
            eCVideoPlayerLIZIZ = LIZIZ();
            if (eCVideoPlayerLIZIZ == null) {
                C605710NiY<ECVideoPlayer> c605710NiY = this.d;
                if (c605710NiY == null || (eCVideoPlayerLIZIZ = c605710NiY.LIZ(new ECRemoteVideoPlayable$bindVideoViewWithPlayer$2(this))) == null) {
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

    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        boolean z;
        ECRemoteVideoView eCRemoteVideoView = this.c;
        Intrinsics.checkNotNullParameter(eCRemoteVideoView, "<this>");
        ViewParent parent = eCRemoteVideoView.getParent();
        while (true) {
            z = true;
            if (parent != null) {
                if (parent instanceof RecyclerView) {
                    z = false;
                    break;
                }
                ViewParent parent2 = parent.getParent();
                if (Intrinsics.areEqual(parent, parent2)) {
                    break;
                }
                parent = parent2;
            } else {
                break;
            }
        }
        if (z) {
            return null;
        }
        Rect rect = new Rect();
        if (!this.c.getGlobalVisibleRect(rect)) {
            return null;
        }
        return rect;
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() {
        InterfaceC605640NiR interfaceC605640NiR = this.b;
        if (interfaceC605640NiR != null) {
            interfaceC605640NiR.onStopPlay();
        }
        ECVideoPlayer eCVideoPlayerLIZIZ = LIZIZ();
        if (eCVideoPlayerLIZIZ != null) {
            eCVideoPlayerLIZIZ.LJIJ();
            this.c.getVideoView().LIZIZ();
            C605710NiY<ECVideoPlayer> c605710NiY = this.d;
            if (c605710NiY != null) {
                c605710NiY.LIZIZ(eCVideoPlayerLIZIZ);
            }
            eCVideoPlayerLIZIZ.LJIILIIL(this.h);
        }
    }

    @Override // X.C0NN9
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
            eCVideoPlayerLIZ.LIZ(this.h);
            eCVideoPlayerLIZ.LJIJ();
            eCVideoPlayerLIZ.LJIIZILJ(str);
            if (this.a != null) {
                eCVideoPlayerLIZ.LJIILLIIL(!r0.invoke().booleanValue());
            }
            eCVideoPlayerLIZ.LJIIJJI();
        }
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        this.g = c0nn8;
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("测试播放范围");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECRemoteVideoPlayable:");
        sb.append(this.f);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        ECRemoteVideoView eCRemoteVideoView = this.c;
        Intrinsics.checkNotNullParameter(eCRemoteVideoView, "<this>");
        Rect rect = new Rect();
        eCRemoteVideoView.getGlobalVisibleRect(rect);
        if (rect.intersect(visibleArea)) {
            if (RangesKt___RangesKt.coerceAtMost(eCRemoteVideoView.getHeight(), visibleArea.height()) == RangesKt___RangesKt.coerceAtMost(rect.bottom, visibleArea.bottom) - RangesKt___RangesKt.coerceAtLeast(rect.top, visibleArea.top)) {
                return CollectionsKt__CollectionsJVMKt.listOf(this);
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0NiF] */
    public C605690NiW(ECRemoteVideoView videoView, C605710NiY c605710NiY, Function0 function0) {
        super(function0);
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.c = videoView;
        this.d = c605710NiY;
        this.e = true;
        this.h = new InterfaceC20268814Cl() { // from class: X.0NiF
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
                InterfaceC605640NiR interfaceC605640NiR = this.a.b;
                if (interfaceC605640NiR != null) {
                    interfaceC605640NiR.onStartPlay();
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onPlayCompleted() {
                C0NNF c0nnf;
                C605690NiW c605690NiW = this.a;
                if (!c605690NiW.e && (c0nnf = c605690NiW.g) != null) {
                    c0nnf.LIZ(c605690NiW);
                }
                InterfaceC605640NiR interfaceC605640NiR = this.a.b;
                if (interfaceC605640NiR != null) {
                    interfaceC605640NiR.onPlayCompleted();
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onError(Error error) {
                InterfaceC605640NiR interfaceC605640NiR = this.a.b;
                if (interfaceC605640NiR != null) {
                    interfaceC605640NiR.onPlayCompleted();
                }
            }

            @Override // X.InterfaceC20268814Cl
            public final void onProgressUpdate(int i, int i2) {
                long j = i;
                this.a.getClass();
                InterfaceC605640NiR interfaceC605640NiR = this.a.b;
                if (interfaceC605640NiR != null) {
                    interfaceC605640NiR.LJLIL(j);
                }
            }
        };
    }
}
