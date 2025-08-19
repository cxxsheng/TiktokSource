package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.push.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0Os4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637090Os4 implements InterfaceC644820PAv {
    public volatile VideoMixer LIZ;
    public volatile C637120Os7 LIZIZ;
    public C640610Oxk LIZLLL;
    public final List<InterfaceC637150OsA> LIZJ = new CopyOnWriteArrayList();
    public int LJ = 10;
    public volatile int LJFF = 0;
    public boolean LJI = false;
    public final Map<Integer, Integer> LJII = new ConcurrentHashMap();

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Os7] */
    @Override // X.InterfaceC644820PAv
    public final synchronized void init() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LJIIIIZZ("VideoMixInit", StringBuilderCache.release(sb));
        if (this.LIZ == null) {
            this.LIZ = new VideoMixer();
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new VideoSink() { // from class: X.0Os7
                @Override // com.ss.avframework.engine.VideoSink
                public final void OnDiscardedFrame() {
                    Iterator it = ((CopyOnWriteArrayList) this.a.LIZJ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC637150OsA) it.next()).LIZIZ();
                        C637090Os4 c637090Os4 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("");
                        sb2.append(this);
                        sb2.append(",listener=,TimeStamp=");
                        sb2.append(System.currentTimeMillis());
                        c637090Os4.LJIIIIZZ("MixerVideoFrameOnDiscarded", StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.ss.avframework.engine.VideoSink
                public final void onFrame(VideoFrame videoFrame) {
                    int i = this.a.LJFF;
                    C637090Os4 c637090Os4 = this.a;
                    if (i < c637090Os4.LJ) {
                        c637090Os4.LJFF++;
                        this.a.LJI = false;
                    } else {
                        c637090Os4.LJFF = 0;
                        this.a.LJI = true;
                    }
                    Iterator it = ((CopyOnWriteArrayList) this.a.LIZJ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC637150OsA) it.next()).LIZ(videoFrame);
                        C637090Os4 c637090Os42 = this.a;
                        if (c637090Os42.LJI) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(this);
                            sb2.append(",listener=,TimeStamp=");
                            sb2.append(System.currentTimeMillis());
                            c637090Os42.LJIIIIZZ("MixerVideoFrameOnFrame", StringBuilderCache.release(sb2));
                        }
                    }
                }
            };
            this.LIZ.addVideoSink(this.LIZIZ);
        }
    }

    @Override // X.InterfaceC644820PAv
    public final synchronized void release() {
        if (this.LIZ != null) {
            Iterator it = ((ConcurrentHashMap) this.LJII).keySet().iterator();
            while (it.hasNext()) {
                this.LIZ.removeTrack(((Integer) it.next()).intValue());
            }
            this.LIZ.removeVideoSink(this.LIZIZ);
        }
        ((CopyOnWriteArrayList) this.LIZJ).clear();
        if (this.LIZ != null) {
            this.LIZ.release();
            this.LIZ = null;
        }
        if (this.LIZIZ != null) {
            release();
            this.LIZIZ = null;
        }
        ((ConcurrentHashMap) this.LJII).clear();
        this.LJFF = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append("release TimeStamp=");
        sb.append(System.currentTimeMillis());
        LJIIIIZZ(BuildConfig.BUILD_TYPE, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC644820PAv
    public final void LIZ(C644680PAh c644680PAh) {
        ((CopyOnWriteArrayList) this.LIZJ).add(c644680PAh);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",listener=");
        sb.append(c644680PAh);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LJIIIIZZ("addCustomVideoFrameMixListener", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC644820PAv
    public final void LIZJ(TEBundle tEBundle) {
        if (this.LIZ != null) {
            this.LIZ.setParameter(tEBundle);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",bundle=");
            sb.append(tEBundle.toString());
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LJIIIIZZ("setParameter", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC644820PAv
    public final void LIZLLL(int i) {
        if (this.LIZ != null) {
            this.LIZ.removeTrack(i);
            ((ConcurrentHashMap) this.LJII).remove(Integer.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",trackId=");
            sb.append(i);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LJIIIIZZ("removeTrack", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC644820PAv
    public final void LJFF(boolean z) {
        if (this.LIZ != null) {
            this.LIZ.setEnable(z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",enableMix=");
        sb.append(z);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LJIIIIZZ("enableMix", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC644820PAv
    public final void LJI(C644680PAh c644680PAh) {
        ((CopyOnWriteArrayList) this.LIZJ).remove(c644680PAh);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",listener=");
        sb.append(c644680PAh);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LJIIIIZZ("removeCustomVideoFrameMixListener", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC644820PAv
    public final int LIZIZ(VideoMixer.VideoMixerDescription videoMixerDescription) {
        if (this.LIZ == null) {
            return 0;
        }
        int iCreateTrack = this.LIZ.createTrack(videoMixerDescription);
        ((ConcurrentHashMap) this.LJII).put(Integer.valueOf(iCreateTrack), 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",description=");
        sb.append(videoMixerDescription.toString());
        sb.append(",trackId=");
        sb.append(iCreateTrack);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LJIIIIZZ("createTrack", StringBuilderCache.release(sb));
        return iCreateTrack;
    }

    public final void LJIIIIZZ(String str, String str2) {
        C640610Oxk c640610Oxk = this.LIZLLL;
        if (c640610Oxk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CustomVideoFrameMixer#");
            sb.append(str);
            c640610Oxk.LJI(StringBuilderCache.release(sb), str2);
        }
    }

    @Override // X.InterfaceC644820PAv
    public final void LJII(int i, VideoMixer.VideoMixerDescription videoMixerDescription) {
        if (this.LIZ != null) {
            this.LIZ.updateDescription(i, videoMixerDescription);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(", description=");
            sb.append(videoMixerDescription.toString());
            sb.append(",trackId=");
            sb.append(i);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LJIIIIZZ("updateDescription", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC644820PAv
    public final void LJ(int i, VideoFrame videoFrame) {
        if (this.LIZ != null) {
            int iIntValue = ((Integer) ((ConcurrentHashMap) this.LJII).get(Integer.valueOf(i))).intValue();
            if (iIntValue < this.LJ) {
                ((ConcurrentHashMap) this.LJII).put(Integer.valueOf(i), Integer.valueOf(iIntValue + 1));
            } else {
                ((ConcurrentHashMap) this.LJII).put(Integer.valueOf(i), 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(",trackId=");
                sb.append(i);
                sb.append(",TimeStamp=");
                sb.append(System.currentTimeMillis());
                LJIIIIZZ("trackMixFrame", StringBuilderCache.release(sb));
            }
            this.LIZ.mixFrame(i, videoFrame);
        }
    }
}
