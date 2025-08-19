package X;

import com.bytedance.live.livelink.kmp.api.base.video.Status;
import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P1Q, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0P1Q implements C0P1Y {
    public final InterfaceC642470P1u LIZ;
    public final C0P3N LIZIZ;
    public final C0P1O LIZJ;
    public final Set<String> LIZLLL;

    public void LJIIJJI() {
    }

    @Override // X.C0P1Y
    public final C0P3N LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.C0P1Y
    public final C0P1O LJFF() {
        return this.LIZJ;
    }

    @Override // X.C0P1Y
    public final void LJI() {
        C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            c0p1eLJIJJLI.stop();
        }
    }

    public final String LJIIIIZZ() {
        C0P2N c0p2n;
        C0P2M c0p2m;
        String str;
        C0P35 c0p35LIZJ = this.LIZ.LIZJ();
        if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null && (str = c0p2m.LIZIZ) != null) {
            return str;
        }
        return "";
    }

    public final String LJIIIZ() {
        C0P2N c0p2n;
        C0P2M c0p2m;
        C0P35 c0p35LIZJ = this.LIZ.LIZJ();
        if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
            return c0p2m.LJ;
        }
        return null;
    }

    public void LJIIJ() {
        InterfaceC642540P2b interfaceC642540P2bLJIILL;
        C0P3N c0p3n = this.LIZIZ;
        c0p3n.LIZIZ.LJIIIZ();
        ((ArrayList) c0p3n.LJI).clear();
        this.LIZJ.LJIJI();
        for (String str : this.LIZLLL) {
            if (str != null && (interfaceC642540P2bLJIILL = this.LIZ.LJIILL()) != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LIZLLL.clear();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0P3N] */
    public C0P1Q(final LiveLinkService linkService) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.LIZ = linkService;
        this.LIZIZ = new C0P1N(linkService) { // from class: X.0P3N
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(linkService);
                Intrinsics.checkNotNullParameter(linkService, "linkService");
            }
        };
        this.LIZJ = new C0P1O(linkService);
        this.LIZLLL = new LinkedHashSet();
    }

    @Override // X.C0P1Y
    public final void LJII(boolean z) {
        C0P3N c0p3n = this.LIZIZ;
        c0p3n.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableFramePublish before=");
        sb.append(c0p3n.LJFF.get());
        sb.append(" new=");
        sb.append(z);
        C0P9S.LIZJ("Video_VideoPublishManager", StringBuilderCache.release(sb));
        c0p3n.LJFF.set(z);
    }

    @Override // X.C0P1Y
    public void stop(boolean z) {
        boolean zBooleanValue;
        Boolean bool;
        C0P1E c0p1eLJIJJLI;
        IInputVideoStream originInputVideoStream;
        if (!z && (c0p1eLJIJJLI = this.LIZ.LJIJJLI()) != null && (originInputVideoStream = c0p1eLJIJJLI.getOriginInputVideoStream()) != null) {
            VideoMixer.VideoMixerDescription videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
            Intrinsics.checkNotNullExpressionValue(videoMixerDescriptionFILL, "FILL()");
            videoMixerDescriptionFILL.setMode(2);
            originInputVideoStream.setMixerDescription(videoMixerDescriptionFILL);
        }
        C0P1M c0p1mLIZ = this.LIZ.LIZ();
        if (c0p1mLIZ != null) {
            Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "needResetLayoutAfterInteract");
            if ((objLIZ instanceof Boolean) && (bool = (Boolean) objLIZ) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = c0p1mLIZ.LJJJJ;
            }
            if (zBooleanValue) {
                C0P9S.LIZJ("CommonVideoManager", "resetLayer");
                LJIIJJI();
            }
        }
        C0P3N c0p3n = this.LIZIZ;
        C0P1R c0p1r = c0p3n.LIZIZ;
        c0p1r.getClass();
        c0p1r.LIZLLL = Status.STOPPED;
        Iterator<C0P1W> it = c0p1r.LIZJ.iterator();
        while (it.hasNext()) {
            it.next().stop();
        }
        C0P1E c0p1eLJIJJLI2 = c0p3n.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI2 != null) {
            c0p3n.LJIIIZ(c0p1eLJIJJLI2.LJI(), c0p1eLJIJJLI2.LIZLLL());
        }
        c0p3n.LJ.set(false);
        C637100Os5 c637100Os5 = c0p3n.LIZJ;
        if (c637100Os5 != null) {
            c637100Os5.LIZLLL(false);
        }
        C637100Os5 c637100Os52 = c0p3n.LIZJ;
        if (c637100Os52 != null) {
            c637100Os52.LJI();
        }
        c0p3n.LIZJ = null;
        this.LIZJ.LJIJJLI();
        LJII(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01e6  */
    @Override // X.C0P1Y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int start(boolean r21) {
        /*
            Method dump skipped, instructions count: 632
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0P1Q.start(boolean):int");
    }

    @Override // X.C0P1Y
    public final C0P1W LJ(VideoPipelineType pipelineType, String nameStr) {
        Intrinsics.checkNotNullParameter(pipelineType, "pipelineType");
        Intrinsics.checkNotNullParameter(nameStr, "nameStr");
        int i = C642270P1a.LIZ[pipelineType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return this.LIZJ.LIZIZ.LIZIZ(nameStr);
        }
        return this.LIZIZ.LIZIZ.LIZIZ(nameStr);
    }

    @Override // X.C0P1Y
    public final boolean LIZ(VideoPipelineType pipelineType, String toDeleteNodeName) {
        C0P1R c0p1r;
        Intrinsics.checkNotNullParameter(pipelineType, "pipelineType");
        Intrinsics.checkNotNullParameter(toDeleteNodeName, "toDeleteNodeName");
        if (pipelineType == VideoPipelineType.VIDEO_RTC_PUBLISH_PIPELINE) {
            c0p1r = this.LIZIZ.LIZIZ;
        } else {
            c0p1r = this.LIZJ.LIZIZ;
        }
        if (c0p1r.LIZIZ(toDeleteNodeName) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteVideoNode call but toDeleteNodeName=");
            sb.append(toDeleteNodeName);
            sb.append(" not exist");
            C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb));
            return false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("deleteVideoNode call toDeleteNodeName=");
        sb2.append(toDeleteNodeName);
        C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb2));
        C0P1W c0p1wLIZIZ = c0p1r.LIZIZ(toDeleteNodeName);
        if (c0p1wLIZIZ != null) {
            if (c0p1r.LIZJ.contains(c0p1wLIZIZ)) {
                Iterator<C0P1W> it = c0p1wLIZIZ.LIZ().iterator();
                while (it.hasNext()) {
                    C0P1W it2 = it.next();
                    Intrinsics.checkNotNullExpressionValue(it2, "it");
                    C0P1R.LIZ(it2, c0p1wLIZIZ);
                }
                Iterator<C0P1W> it3 = c0p1wLIZIZ.LIZIZ().iterator();
                while (it3.hasNext()) {
                    C0P1W it4 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                    C0P1R.LIZ(c0p1wLIZIZ, it4);
                }
                int i = C0P1V.LIZIZ[c0p1wLIZIZ.getType().ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        c0p1r.LIZJ.remove(c0p1wLIZIZ);
                    } else {
                        Set<C0P1T> set = c0p1r.LIZIZ;
                        Intrinsics.checkNotNull(c0p1wLIZIZ, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.core.video.pipeline.VideoOutputNode");
                        set.remove(c0p1wLIZIZ);
                        c0p1r.LIZJ.remove(c0p1wLIZIZ);
                    }
                } else {
                    Set<C0P1S> set2 = c0p1r.LIZ;
                    Intrinsics.checkNotNull(c0p1wLIZIZ, "null cannot be cast to non-null type com.bytedance.live.livelink.kmp.api.core.video.pipeline.VideoInputNode");
                    set2.remove(c0p1wLIZIZ);
                    c0p1r.LIZJ.remove(c0p1wLIZIZ);
                }
            }
            int i2 = C0P1V.LIZ[c0p1wLIZIZ.getStatus().ordinal()];
            if (i2 != 1) {
                if (i2 != 2 && i2 != 6) {
                    c0p1wLIZIZ.stop();
                    c0p1wLIZIZ.release();
                } else {
                    c0p1wLIZIZ.release();
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("CommonVideoManager ");
        sb3.append(pipelineType);
        c0p1r.LJIIIIZZ(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("CommonVideoManager ");
        sb4.append(pipelineType);
        c0p1r.LJII(StringBuilderCache.release(sb4));
        return true;
    }

    @Override // X.C0P1Y
    public final void LIZJ(String str, String str2, StreamIndex streamIndex, RemoteVideoConfig remoteVideoConfig) {
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ;
        C0P20 c0p20LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoConfig roomId ");
        sb.append(str);
        sb.append(" userId ");
        sb.append(str2);
        sb.append(" streamIndex ");
        sb.append(streamIndex);
        sb.append(" remoteVideoConfig ");
        sb.append(remoteVideoConfig);
        C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb));
        if (str2 != null && streamIndex != null && (interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ()) != null && (c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(str)) != null) {
            c0p20LIZJ.LJIIJJI(str2, streamIndex, remoteVideoConfig);
        }
    }

    @Override // X.C0P1Y
    public final boolean LIZLLL(VideoPipelineType pipelineType, C0P1W toInsertNode, List<String> preNodesName, List<String> nextNodesName) {
        C0P1R c0p1r;
        Intrinsics.checkNotNullParameter(pipelineType, "pipelineType");
        Intrinsics.checkNotNullParameter(toInsertNode, "toInsertNode");
        Intrinsics.checkNotNullParameter(preNodesName, "preNodesName");
        Intrinsics.checkNotNullParameter(nextNodesName, "nextNodesName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertVideoNode call toInsertNodeName=");
        sb.append(toInsertNode.getName());
        sb.append(" preNodesName=");
        sb.append(preNodesName);
        sb.append(" nextNodesName=");
        sb.append(nextNodesName);
        C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb));
        if (pipelineType == VideoPipelineType.VIDEO_RTC_PUBLISH_PIPELINE) {
            c0p1r = this.LIZIZ.LIZIZ;
        } else {
            c0p1r = this.LIZJ.LIZIZ;
        }
        if (c0p1r.LIZIZ(toInsertNode.getName()) == null) {
            c0p1r.LIZJ(toInsertNode);
            Iterator<String> it = preNodesName.iterator();
            while (it.hasNext()) {
                C0P1W c0p1wLIZIZ = c0p1r.LIZIZ(it.next());
                if (c0p1wLIZIZ != null) {
                    Iterator<String> it2 = nextNodesName.iterator();
                    while (it2.hasNext()) {
                        C0P1W c0p1wLIZIZ2 = c0p1r.LIZIZ(it2.next());
                        if (c0p1wLIZIZ2 != null) {
                            C0P1R.LIZ(c0p1wLIZIZ, c0p1wLIZIZ2);
                        }
                    }
                }
            }
            Iterator<String> it3 = preNodesName.iterator();
            while (it3.hasNext()) {
                C0P1W c0p1wLIZIZ3 = c0p1r.LIZIZ(it3.next());
                if (c0p1wLIZIZ3 != null) {
                    C0P1R.LJ(c0p1wLIZIZ3, toInsertNode);
                }
            }
            Iterator<String> it4 = nextNodesName.iterator();
            while (it4.hasNext()) {
                C0P1W c0p1wLIZIZ4 = c0p1r.LIZIZ(it4.next());
                if (c0p1wLIZIZ4 != null) {
                    C0P1R.LJ(toInsertNode, c0p1wLIZIZ4);
                }
            }
            int i = C0P1V.LIZ[c0p1r.LIZLLL.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            if (i == 6) {
                                toInsertNode.init();
                                toInsertNode.start();
                                toInsertNode.stop();
                            }
                        } else {
                            toInsertNode.init();
                            toInsertNode.start();
                        }
                    } else {
                        toInsertNode.init();
                        toInsertNode.start();
                        toInsertNode.pause();
                        toInsertNode.resume();
                    }
                } else {
                    toInsertNode.init();
                    toInsertNode.start();
                    toInsertNode.pause();
                }
            } else {
                toInsertNode.init();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommonVideoManager ");
            sb2.append(pipelineType);
            c0p1r.LJIIIIZZ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("CommonVideoManager ");
            sb3.append(pipelineType);
            c0p1r.LJII(StringBuilderCache.release(sb3));
            return true;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("insertVideoNode call but toInsertNodeName=");
        sb4.append(toInsertNode.getName());
        sb4.append(" already exist");
        C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb4));
        return false;
    }
}
