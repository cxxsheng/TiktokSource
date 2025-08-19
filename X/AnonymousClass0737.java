package X;

import android.content.Context;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayABSettingKeys;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.datasource.SimplePlayUrlConstructor;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0737, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class AnonymousClass0737 implements InterfaceC18388071z {
    public final Context LIZ;
    public AnonymousClass0725 LIZIZ;
    public final SimpleMediaView LIZJ;
    public final CopyOnWriteArrayList<C1HSX> LIZLLL;
    public boolean LJ;
    public final AnonymousClass0739 LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC18388071z
    public final SimpleMediaView LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC18388071z
    public final AnonymousClass0725 LJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC18388071z
    public final boolean LJ() {
        boolean z;
        String localUrl = ((AnonymousClass0736) this).LJIIJ.getLocalUrl();
        if (localUrl != null && localUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC18388071z
    public final void LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachedToFragment, episode_id = ");
        sb.append(this.LIZIZ.id());
        sb.append(" ,scene = ");
        sb.append(((AnonymousClass0736) this).LJIIIZ.getDesc());
        sb.append(" hashCode = ");
        sb.append(hashCode());
        sb.append('}');
        C072C.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC18388071z
    public final void LJFF() {
        float fFloatValue;
        InterfaceC1162204Zt<Float> interfaceC1162204ZtQl1;
        PlaybackParams playBackParams = this.LIZJ.getPlayBackParams();
        if (playBackParams == null) {
            playBackParams = new PlaybackParams();
        }
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZ = C1704406f9.LIZ();
        if (replayDataContextLIZ != null && (interfaceC1162204ZtQl1 = replayDataContextLIZ.ql1()) != null) {
            fFloatValue = interfaceC1162204ZtQl1.getValue().floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        playBackParams.setSpeed(fFloatValue);
        this.LIZJ.setPlayBackParams(playBackParams);
        if (this.LJIIIIZZ) {
            LJII(System.currentTimeMillis());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do first play, on MediaView start slay, episode_id = ");
            sb.append(this.LIZIZ.id());
            sb.append(" ,scene = ");
            sb.append(((AnonymousClass0736) this).LJIIIZ.getDesc());
            sb.append(" hashCode = ");
            sb.append(hashCode());
            sb.append('}');
            C072C.LIZ(StringBuilderCache.release(sb));
            if (this.LIZIZ.LIZIZ()) {
                onRenderStart(this.LIZJ.getVideoStateInquirer(), this.LIZJ.getPlayEntity());
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do play, is playing = ");
            sb2.append(this.LIZJ.isPlaying());
            sb2.append(", episode_id = ");
            sb2.append(this.LIZIZ.id());
            sb2.append(" ,scene = ");
            sb2.append(((AnonymousClass0736) this).LJIIIZ.getDesc());
            sb2.append(" hashCode = ");
            sb2.append(hashCode());
            sb2.append('}');
            C072C.LIZ(StringBuilderCache.release(sb2));
        }
        this.LIZJ.play();
        this.LJIIIIZZ = false;
    }

    @Override // X.InterfaceC18388071z
    public final void LJIIIZ() {
        if (this.LJII) {
            return;
        }
        VideoModel videoModelLIZLLL = this.LIZIZ.LIZLLL();
        this.LIZJ.setPlayUrlConstructor(new SimplePlayUrlConstructor());
        Resolution resolutionLIZ = null;
        this.LIZJ.setAttachListener(null);
        if (videoModelLIZLLL != null) {
            this.LIZIZ.id();
            this.LIZIZ.LIZIZ();
            resolutionLIZ = AnonymousClass0732.LIZ(videoModelLIZLLL);
        }
        C073G c073g = new C073G();
        c073g.a = resolutionLIZ;
        this.LIZJ.setVideoPlayConfiger(c073g);
        LayerHostMediaLayout layerHostMediaLayout = this.LIZJ.getLayerHostMediaLayout();
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setVideoPlayConfiger(c073g);
        }
        this.LIZJ.setLoop(true);
        SimpleMediaView simpleMediaView = this.LIZJ;
        Boolean value = ReplayABSettingKeys.LIVE_REPLAY_PLAYER_USE_SURFACEVIEW.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        simpleMediaView.setUseSurfaceView(value.booleanValue());
        this.LIZJ.setReleaseEngineEnabled(true);
        C2362191HSc c2362191HSc = C072D.LIZ;
        if (this.LIZIZ.LIZIZ() && c2362191HSc != null) {
            this.LIZJ.addLayers(new BaseVideoLayer() { // from class: X.073B
                @Override // com.ss.android.videoshop.layer.ILayer
                public final ArrayList<Integer> getSupportEvents() {
                    return null;
                }

                @Override // com.ss.android.videoshop.layer.ILayer
                public final int getZIndex() {
                    return 0;
                }
            });
            AnonymousClass0736 anonymousClass0736 = (AnonymousClass0736) this;
            this.LIZJ.getLayerHostMediaLayout().setPlayEntity(anonymousClass0736.LJIIJ);
            this.LIZJ.setPlayEntity(anonymousClass0736.LJIIJ);
            VideoContext videoContext = VideoContext.getVideoContext(this.LIZ);
            videoContext.setSimpleMediaView(this.LIZJ);
            videoContext.setLayerHostMediaLayout(this.LIZJ.getLayerHostMediaLayout());
            c2362191HSc.LIZJ = anonymousClass0736.LJIIJ;
            this.LIZJ.setUseBlackCover(false);
            this.LIZJ.resumeVideoSnapshotInfo(c2362191HSc);
            this.LIZJ.pause();
        } else {
            this.LIZJ.setPlayEntity(((AnonymousClass0736) this).LJIIJ);
        }
        this.LIZJ.registerVideoPlayListener(this.LJFF);
        this.LJII = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config simpleMediaView, episode_id = ");
        sb.append(this.LIZIZ.id());
        sb.append(" ,scene = ");
        sb.append(((AnonymousClass0736) this).LJIIIZ.getDesc());
        sb.append(", hasShareView = ");
        sb.append(this.LIZIZ.LIZIZ());
        sb.append(", resolution = ");
        sb.append(resolutionLIZ);
        sb.append(", hashCode = ");
        sb.append(hashCode());
        C072C.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC18388071z
    public final void LIZLLL(C18385071w listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.remove(listener);
    }

    @Override // X.InterfaceC18388071z
    public final void LIZJ(C1HSX listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZLLL.contains(listener)) {
            this.LIZLLL.add(listener);
        }
    }

    @Override // X.InterfaceC18388071z
    public final void LIZIZ(AnonymousClass0726 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayParams, episode_id = ");
        sb.append(this.LIZIZ.id());
        sb.append(" ,scene = ");
        sb.append(((AnonymousClass0736) this).LJIIIZ.getDesc());
        sb.append(" hashCode = ");
        sb.append(hashCode());
        sb.append('}');
        C072C.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0739] */
    public AnonymousClass0737(Context context, AnonymousClass0726 playParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(playParams, "playParams");
        this.LIZ = context;
        this.LIZIZ = playParams;
        this.LIZJ = new SimpleMediaView(context);
        new PlayEntity();
        this.LIZLLL = new CopyOnWriteArrayList<>();
        final ALambdaS834S0100000_3 aLambdaS834S0100000_3 = new ALambdaS834S0100000_3(this, 149);
        this.LJFF = new C1HSM(aLambdaS834S0100000_3) { // from class: X.0739
            @Override // X.C1HSX
            public final void LJIILJJIL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2, long j) {
                AnonymousClass0737 anonymousClass0737 = this.b;
                if (anonymousClass0737.LJ) {
                    LayerHostMediaLayout layerHostMediaLayout = anonymousClass0737.LIZJ.getLayerHostMediaLayout();
                    if (layerHostMediaLayout != null) {
                        layerHostMediaLayout.setVideoSize(i, i2);
                    }
                    this.b.LJ = false;
                }
            }
        };
        this.LJIIIIZZ = true;
    }
}
