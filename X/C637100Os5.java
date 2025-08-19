package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.utils.TEBundle;
import com.xiaomi.push.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Os5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637100Os5 {
    public volatile VideoMixer LIZ;
    public volatile C637110Os6 LIZIZ;
    public volatile int LJ;
    public boolean LJFF;
    public final List<InterfaceC637160OsB> LIZJ = new CopyOnWriteArrayList();
    public int LIZLLL = 10;
    public final Map<Integer, Integer> LJI = new ConcurrentHashMap();

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Os6] */
    public final synchronized void LJ() {
        VideoMixer videoMixer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LIZIZ("VideoMixInit", StringBuilderCache.release(sb));
        if (this.LIZ == null) {
            this.LIZ = new VideoMixer();
        }
        if (this.LIZIZ == null) {
            this.LIZIZ = new AbstractC629650Og4() { // from class: X.0Os6
                @Override // X.AbstractC629650Og4
                public final void LIZ() {
                    Iterator it = ((CopyOnWriteArrayList) this.a.LIZJ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC637160OsB) it.next()).LIZIZ();
                        C637100Os5 c637100Os5 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("");
                        sb2.append(this);
                        sb2.append(",listener=,TimeStamp=");
                        sb2.append(System.currentTimeMillis());
                        String strRelease = StringBuilderCache.release(sb2);
                        c637100Os5.getClass();
                        C637100Os5.LIZIZ("MixerVideoFrameOnDiscarded", strRelease);
                    }
                }

                @Override // X.AbstractC629650Og4
                public final void LIZIZ(VideoFrame videoFrame) {
                    Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
                    int i = this.a.LJ;
                    C637100Os5 c637100Os5 = this.a;
                    if (i < c637100Os5.LIZLLL) {
                        c637100Os5.LJ++;
                        this.a.LJFF = false;
                    } else {
                        c637100Os5.LJ = 0;
                        this.a.LJFF = true;
                    }
                    Iterator it = ((CopyOnWriteArrayList) this.a.LIZJ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC637160OsB) it.next()).LIZ(videoFrame);
                        if (this.a.LJFF) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("");
                            sb2.append(this);
                            sb2.append(",listener=,TimeStamp=");
                            sb2.append(System.currentTimeMillis());
                            C637100Os5.LIZIZ("MixerVideoFrameOnFrame", StringBuilderCache.release(sb2));
                        }
                    }
                }
            };
            C637110Os6 c637110Os6 = this.LIZIZ;
            if (c637110Os6 != null && (videoMixer = this.LIZ) != null) {
                videoMixer.addVideoSink(c637110Os6);
            }
        }
    }

    public final synchronized void LJI() {
        VideoMixer videoMixer;
        if (this.LIZ != null) {
            Iterator it = ((ConcurrentHashMap) this.LJI).keySet().iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                VideoMixer videoMixer2 = this.LIZ;
                if (videoMixer2 != null) {
                    videoMixer2.removeTrack(iIntValue);
                }
            }
            C637110Os6 c637110Os6 = this.LIZIZ;
            if (c637110Os6 != null && (videoMixer = this.LIZ) != null) {
                videoMixer.removeVideoSink(c637110Os6);
            }
        }
        ((CopyOnWriteArrayList) this.LIZJ).clear();
        if (this.LIZ != null) {
            VideoMixer videoMixer3 = this.LIZ;
            if (videoMixer3 != null) {
                videoMixer3.release();
            }
            this.LIZ = null;
        }
        if (this.LIZIZ != null) {
            C637110Os6 c637110Os62 = this.LIZIZ;
            if (c637110Os62 != null) {
                c637110Os62.release();
            }
            this.LIZIZ = null;
        }
        ((ConcurrentHashMap) this.LJI).clear();
        this.LJ = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append("release TimeStamp=");
        sb.append(System.currentTimeMillis());
        LIZIZ(BuildConfig.BUILD_TYPE, StringBuilderCache.release(sb));
    }

    public final void LIZ(InterfaceC637160OsB interfaceC637160OsB) {
        if (interfaceC637160OsB != null) {
            ((CopyOnWriteArrayList) this.LIZJ).add(interfaceC637160OsB);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",listener=");
            sb.append(interfaceC637160OsB);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LIZIZ("addCustomVideoFrameMixListener", StringBuilderCache.release(sb));
        }
    }

    public final void LIZLLL(boolean z) {
        VideoMixer videoMixer;
        if (this.LIZ != null && (videoMixer = this.LIZ) != null) {
            videoMixer.setEnable(z);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",enableMix=");
        sb.append(z);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LIZIZ("enableMix", StringBuilderCache.release(sb));
    }

    public final void LJII(InterfaceC637160OsB interfaceC637160OsB) {
        if (interfaceC637160OsB != null) {
            ((CopyOnWriteArrayList) this.LIZJ).remove(interfaceC637160OsB);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",listener=");
            sb.append(interfaceC637160OsB);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LIZIZ("removeCustomVideoFrameMixListener", StringBuilderCache.release(sb));
        }
    }

    public final void LJIIIIZZ(int i) {
        if (this.LIZ != null) {
            VideoMixer videoMixer = this.LIZ;
            if (videoMixer != null) {
                videoMixer.removeTrack(i);
            }
            ((ConcurrentHashMap) this.LJI).remove(Integer.valueOf(i));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",trackId=");
            sb.append(i);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LIZIZ("removeTrack", StringBuilderCache.release(sb));
        }
    }

    public final void LJIIIZ(TEBundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (this.LIZ != null) {
            VideoMixer videoMixer = this.LIZ;
            if (videoMixer != null) {
                videoMixer.setParameter(bundle);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(",bundle=");
            sb.append(bundle);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LIZIZ("setParameter", StringBuilderCache.release(sb));
        }
    }

    public final int LIZJ(VideoMixer.VideoMixerDescription description) {
        int iCreateTrack;
        Intrinsics.checkNotNullParameter(description, "description");
        if (this.LIZ == null) {
            return 0;
        }
        VideoMixer videoMixer = this.LIZ;
        if (videoMixer != null) {
            iCreateTrack = videoMixer.createTrack(description);
        } else {
            iCreateTrack = -1;
        }
        ((ConcurrentHashMap) this.LJI).put(Integer.valueOf(iCreateTrack), 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(this);
        sb.append(",description=");
        sb.append(description);
        sb.append(",trackId=");
        sb.append(iCreateTrack);
        sb.append(",TimeStamp=");
        sb.append(System.currentTimeMillis());
        LIZIZ("createTrack", StringBuilderCache.release(sb));
        return iCreateTrack;
    }

    public static void LIZIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomVideoFrameMixer#");
        sb.append(str);
        C0P9S.LIZJ(StringBuilderCache.release(sb), str2);
    }

    public final void LJFF(int i, VideoFrame videoFrame) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(videoFrame, "videoFrame");
        if (this.LIZ != null) {
            Integer num = (Integer) ((ConcurrentHashMap) this.LJI).get(Integer.valueOf(i));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue < this.LIZLLL) {
                Integer numValueOf = Integer.valueOf(i);
                ((ConcurrentHashMap) this.LJI).put(numValueOf, Integer.valueOf(iIntValue + 1));
            } else {
                ((ConcurrentHashMap) this.LJI).put(Integer.valueOf(i), 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(this);
                sb.append(",trackId=");
                sb.append(i);
                sb.append(",TimeStamp=");
                sb.append(System.currentTimeMillis());
                LIZIZ("trackMixFrame", StringBuilderCache.release(sb));
            }
            VideoMixer videoMixer = this.LIZ;
            if (videoMixer != null) {
                videoMixer.mixFrame(i, videoFrame);
            }
        }
    }

    public final void LJIIJ(int i, VideoMixer.VideoMixerDescription description) {
        Intrinsics.checkNotNullParameter(description, "description");
        if (this.LIZ != null) {
            VideoMixer videoMixer = this.LIZ;
            if (videoMixer != null) {
                videoMixer.updateDescription(i, description);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(this);
            sb.append(", description=");
            sb.append(description);
            sb.append(",trackId=");
            sb.append(i);
            sb.append(",TimeStamp=");
            sb.append(System.currentTimeMillis());
            LIZIZ("updateDescription", StringBuilderCache.release(sb));
        }
    }
}
