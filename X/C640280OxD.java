package X;

import android.os.Handler;
import android.util.AndroidRuntimeException;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livelinksdk.statistic.RemoteUserStatistics;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.video.YuvHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.video.IVideoFrame;
import com.ss.bytertc.engine.video.IVideoSink;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OxD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C640280OxD implements IVideoSink {
    public boolean a;
    public boolean b;
    public final C640290OxE c;
    public volatile boolean e;
    public C639910Owc g;
    public ByteBuffer h;
    public boolean i;
    public final C640310OxG j;
    public final String k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f1941m;
    public int n;
    public int o;
    public ByteBuffer p;
    public final boolean q;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public int f1942t;
    public volatile boolean d = true;
    public volatile boolean f = true;
    public boolean r = true;

    @Override // com.ss.bytertc.engine.video.IVideoSink
    public final int getRenderElapse() {
        return 0;
    }

    public final synchronized void LIZIZ() {
        AVLog.debugTrace(new Object[0]);
        if (!this.b) {
            this.b = true;
            this.a = false;
            LIZ();
            this.c.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" released done");
            AVLog.iow("VideoSinkWrapper", StringBuilderCache.release(sb));
        }
    }

    public final void LIZ() {
        AVLog.debugTrace(new Object[0]);
        C639910Owc c639910Owc = this.g;
        this.g = null;
        if (c639910Owc != null) {
            InterfaceC639980Owj interfaceC639980Owj = (InterfaceC639980Owj) ((ConcurrentHashMap) ((C639880OwZ) this.j.LIZJ).LJ).remove(c639910Owc.LIZIZ);
            if (interfaceC639980Owj != c639910Owc) {
                if (interfaceC639980Owj != null) {
                    ((C639910Owc) interfaceC639980Owj).LIZLLL();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("remove ");
                sb.append(c639910Owc.LIZIZ);
                sb.append(": expect ");
                sb.append(c639910Owc);
                sb.append(", actual ");
                sb.append(interfaceC639980Owj);
                String strRelease = StringBuilderCache.release(sb);
                AVLog.iow("InteractVideoSinkFactory", strRelease);
                AVLog.logKibana(5, "InteractVideoSinkFactory", strRelease, null);
            }
            c639910Owc.LIZLLL();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v3, types: [X.0OxF, java.lang.Runnable] */
    public C640280OxD(C640310OxG c640310OxG) throws Exception {
        boolean z;
        boolean z2;
        boolean z3;
        String str;
        String str2;
        AVLog.debugTrace(new Object[0]);
        if (c640310OxG.LIZ != null && c640310OxG.LIZIZ != null && c640310OxG.LJIIJ != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RTCcheckMemberVariable failed: we only have ");
            if (c640310OxG.LIZ == null) {
                str = "";
            } else {
                str = " mInteractId,";
            }
            sb.append(str);
            if (c640310OxG.LIZIZ == null) {
                str2 = "";
            } else {
                str2 = " mInteractEngine,";
            }
            sb.append(str2);
            sb.append(c640310OxG.LJIIJ != null ? " mRemoteRenderEventHandler," : "");
            AVLog.logKibana(6, "VideoRenderConfig", StringBuilderCache.release(sb), null);
            throw new Exception("videoRenderConfig init failed");
        }
        this.j = c640310OxG;
        String str3 = c640310OxG.LIZ;
        this.k = str3;
        c640310OxG.LIZIZ.LJII(str3);
        if (c640310OxG.LJI == Config.ViewType.TEXTURE_VIEW) {
            z2 = true;
        } else {
            z2 = false;
        }
        int i = c640310OxG.LJII;
        InterfaceC639900Owb interfaceC639900Owb = c640310OxG.LIZJ;
        boolean z4 = c640310OxG.LIZLLL;
        C641020OyP c641020OyP = c640310OxG.LJIIL;
        if (c641020OyP.LJJJIL != Config.ChorusCharacter.NO_USE && !c641020OyP.LJJJJ) {
            z3 = true;
        } else {
            z3 = false;
        }
        C639880OwZ c639880OwZ = (C639880OwZ) interfaceC639900Owb;
        c639880OwZ.getClass();
        C639910Owc c639910Owc = new C639910Owc(c639880OwZ.LIZIZ, c639880OwZ.LIZJ, c639880OwZ.LIZLLL, str3, z2, i, z4, c639880OwZ.LIZ, z3);
        ((ConcurrentHashMap) c639880OwZ.LJ).put(str3, c639910Owc);
        this.g = c639910Owc;
        c639910Owc.LJ(this.f);
        final C640290OxE c640290OxE = new C640290OxE(this, str3);
        this.c = c640290OxE;
        synchronized (c640290OxE) {
            c640290OxE.LJ = true;
            ?? r4 = new Runnable() { // from class: X.0OxF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Handler handler;
                    c640290OxE.LIZ();
                    C640290OxE c640290OxE2 = c640290OxE;
                    if (c640290OxE2.LJ && (handler = c640290OxE2.LJI.j.LJIIIIZZ) != null) {
                        handler.postDelayed(c640290OxE2.LJFF, 2000L);
                    }
                }
            };
            c640290OxE.LJFF = r4;
            Handler handler = c640310OxG.LJIIIIZZ;
            if (handler != 0) {
                handler.post(r4);
            }
        }
        this.p = null;
        if (c640310OxG.LJIIL.LJJLIIIJJIZ) {
            this.q = true;
        }
        this.b = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
    @Override // com.ss.bytertc.engine.video.IVideoSink
    public final void onFrame(final IVideoFrame iVideoFrame) {
        C639910Owc c639910Owc;
        Config.VideoOutputFormat videoOutputFormat;
        boolean z;
        if (this.l != iVideoFrame.width()) {
            this.l = iVideoFrame.width();
        }
        if (this.f1941m != iVideoFrame.height()) {
            this.f1941m = iVideoFrame.height();
        }
        if (!this.e && (c639910Owc = this.g) != null && iVideoFrame.width() > 0 && iVideoFrame.height() > 0 && this.a && !this.b) {
            ?? r2 = 0;
            r2 = 0;
            boolean z2 = false;
            ByteBuffer byteBufferAllocateDirect = null;
            if (iVideoFrame.bufferType() == VideoBufferType.GL_TEXTURE) {
                if (this.r) {
                    this.r = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("remote user:");
                    sb.append(this.k);
                    sb.append(" video start texture render width:");
                    sb.append(iVideoFrame.width());
                    sb.append(",height: ");
                    sb.append(iVideoFrame.height());
                    AVLog.logKibana(5, "VideoSinkWrapper", StringBuilderCache.release(sb), null);
                }
                iVideoFrame.addRef();
                int iTextureId = iVideoFrame.textureId();
                if (iVideoFrame.pixelFormat() == VideoPixelFormat.TEXTURE_OES) {
                    videoOutputFormat = Config.VideoOutputFormat.TEXTURE_OES;
                } else {
                    videoOutputFormat = Config.VideoOutputFormat.TEXTURE_2D;
                }
                int iWidth = iVideoFrame.width();
                int iHeight = iVideoFrame.height();
                float[] fArrTextureMatrix = iVideoFrame.textureMatrix();
                long jTimestampUs = iVideoFrame.timestampUs() / 1000;
                RunnableC640230Ox8 runnableC640230Ox8 = new RunnableC640230Ox8(iVideoFrame);
                if (videoOutputFormat == Config.VideoOutputFormat.TEXTURE_OES) {
                    z = true;
                } else {
                    z = false;
                }
                c639910Owc.LIZJ(iTextureId, z, iWidth, iHeight, fArrTextureMatrix, jTimestampUs, false, runnableC640230Ox8);
            } else {
                if (iVideoFrame.pixelFormat() == VideoPixelFormat.I420) {
                    int iWidth2 = iVideoFrame.width();
                    int iHeight2 = iVideoFrame.height();
                    int i = (iWidth2 * iHeight2) + (((iWidth2 + 1) / 2) * ((iHeight2 + 1) / 2) * 2);
                    if (this.q) {
                        if (iWidth2 != this.n || iHeight2 != this.o || this.p == null) {
                            this.p = ByteBuffer.allocateDirect(i);
                            this.n = iWidth2;
                            this.o = iHeight2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("use VideoFrameOpt, uid:");
                            sb2.append(this.k);
                            AVLog.iow("VideoSinkWrapper", StringBuilderCache.release(sb2));
                        }
                        this.p.clear();
                        byteBufferAllocateDirect = this.p;
                    } else {
                        byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                    }
                    YuvHelper.I420Copy(iVideoFrame.planeData(0), iVideoFrame.planeStride(0), iVideoFrame.planeData(1), iVideoFrame.planeStride(1), iVideoFrame.planeData(2), iVideoFrame.planeStride(2), byteBufferAllocateDirect, iWidth2, iHeight2);
                    byteBufferAllocateDirect.position(0);
                } else if (iVideoFrame.pixelFormat() == VideoPixelFormat.NV12) {
                    int iWidth3 = iVideoFrame.width();
                    int iHeight3 = iVideoFrame.height();
                    int i2 = iWidth3 * iHeight3;
                    int i3 = (((iWidth3 + 1) / 2) * ((iHeight3 + 1) / 2) * 2) + i2;
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(i3);
                    ByteBuffer byteBufferPlaneData = iVideoFrame.planeData(0);
                    ByteBuffer byteBufferPlaneData2 = iVideoFrame.planeData(1);
                    int iPlaneStride = iVideoFrame.planeStride(0);
                    int iPlaneStride2 = iVideoFrame.planeStride(1);
                    int i4 = i2 / 4;
                    byteBufferPlaneData.rewind();
                    byte[] bArr = new byte[i3];
                    int i5 = 0;
                    while (i5 < iHeight3) {
                        for (int i6 = 0; i6 < iWidth3; i6++) {
                            bArr[(i5 * iWidth3) + i6] = byteBufferPlaneData.get((i5 * iPlaneStride) + i6);
                        }
                        i5++;
                        z2 = false;
                    }
                    byteBufferPlaneData2.rewind();
                    for (int i7 = 0; i7 < i4; i7++) {
                        int i8 = iWidth3 / 2;
                        int i9 = ((i7 / i8) * iPlaneStride2) + ((i7 % i8) * 2);
                        bArr[i2 + i7] = byteBufferPlaneData2.get(i9);
                        bArr[i2 + i4 + i7] = byteBufferPlaneData2.get(i9 + 1);
                    }
                    byteBufferAllocateDirect.put(bArr);
                    byteBufferAllocateDirect.position(z2 ? 1 : 0);
                    r2 = z2;
                }
                if (this.i) {
                    synchronized (this) {
                        int iWidth4 = iVideoFrame.width();
                        int iHeight4 = iVideoFrame.height();
                        int i10 = (iWidth4 * iHeight4) + (((iWidth4 + 1) / 2) * ((iHeight4 + 1) / 2) * 2);
                        ByteBuffer byteBuffer = this.h;
                        if (byteBuffer == null || byteBuffer.capacity() < i10) {
                            this.h = ByteBuffer.allocateDirect(i10);
                        }
                        YuvHelper.I420Copy(iVideoFrame.planeData(r2), iVideoFrame.planeStride(r2), iVideoFrame.planeData(1), iVideoFrame.planeStride(1), iVideoFrame.planeData(2), iVideoFrame.planeStride(2), this.h, iVideoFrame.width(), iVideoFrame.height());
                        this.j.LJIIIIZZ.post(new Runnable() { // from class: X.0OxI
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C640280OxD c640280OxD = this.b;
                                InterfaceC640360OxL interfaceC640360OxL = c640280OxD.j.LJIIJJI;
                                if (interfaceC640360OxL != null) {
                                    interfaceC640360OxL.LIZ(c640280OxD.k, c640280OxD.h, iVideoFrame.width(), iVideoFrame.height());
                                }
                            }
                        });
                    }
                    this.i = r2;
                }
                this.f1942t++;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.s >= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                    this.s = jCurrentTimeMillis;
                    Object[] objArr = new Object[8];
                    objArr[r2] = byteBufferAllocateDirect;
                    objArr[1] = iVideoFrame.seiData();
                    objArr[2] = iVideoFrame.pixelFormat().toString();
                    objArr[3] = Integer.valueOf(iVideoFrame.width());
                    objArr[4] = Integer.valueOf(iVideoFrame.height());
                    objArr[5] = iVideoFrame.rotation();
                    objArr[6] = Long.valueOf(iVideoFrame.timestampUs());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" (repeat ");
                    sb3.append(this.f1942t);
                    sb3.append(" times)");
                    objArr[7] = StringBuilderCache.release(sb3);
                    AVLog.debugTrace(objArr);
                    this.f1942t = r2;
                }
                if (iVideoFrame.width() > 0 && iVideoFrame.height() > 0 && iVideoFrame.width() % 2 == 0 && iVideoFrame.height() % 2 == 0) {
                    this.j.LJFF.LIZ(byteBufferAllocateDirect, iVideoFrame.width(), iVideoFrame.height());
                    int iWidth5 = iVideoFrame.width();
                    int iHeight5 = iVideoFrame.height();
                    long jTimestampUs2 = iVideoFrame.timestampUs() / 1000;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("RtcOutput_");
                    sb4.append(c639910Owc.LIZIZ);
                    StringBuilderCache.release(sb4);
                    if (!c639910Owc.LJI) {
                        int i11 = c639910Owc.LJIIIZ;
                        if (i11 != 0 && iWidth5 % 4 == 0) {
                            if (i11 == 1) {
                                if (c639910Owc.LJIIJ == 0) {
                                    c639910Owc.LJIIJ = jTimestampUs2 - TimeUtils.currentTimeMs();
                                }
                                long j = jTimestampUs2 - c639910Owc.LJIIJ;
                                if (!c639910Owc.LJI && byteBufferAllocateDirect.capacity() >= ((iWidth5 * iHeight5) * 3) / 2 && c639910Owc.LJII) {
                                    RenderVideoSink renderVideoSink = c639910Owc.LJFF;
                                    if (renderVideoSink != null) {
                                        byteBufferAllocateDirect = byteBufferAllocateDirect;
                                        iWidth5 = iWidth5;
                                        iHeight5 = iHeight5;
                                        renderVideoSink.pushVideoFrame(byteBufferAllocateDirect, iWidth5, iHeight5, 1, j * 1000);
                                    }
                                    IInputVideoStream iInputVideoStream = c639910Owc.LIZLLL;
                                    if (iInputVideoStream != null && c639910Owc.LIZ.LIZJ == Config.MixStreamType.CLIENT_MIX) {
                                        iInputVideoStream.pushVideoFrame(byteBufferAllocateDirect, iWidth5, iHeight5, 1, j * 1000);
                                    }
                                }
                            }
                        } else {
                            int iConvertAndLockTexture = c639910Owc.LJIIJJI.convertAndLockTexture(byteBufferAllocateDirect, 1, iWidth5, iHeight5);
                            if (c639910Owc.LJIIJ == 0) {
                                c639910Owc.LJIIJ = jTimestampUs2 - TimeUtils.currentTimeMs();
                            }
                            c639910Owc.LIZJ(iConvertAndLockTexture, false, iWidth5, iHeight5, null, jTimestampUs2 - c639910Owc.LJIIJ, true, null);
                            c639910Owc.LJIIJJI.unLockTexture(iConvertAndLockTexture);
                        }
                    }
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Illegal yuv width ");
                    sb5.append(iVideoFrame.width());
                    sb5.append(" height ");
                    sb5.append(iVideoFrame.height());
                    throw new AndroidRuntimeException(StringBuilderCache.release(sb5));
                }
            }
            ((C641220Oyj) this.j.LJIIIZ).LIZ();
            final int iWidth6 = iVideoFrame.width();
            final int iHeight6 = iVideoFrame.height();
            if (this.f) {
                if (this.d) {
                    this.d = false;
                    final C640610Oxk c640610Oxk = this.j.LJ;
                    final String str = this.k;
                    c640610Oxk.getClass();
                    final long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C640690Oxs.LJ(new Runnable() { // from class: X.0Oii
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis2, "rtc_first_remote_video_render");
                            if (jSONObjectLIZ == null) {
                                return;
                            }
                            try {
                                jSONObjectLIZ.put("remote_rtc_user_id", str);
                                c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$19", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                            }
                        }
                    });
                    C640310OxG c640310OxG = this.j;
                    Handler handler = c640310OxG.LJIIIIZZ;
                    if (handler != null) {
                        handler.post(new Runnable() { // from class: X.0OxK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C640280OxD c640280OxD = this.c;
                                c640280OxD.j.LJIIJ.onFirstVideoRenderEvent(c640280OxD.k, iWidth6, iHeight6);
                            }
                        });
                    } else {
                        c640310OxG.LJIIJ.onFirstVideoRenderEvent(this.k, iWidth6, iHeight6);
                    }
                }
                C640290OxE c640290OxE = this.c;
                InterfaceC640380OxN interfaceC640380OxN = this.j.LJIIIZ;
                if (this.a && !this.b && c640290OxE != null && interfaceC640380OxN != null) {
                    if (!c640290OxE.LIZJ) {
                        c640290OxE.LIZJ = true;
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        c640290OxE.LIZIZ = jCurrentTimeMillis3;
                        c640290OxE.LIZ = jCurrentTimeMillis3;
                    }
                    c640290OxE.LIZ();
                    String str2 = this.k;
                    RemoteUserStatistics remoteUserStatistics = ((C641220Oyj) interfaceC640380OxN).LIZIZ;
                    if (remoteUserStatistics != null) {
                        remoteUserStatistics.onRemoteVideoRendered(str2);
                    }
                }
            }
        }
    }
}
