package X;

import com.bytedance.live.livelink.kmp.api.core.mixer.MixStreamType;
import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.output.VideoSubscribeMixerPushNode;
import com.bytedance.live.livelink.kmp.impl.core.video.pipeline.subscribe.process.AndroidVideoSubscribeMixerFilterNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.utils.TinyGLTextureFrameBufferPool;
import com.ss.avframework.livestreamv2.utils.TinyTextureBufferPool;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.type.MediaStreamType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P1L, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0P1L implements InterfaceC642130P0m {
    public final InterfaceC642470P1u LIZ;
    public final C0P1R LIZIZ;
    public final Set<String> LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final ConcurrentHashMap<String, C642180P0r> LJI;
    public TinyTextureBufferPool LJII;
    public TinyGLTextureFrameBufferPool LJIIIIZZ;
    public volatile boolean LJIIIZ;
    public volatile boolean LJIIJ;
    public volatile long LJIIJJI;
    public volatile long LJIIL;
    public VideoPixelFormat LJIILIIL;

    @Override // X.InterfaceC642080P0h
    public final long LIZ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC642080P0h
    public final void LIZIZ() {
        this.LJIIL = this.LJIIJJI;
    }

    public final void LJII() {
        this.LJIIJJI++;
    }

    public final String LJFF() {
        C0P2N c0p2n;
        C0P2M c0p2m;
        String str;
        C0P35 c0p35LIZJ = this.LIZ.LIZJ();
        if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null && (str = c0p2m.LIZIZ) != null) {
            return str;
        }
        return "";
    }

    public final boolean LJI() {
        MixStreamType mixStreamTypeLJI;
        if (this.LJIIJJI <= this.LJIIL && this.LJIIIZ) {
            C0P1M c0p1mLIZ = this.LIZ.LIZ();
            if (c0p1mLIZ != null) {
                mixStreamTypeLJI = c0p1mLIZ.LJI();
            } else {
                mixStreamTypeLJI = null;
            }
            if (mixStreamTypeLJI == MixStreamType.RTC_CLIENT_MIX) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIIIIZZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("markRtcClientMixPushReady isRtcClientMixPushReady=");
        sb.append(this.LJIIJ);
        sb.append(" isReady=");
        sb.append(true);
        C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
        this.LJIIJ = true;
    }

    public final void LIZJ() {
        boolean zBooleanValue;
        Boolean bool;
        boolean zLIZLLL;
        boolean zLIZLLL2;
        boolean zLIZLLL3 = false;
        if (this.LIZIZ.LIZIZ("VideoSubscribeMixerInputNode") == null && this.LIZIZ.LIZIZ("VideoSubscribeMixerPushNode") == null) {
            C0P1Y c0p1yLJIJJ = this.LIZ.LJIJJ();
            if (c0p1yLJIJJ != null) {
                VideoPipelineType videoPipelineType = VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE;
                final InterfaceC642470P1u interfaceC642470P1u = this.LIZ;
                zLIZLLL = c0p1yLJIJJ.LIZLLL(videoPipelineType, new C0P1S(interfaceC642470P1u) { // from class: X.0P11
                    public final String f;

                    @Override // X.C0P1W
                    public final String getName() {
                        return this.f;
                    }

                    @Override // X.C0P1S, X.C0P1W
                    public final void init() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.f);
                        sb.append(" init");
                        C0P9S.LIZJ("Video_VideoSubscribeMixerInputNode", StringBuilderCache.release(sb));
                        C0P1U.LIZ(this);
                    }

                    @Override // X.C0P1S, X.C0P1W
                    public final void pause() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.f);
                        sb.append(" pause");
                        C0P9S.LIZJ("Video_VideoSubscribeMixerInputNode", StringBuilderCache.release(sb));
                        C0P1U.LIZIZ(this);
                    }

                    @Override // X.C0P1S, X.C0P1W
                    public final void release() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.f);
                        sb.append(" destroy");
                        C0P9S.LIZJ("Video_VideoSubscribeMixerInputNode", StringBuilderCache.release(sb));
                    }

                    @Override // X.C0P1S, X.C0P1W
                    public final void resume() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.f);
                        sb.append(" resume");
                        C0P9S.LIZJ("Video_VideoSubscribeMixerInputNode", StringBuilderCache.release(sb));
                        C0P1U.LJ(this);
                    }

                    @Override // X.C0P1S, X.C0P1W
                    public final void start() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.f);
                        sb.append(" start");
                        C0P9S.LIZJ("Video_VideoSubscribeMixerInputNode", StringBuilderCache.release(sb));
                        C0P1U.LJFF(this);
                    }

                    @Override // X.C0P1S, X.C0P1W
                    public final void stop() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.f);
                        sb.append(" stop");
                        C0P9S.LIZJ("Video_VideoSubscribeMixerInputNode", StringBuilderCache.release(sb));
                        C0P1U.LJI(this);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(interfaceC642470P1u);
                        Intrinsics.checkNotNullParameter(interfaceC642470P1u, "linkService");
                        this.f = "VideoSubscribeMixerInputNode";
                    }

                    @Override // X.C0P1S, X.C0P1W
                    public final void LIZJ(C0P0K frame) {
                        C0P1O c0p1oLJFF;
                        Runnable runnable;
                        Intrinsics.checkNotNullParameter(frame, "frame");
                        C0P1Y c0p1yLJIJJ2 = this.a.LJIJJ();
                        if (c0p1yLJIJJ2 != null && (c0p1oLJFF = c0p1yLJIJJ2.LJFF()) != null) {
                            if (!c0p1oLJFF.LJI()) {
                                Object obj = frame.LJI.get("release_task");
                                if ((obj instanceof Runnable) && (runnable = (Runnable) obj) != null) {
                                    runnable.run();
                                    return;
                                }
                                return;
                            }
                            c0p1oLJFF.LJII();
                            C0P1U.LIZJ(this, frame);
                        }
                    }
                }, new ArrayList(), new ArrayList());
            } else {
                zLIZLLL = false;
            }
            C0P1Y c0p1yLJIJJ2 = this.LIZ.LJIJJ();
            if (c0p1yLJIJJ2 != null) {
                VideoPipelineType videoPipelineType2 = VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE;
                VideoSubscribeMixerPushNode videoSubscribeMixerPushNode = new VideoSubscribeMixerPushNode(this.LIZ);
                ArrayList arrayList = new ArrayList();
                arrayList.add("VideoSubscribeMixerInputNode");
                zLIZLLL2 = c0p1yLJIJJ2.LIZLLL(videoPipelineType2, videoSubscribeMixerPushNode, arrayList, new ArrayList());
            } else {
                zLIZLLL2 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildRtcMixPushNodes toInsertBase call inputInsertResult=");
            sb.append(zLIZLLL);
            sb.append(" pushInsertResult=");
            sb.append(zLIZLLL2);
            C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
        }
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        Boolean boolValueOf = null;
        if (c0p1mLIZ != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "enableMixInterceptor");
            if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            boolValueOf = Boolean.valueOf(zBooleanValue);
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && this.LIZIZ.LIZIZ("VideoSubscribeMixerFilterNode") == null) {
            C0P1Y c0p1yLJIJJ3 = this.LIZ.LJIJJ();
            if (c0p1yLJIJJ3 != null) {
                VideoPipelineType videoPipelineType3 = VideoPipelineType.VIDEO_RTC_SUBSCRIBE_PIPELINE;
                InterfaceC642470P1u linkService = this.LIZ;
                Intrinsics.checkNotNullParameter(linkService, "linkService");
                AndroidVideoSubscribeMixerFilterNode androidVideoSubscribeMixerFilterNode = new AndroidVideoSubscribeMixerFilterNode(linkService);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add("VideoSubscribeMixerInputNode");
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add("VideoSubscribeMixerPushNode");
                zLIZLLL3 = c0p1yLJIJJ3.LIZLLL(videoPipelineType3, androidVideoSubscribeMixerFilterNode, arrayList2, arrayList3);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("buildRtcMixPushNodes toInsertEffect call effectInsertResult=");
            sb2.append(zLIZLLL3);
            C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("buildRtcMixPushNodes call enableEffectFilter=");
        sb3.append(boolValueOf);
        C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb3));
    }

    public final C642050P0e LIZLLL(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        InterfaceC642470P1u linkService = this.LIZ;
        TinyTextureBufferPool tinyTextureBufferPool = this.LJII;
        TinyGLTextureFrameBufferPool tinyGLTextureFrameBufferPool = this.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        return new C642050P0e(linkService, interactId, tinyTextureBufferPool, tinyGLTextureFrameBufferPool);
    }

    public C0P1L(LiveLinkService linkService) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.LIZ = linkService;
        this.LIZIZ = new C0P1R();
        this.LIZJ = new LinkedHashSet();
        this.LJ = true;
        this.LJI = new ConcurrentHashMap<>();
    }

    public final boolean LJIIJJI(C0P0K videoFrame) {
        C642180P0r c642180P0r;
        InterfaceC642720P2t interfaceC642720P2t;
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        Object obj = videoFrame.LJI.get("interact_id");
        if (!(obj instanceof String)) {
            obj = null;
        }
        if (obj == null || (c642180P0r = this.LJI.get(obj)) == null || (interfaceC642720P2t = c642180P0r.h) == null) {
            return true;
        }
        return interfaceC642720P2t.LIZIZ(videoFrame);
    }

    public final void LJIIL(C0P0K videoFrame) {
        C642180P0r c642180P0r;
        InterfaceC642720P2t interfaceC642720P2t;
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        Object obj = videoFrame.LJI.get("interact_id");
        if (obj != null && (c642180P0r = this.LJI.get(obj)) != null && (interfaceC642720P2t = c642180P0r.h) != null) {
            interfaceC642720P2t.LIZ(videoFrame);
        }
    }

    public final void LJIILIIL(boolean z) {
        this.LIZLLL = z;
        Iterator<Map.Entry<String, C642180P0r>> it = this.LJI.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().c = z;
        }
    }

    public final void LJIILL(boolean z) {
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSingleViewMode old=");
            sb.append(c0p1mLIZ.LJIIJJI());
            sb.append(" new=");
            sb.append(z);
            C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
            c0p1mLIZ.LJJJIL = z;
            C0P1F.LIZIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "singleViewMode", Boolean.valueOf(z));
        }
    }

    public final void LJIIZILJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUnSubscribeScreenStream old=");
        sb.append(this.LJFF);
        sb.append(" new=");
        sb.append(z);
        C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
        this.LJFF = z;
    }

    public final void LJIILJJIL(RemoteStreamKey remoteStreamKey, VideoSuperResolutionMode mode) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        Intrinsics.checkNotNullParameter(remoteStreamKey, "remoteStreamKey");
        Intrinsics.checkNotNullParameter(mode, "mode");
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LJIJ(remoteStreamKey, mode);
        }
    }

    public final void LJIILLIIL(String interactId, boolean z) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C642180P0r c642180P0r = this.LJI.get(interactId);
        if (c642180P0r != null) {
            c642180P0r.c = z;
        }
    }

    public final void LJ(boolean z, boolean z2) {
        this.LJ = z;
        for (Map.Entry<String, C642180P0r> entry : this.LJI.entrySet()) {
            entry.getValue().LIZ(z);
            InterfaceC642720P2t interfaceC642720P2t = entry.getValue().h;
            if (interfaceC642720P2t != null) {
                interfaceC642720P2t.LJ();
            }
        }
        if (!z2) {
            LJIIIZ(!z, "enableAllRemoteRender");
        }
    }

    public final void LJIIIZ(boolean z, String str) {
        C0P20 c0p20LIZJ;
        int iLJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteAllRemoteVideoStreams mute=");
        sb.append(z);
        sb.append(" reason=");
        sb.append(str);
        C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(LJFF())) != null) {
            if (z) {
                iLJIIJ = c0p20LIZJ.LJI();
            } else {
                iLJIIJ = c0p20LIZJ.LJIIJ();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("muteAllRemoteVideoStreams rtcRoomId=");
            sb2.append(LJFF());
            sb2.append(" mute=");
            sb2.append(z);
            sb2.append(" reason=");
            sb2.append(str);
            sb2.append(" result=");
            sb2.append(iLJIIJ);
            C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb2));
        }
    }

    public final void LJIIJ(String interactId, boolean z) {
        C0P20 c0p20LIZJ;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteRemoteVideoStream interactId=");
        sb.append(interactId);
        sb.append(" mute=");
        sb.append(z);
        sb.append(" reason=");
        sb.append("");
        C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb));
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(LJFF())) != null) {
            if (z) {
                c0p20LIZJ.LJIILIIL(interactId, StreamIndex.STREAM_INDEX_MAIN, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO);
            } else {
                c0p20LIZJ.LJ(interactId, StreamIndex.STREAM_INDEX_MAIN, MediaStreamType.RTC_MEDIA_STREAM_TYPE_VIDEO);
            }
            Unit unit = Unit.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("muteRemoteVideoStream rtcRoomId=");
            sb2.append(LJFF());
            sb2.append(" interactId=");
            sb2.append(interactId);
            sb2.append(" mute=");
            sb2.append(z);
            sb2.append(" reason=");
            sb2.append("");
            sb2.append(" result=");
            sb2.append(unit);
            C0P9S.LIZJ("Video_VideoSubscribeManager", StringBuilderCache.release(sb2));
        }
    }
}
