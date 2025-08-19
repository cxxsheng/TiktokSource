package X;

import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoSourceType;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P1N, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0P1N {
    public final InterfaceC642470P1u LIZ;
    public final C0P1R LIZIZ;
    public C637100Os5 LIZJ;
    public final AtomicBoolean LIZLLL;
    public final AtomicBoolean LJ;
    public final AtomicBoolean LJFF;
    public final List<LiveCore.ILiveCoreVideoFrameAvailableListener> LJI;
    public boolean LJII;

    public final boolean LIZJ() {
        return this.LIZLLL.get();
    }

    public final boolean LIZLLL() {
        return this.LJ.get();
    }

    public final boolean LJ() {
        return this.LJFF.get();
    }

    public final C637100Os5 LIZIZ() {
        int iIntValue;
        Integer num;
        if (this.LIZJ == null) {
            C637100Os5 c637100Os5 = new C637100Os5();
            this.LIZJ = c637100Os5;
            C0P1M c0p1mLIZ = this.LIZ.LIZ();
            if (c0p1mLIZ != null) {
                Object objLIZ = C0P1F.LIZ(c0p1mLIZ, c0p1mLIZ.LIZ, "videoFrameLogFrequencyControlSize");
                if ((objLIZ instanceof Integer) && (num = (Integer) objLIZ) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = c0p1mLIZ.LJIILIIL;
                }
            } else {
                iIntValue = 10;
            }
            c637100Os5.LIZLLL = iIntValue;
        }
        return this.LIZJ;
    }

    public final synchronized void LIZ(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        if (iLiveCoreVideoFrameAvailableListener != null) {
            ((ArrayList) this.LJI).add(iLiveCoreVideoFrameAvailableListener);
        }
    }

    public final synchronized void LJI(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener) {
        if (iLiveCoreVideoFrameAvailableListener != null) {
            ((ArrayList) this.LJI).remove(iLiveCoreVideoFrameAvailableListener);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        VideoDenoiseMode videoDenoiseMode;
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            if (z) {
                videoDenoiseMode = VideoDenoiseMode.VIDEO_DENOISE_MODE_AUTO;
            } else {
                videoDenoiseMode = VideoDenoiseMode.VIDEO_DENOISE_MODE_OFF;
            }
            interfaceC642410P1oLIZ.LJ(videoDenoiseMode);
        }
    }

    public C0P1N(LiveLinkService linkService) {
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        this.LIZ = linkService;
        this.LIZIZ = new C0P1R();
        this.LIZLLL = new AtomicBoolean(false);
        this.LJ = new AtomicBoolean(false);
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new ArrayList();
    }

    public final void LJFF(boolean z) {
        String str;
        C0P2N c0p2n;
        C0P2M c0p2m;
        InterfaceC642710P2s interfaceC642710P2sLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (interfaceC642710P2sLJIIIIZZ != null) {
            C0P35 c0p35LIZJ = this.LIZ.LIZJ();
            if (c0p35LIZJ == null || (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) == null || (c0p2m = c0p2n.LIZJ) == null || (str = c0p2m.LIZIZ) == null) {
                str = "";
            }
            C0P20 c0p20LIZJ = interfaceC642710P2sLJIIIIZZ.LIZJ(str);
            if (c0p20LIZJ != null) {
                this.LJII = z;
                c0p20LIZJ.LJII(!z);
            }
        }
    }

    public final void LJII(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCustomExternalFramePublishEnable before=");
        sb.append(this.LJ.get());
        sb.append(" enable=");
        sb.append(z);
        C0P9S.LIZJ("Video_VideoPublishManager", StringBuilderCache.release(sb));
        this.LJ.set(z);
    }

    public final void LJIIJ(boolean z) {
        VideoSourceType videoSourceType;
        InterfaceC642410P1o interfaceC642410P1oLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRTCIntervalBlackFrameEnable call originValue=");
        sb.append(this.LIZLLL.get());
        sb.append(" setValue=");
        sb.append(z);
        C0P9S.LIZJ("Video_VideoPublishManager", StringBuilderCache.release(sb));
        if (z) {
            videoSourceType = VideoSourceType.VIDEO_SOURCE_TYPE_INTERNAL;
        } else {
            videoSourceType = VideoSourceType.VIDEO_SOURCE_TYPE_EXTERNAL;
        }
        InterfaceC642090P0i interfaceC642090P0iLJIIZILJ = this.LIZ.LJIIZILJ();
        if (interfaceC642090P0iLJIIZILJ != null && (interfaceC642410P1oLIZ = interfaceC642090P0iLJIIZILJ.LIZ()) != null) {
            interfaceC642410P1oLIZ.LIZJ(StreamIndex.STREAM_INDEX_MAIN, videoSourceType);
        }
        this.LIZLLL.set(z);
    }

    public final void LJIIIZ(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPublishVideoCaptureResolution width=");
        sb.append(i);
        sb.append(" height=");
        sb.append(i2);
        C0P9S.LIZJ("Video_VideoPublishManager", StringBuilderCache.release(sb));
        C0P1E c0p1eLJIJJLI = this.LIZ.LJIJJLI();
        if (c0p1eLJIJJLI != null) {
            c0p1eLJIJJLI.adaptedVideoResolution(i, i2);
        }
    }
}
