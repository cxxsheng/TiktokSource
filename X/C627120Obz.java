package X;

import android.content.Context;
import android.opengl.GLES20;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.live.pipenode.VeLiveFrame;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.live.pipenode.VeLiveVideoFrame;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.ISdkParamsUpdateListener;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.NodeShare;
import com.ss.avframework.utils.VideoFrameStatics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Obz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627120Obz extends VeLivePipeNode implements ISdkParamsUpdateListener {
    public final C627360OcN a;
    public volatile boolean b;
    public final int[] c;
    public final Context d;
    public boolean e;
    public final LiveStreamBuilder f;
    public final NodeShare g;
    public final VideoFrameStatics h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1925m;
    public int n;
    public long o;
    public int p;
    public int q;
    public final int r;

    @Override // com.ss.avframework.livestreamv2.ISdkParamsUpdateListener
    public final void onParamsUpdate() throws JSONException {
        AbstractC627160Oc3 abstractC627160Oc3;
        try {
            new JSONObject().put("bitrateRatios", this.f.getPushBase().bitrateRatio);
            C627360OcN c627360OcN = this.a;
            if (c627360OcN != null && (abstractC627160Oc3 = c627360OcN.LIZ) != null) {
                abstractC627160Oc3.LIZLLL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.bm.BmfFiltersNode", "onParamsUpdate", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final JSONObject nodeLogInfo() throws JSONException {
        JSONObject jSONObjectNodeLogInfo = super.nodeLogInfo();
        float realRatePerSecond = this.h.getRealRatePerSecond();
        this.k = Math.round(realRatePerSecond);
        this.n = Math.round(realRatePerSecond);
        try {
            jSONObjectNodeLogInfo.put("input_capture_width", this.i);
            jSONObjectNodeLogInfo.put("input_capture_height", this.j);
            jSONObjectNodeLogInfo.put("input_capture_fps", this.k);
            jSONObjectNodeLogInfo.put("output_capture_width", this.l);
            jSONObjectNodeLogInfo.put("output_capture_height", this.f1925m);
            jSONObjectNodeLogInfo.put("output_capture_fps", this.n);
            jSONObjectNodeLogInfo.put("cost_time", this.o);
            jSONObjectNodeLogInfo.put("last_error_code", this.p);
            jSONObjectNodeLogInfo.put("error_count", this.q);
            jSONObjectNodeLogInfo.put("status", this.r);
            return jSONObjectNodeLogInfo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.bm.BmfFiltersNode", "nodeLogInfo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObjectNodeLogInfo;
        }
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onSetStatus(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Enter onSetStatus, status is ");
        sb.append(i);
        AVLog.i("BmfNode", StringBuilderCache.release(sb));
        if (i == VeLivePipeNode.VeLiveStatusNull) {
            AVLog.i("BmfNode", "Enter releaseTexture");
            int[] iArr = this.c;
            if (iArr[0] != 0) {
                GLES20.glDeleteTextures(1, iArr, 0);
                this.c[0] = 0;
            }
            release();
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0OcN] */
    public C627120Obz(C627090Obw c627090Obw) {
        super("bmfnode");
        this.a = new C627410OcS() { // from class: X.0OcN
        };
        this.b = true;
        this.c = new int[1];
        this.e = false;
        this.h = null;
        this.i = -1;
        this.j = -1;
        this.k = -1;
        this.l = -1;
        this.f1925m = -1;
        this.n = -1;
        this.o = -1L;
        this.p = -1;
        this.q = 0;
        this.r = VeLivePipeNode.VeLiveStatusPlaying;
        AVLog.i("BmfNode", "Enter BmfFiltersNode with nodeContext");
        this.d = c627090Obw.LJ.getContext();
        LiveStreamBuilder liveStreamBuilder = c627090Obw.LJ;
        this.f = liveStreamBuilder;
        this.g = c627090Obw.LJI;
        liveStreamBuilder.addSdkParamsListener(this);
        this.h = new VideoFrameStatics(1000);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.0OcO] */
    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public final boolean onProcess(VeLiveFrame veLiveFrame, boolean z) {
        int i;
        int iLIZJ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z) {
            AVLog.e("BmfNode", "frame is not video frame, skip");
            return false;
        }
        if (!this.b) {
            AVLog.e("BmfNode", "BmfNode drop frame cause pre frame is processing");
            return false;
        }
        if (this.a == null) {
            AVLog.e("BmfNode", "mFiltersMgr is null");
            chainVeLiveFrame(veLiveFrame, 0);
            return false;
        }
        if (!this.e) {
            AVLog.i("BmfNode", "Enter onProcess and call initBmfVideoFilters()");
            AVLog.i("BmfNode", "Enter initBmfVideoFilters");
            JSONObject jSONObject = this.f.getSdkSetting().mPushBase.videoDenoiseParams;
            if ((this.f.getSdkSetting().mPushBase.videoAlgorithm & 8) != 0 && jSONObject != null) {
                AVLog.i("BmfNode", "Try to call initVideoDenoiseFilterSync");
                try {
                    LIZ(this.d, jSONObject, new InterfaceC627400OcR() { // from class: X.0OcO
                    });
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.nodes.bm.BmfFiltersNode", "inbmvifil8", "java/lang/Exception", ProfileManager.VERSION);
                    AVLog.e("BmfNode", "catch initVideoDenoiseFilterSync error");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            this.e = true;
            AVLog.i("BmfNode", "Call initBmfVideoFilters() finished");
        }
        NodeShare nodeShare = this.g;
        if (nodeShare != null) {
            nodeShare.getIso();
            this.g.getCameraType();
        }
        if (this.a.LIZ != null && (veLiveFrame instanceof VeLiveVideoFrame)) {
            VeLiveVideoFrame veLiveVideoFrame = (VeLiveVideoFrame) veLiveFrame;
            veLiveVideoFrame.LIZLLL();
            veLiveVideoFrame.LIZLLL();
            veLiveVideoFrame.LIZJ(new float[16]);
            int iLJFF = veLiveVideoFrame.LJFF();
            int iLIZIZ = veLiveVideoFrame.LIZIZ();
            long jLJ = veLiveVideoFrame.LJ();
            veLiveVideoFrame.LJI();
            this.i = iLJFF;
            this.j = iLIZIZ;
            boolean zLIZ = this.a.LIZ.LIZ();
            if (!zLIZ) {
                int[] iArr = this.c;
                if (iArr[0] == 0) {
                    GLES20.glGenTextures(1, iArr, 0);
                    GLES20.glActiveTexture(33984);
                    GLES20.glBindTexture(3553, this.c[0]);
                    GLES20.glTexParameterf(3553, 10241, GlUtil.getFilterType(9728));
                    GLES20.glTexParameterf(3553, 10240, GlUtil.getFilterType(9729));
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    GLES20.glBindTexture(3553, 0);
                    GLES20.glBindTexture(3553, this.c[0]);
                    i = iLIZIZ;
                    GLES20.glTexImage2D(3553, 0, 6408, iLJFF, iLIZIZ, 0, 6408, 5121, null);
                    GLES20.glBindTexture(3553, 0);
                } else {
                    i = iLIZIZ;
                }
                iLIZJ = this.a.LIZ.LIZJ();
            } else {
                i = iLIZIZ;
                iLIZJ = this.a.LIZ.LIZJ();
            }
            this.l = iLJFF;
            this.f1925m = i;
            this.p = iLIZJ;
            if (iLIZJ == 0) {
                if (!zLIZ) {
                    VeLiveVideoFrame veLiveVideoFrameLIZ = VeLiveVideoFrame.LIZ(this.c, false, new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f}, iLJFF, i, jLJ, new InterfaceC627340OcL() { // from class: X.0OcI
                        @Override // X.InterfaceC627340OcL
                        public final void onRelease() {
                            this.LIZ.b = true;
                        }
                    });
                    this.b = false;
                    chainVeLiveFrame(veLiveVideoFrameLIZ, 0);
                    veLiveVideoFrameLIZ.release();
                } else {
                    chainVeLiveFrame(veLiveFrame, 0);
                }
                VideoFrameStatics videoFrameStatics = this.h;
                if (videoFrameStatics != null) {
                    videoFrameStatics.add();
                }
                this.o = System.currentTimeMillis() - jCurrentTimeMillis;
                return true;
            }
            chainVeLiveFrame(veLiveFrame, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Bmf Denoise error, code is ");
            sb.append(iLIZJ);
            AVLog.e("BmfNode", StringBuilderCache.release(sb));
            int i2 = this.q + 1;
            this.q = i2;
            if (i2 < 0) {
                this.q = 0;
            }
            return false;
        }
        chainVeLiveFrame(veLiveFrame, 0);
        AVLog.e("BmfNode", "mVideoDenoiseFilter is null or frame is not video frame");
        return false;
    }
}
