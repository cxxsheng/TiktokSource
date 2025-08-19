package com.bytedance.android.live.liveinteract.revenue.game.xplay;

import X.C0C44;
import X.C0C58;
import X.C0C8C;
import X.C0CBI;
import X.C0CHG;
import X.C0CKS;
import X.C0CL3;
import X.C0PB4;
import X.C0Q6W;
import X.C1465660o8P;
import X.C1621630sBy;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C314380CDx;
import X.C639320Ovf;
import X.C641020OyP;
import X.C644670PAg;
import X.C644680PAh;
import X.C644690PAi;
import X.C644700PAj;
import X.C644750PAo;
import X.C644780PAr;
import X.C644790PAs;
import X.C644850PAy;
import X.InterfaceC1702406ep;
import X.InterfaceC307540Bun;
import X.InterfaceC637150OsA;
import X.InterfaceC639450Ovs;
import X.InterfaceC644720PAl;
import X.InterfaceC644810PAu;
import X.InterfaceC644820PAv;
import X.InterfaceC644860PAz;
import X.InterfaceC651690PaW;
import X.InterfaceC651700PaX;
import X.InterfaceC664460Pv7;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IMiddlewareInteractGameService;
import com.bytedance.android.live.broadcastgame.api.xplay.LiveCoreUtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.revenue.game.xplay.XplayAnchorController;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.xplay.IByteRtcVideoFrame;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.xiaomi.push.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGLContext;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class XplayAnchorController implements InterfaceC651690PaW {
    public final Context LIZ;
    public final InterfaceC307540Bun LIZIZ;
    public final C0C8C LIZJ;
    public Client LIZLLL;
    public LiveCore LJ;
    public final AtomicBoolean LJFF;
    public final C644790PAs LJI;
    public int LJII;
    public boolean LJIIIIZZ;
    public C644850PAy LJIIIZ;
    public ViewGroup LJIIJ;
    public ViewGroup LJIIJJI;
    public ViewGroup LJIIL;
    public InterfaceC644810PAu LJIILIIL;
    public boolean LJIILJJIL;
    public TextureView LJIILL;
    public RenderView LJIILLIIL;
    public VideoMixer.VideoMixerDescription LJIIZILJ;
    public Object LJIJ;
    public final C644690PAi LJIJI;
    public InterfaceC644820PAv LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public SurfaceView LJJ;
    public RenderView LJJI;
    public boolean LJJIFFI;
    public final C644680PAh LJJII;
    public boolean LJJIII;
    public final CompositeDisposable LJJIIJ;
    public final Object LJJIIJZLJL;
    public final C644670PAg LJJIIZ;
    public final C644780PAr LJJIIZI;
    public Config.MixStreamType LJJIJ;

    @Override // X.InterfaceC651690PaW
    public final void LIZLLL() {
        LJI();
    }

    public final void LJI() {
        ALogger.i("XplayController", "releaseAnchorPreview");
        Client client = this.LIZLLL;
        if (client != null) {
            client.LLILZIL(this.LJIJI);
        }
        RenderView renderView = this.LJIILLIIL;
        if (renderView != null) {
            renderView.release();
        }
        this.LJIILLIIL = null;
        this.LJIILL = null;
        this.LJIJ = null;
    }

    @Override // X.InterfaceC651690PaW
    public final void onCreate() {
        C644790PAs c644790PAs = this.LJI;
        InterfaceC644860PAz interfaceC644860PAz = new InterfaceC644860PAz() { // from class: X.0PAp
            @Override // X.InterfaceC644860PAz
            public final void LIZ() {
                ALogger.i("XplayController", "onDetectFirstMixFrameSuccess");
                C0C44.LIZ.LIZ(0, "onDetectFirstMixFrameSuccess", "", true);
            }

            @Override // X.InterfaceC644860PAz
            public final void LIZIZ() {
                boolean zBooleanValue = ((Boolean) C0Q6W.e.getValue(null, C0Q6W.LIZ[236])).booleanValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDetectFirstMixFrameFailed, mIsMixing: ");
                sb.append(this.LIZ.LJFF);
                sb.append(", enableVideoMixerReInit: ");
                sb.append(zBooleanValue);
                sb.append("mRetryCustomVideoMixerCount: ");
                sb.append(this.LIZ.LJII);
                String strRelease = StringBuilderCache.release(sb);
                ALogger.i("XplayController", strRelease);
                C0C44.LIZ.LIZ(0, "onDetectFirstMixFrameFailed", strRelease, true);
                XplayAnchorController xplayAnchorController = this.LIZ;
                if (xplayAnchorController.LJII > 0 && xplayAnchorController.LJFF.get() && zBooleanValue) {
                    ALogger.i("XplayController", "onDetectFirstMixFrameFailed -> onReInitVideoMixer");
                    r1.LJII--;
                    this.LIZ.LJII();
                    this.LIZ.LJIIIIZZ();
                }
            }
        };
        c644790PAs.getClass();
        ALogger.i("CustomVideoMixerDetector", "setFirstFrameDetectListener");
        c644790PAs.LIZIZ = interfaceC644860PAz;
        C1465660o8P.LIZIZ.LJIIIZ(this.LJJIIZI);
        C314380CDx.LIZ = new InterfaceC664460Pv7() { // from class: X.0PAw
            @Override // X.InterfaceC664460Pv7
            public final String LIZ() {
                RemoteStreamKey remoteStreamKey;
                C644670PAg c644670PAg = this.LIZ.LJJIIZ;
                if (c644670PAg == null || (remoteStreamKey = c644670PAg.LJFF) == null) {
                    return null;
                }
                return remoteStreamKey.roomId;
            }

            @Override // X.InterfaceC664460Pv7
            public final VideoMixer.VideoMixerDescription LIZJ() {
                XplayAnchorController xplayAnchorController = this.LIZ;
                VideoMixer.VideoMixerDescription videoMixerDescription = xplayAnchorController.LJIIZILJ;
                if (videoMixerDescription == null) {
                    return xplayAnchorController.LJ();
                }
                return videoMixerDescription;
            }

            @Override // X.InterfaceC664460Pv7
            public final String LIZLLL() {
                RemoteStreamKey remoteStreamKey;
                C644670PAg c644670PAg = this.LIZ.LJJIIZ;
                if (c644670PAg == null || (remoteStreamKey = c644670PAg.LJFF) == null) {
                    return null;
                }
                return remoteStreamKey.userId;
            }

            @Override // X.InterfaceC664460Pv7
            public final boolean LIZIZ() {
                C644670PAg c644670PAg = this.LIZ.LJJIIZ;
                if (c644670PAg == null || !c644670PAg.LIZLLL || c644670PAg.LJFF == null) {
                    return false;
                }
                return true;
            }
        };
    }

    public static C639320Ovf LJFF() {
        String str = C0C58.LJIIL().LJIIL;
        if (str != null) {
            Lazy lazy = LiveCoreUtilsKt.LIZ;
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("PushBase");
                if (jSONObjectOptJSONObject != null) {
                    C639320Ovf c639320Ovf = new C639320Ovf();
                    c639320Ovf.LJIIIZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("videoCaptureWidth")));
                    c639320Ovf.LJIIIIZZ(Integer.valueOf(jSONObjectOptJSONObject.optInt("videoCaptureHeight")));
                    c639320Ovf.LJFF(Integer.valueOf(jSONObjectOptJSONObject.optInt("cap_adapted_quirks")));
                    c639320Ovf.LJI(Integer.valueOf(jSONObjectOptJSONObject.optInt("cap_adapted_width")));
                    c639320Ovf.LJ(Integer.valueOf(jSONObjectOptJSONObject.optInt("cap_adapted_height")));
                    return c639320Ovf;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.xpl.liv453", "palivcorpusbasp", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // X.InterfaceC651690PaW
    public final void onDestroy() {
        ALogger.i("XplayController", "onDestroy");
        if (this.LJIIIIZZ) {
            C0C44.LIZ.LIZ(0, "onXplayControllerDestroy", "", true);
        }
        LJI();
        LJII();
        ViewGroup viewGroup = this.LJIIJ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        ViewGroup viewGroup2 = this.LJIIJ;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = this.LJIIJJI;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
        }
        ViewGroup viewGroup4 = this.LJIIJJI;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(8);
        }
        this.LJJIIJ.clear();
        C644790PAs c644790PAs = this.LJI;
        c644790PAs.getClass();
        ALogger.i("CustomVideoMixerDetector", BuildConfig.BUILD_TYPE);
        QmiHandler.removeCallbacks2(c644790PAs.LIZLLL, c644790PAs.LJ);
        C1465660o8P.LIZIZ.LJII(this.LJJIIZI);
        this.LJJIIZ.LIZLLL();
        C314380CDx.LIZ = null;
    }

    public final VideoMixer.VideoMixerDescription LJ() {
        Rect rectLIZIZ;
        Rect rectLJFF;
        VideoMixer.VideoMixerDescription videoMixerDescription;
        RectF rectF;
        InterfaceC644810PAu interfaceC644810PAu = this.LJIILIIL;
        Rect rectLJIIIIZZ = null;
        if (interfaceC644810PAu != null) {
            try {
                rectLIZIZ = interfaceC644810PAu.LIZIZ();
                rectLJFF = interfaceC644810PAu.LJFF();
                rectLJIIIIZZ = interfaceC644810PAu.LJIIIIZZ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gam.xpl.xpl6", "gancpre4vimix1des3", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("XplayController", "currentAnchorPreviewVideoMixerDescription", e);
                videoMixerDescription = new VideoMixer.VideoMixerDescription(0.0f, 0.0f, 0.0f, 0.0f, 1, 32L);
            }
        } else {
            rectLIZIZ = null;
            rectLJFF = null;
        }
        if (rectLIZIZ != null && rectLJFF != null && rectLJIIIIZZ != null) {
            rectF = new RectF();
            float f = rectLIZIZ.left;
            float f2 = rectLJIIIIZZ.right;
            rectF.left = f / f2;
            float f3 = rectLIZIZ.top / rectLJIIIIZZ.bottom;
            rectF.top = f3;
            rectF.right = rectLIZIZ.right / f2;
            rectF.bottom = ((rectLIZIZ.bottom - r1) / (rectLJFF.bottom - rectLJFF.top)) + f3;
        } else {
            rectF = new RectF();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentAnchorPreviewVideoMixerDescription, rectLittleWindow: ");
        sb.append(rectLIZIZ);
        sb.append(", rectGameContent: ");
        sb.append(rectLJFF);
        sb.append(", rectContainer: ");
        sb.append(rectLJIIIIZZ);
        sb.append(", rectNormalized: ");
        sb.append(rectF);
        ALogger.i("XplayController", StringBuilderCache.release(sb));
        videoMixerDescription = new VideoMixer.VideoMixerDescription(rectF.left, rectF.top, rectF.right, rectF.bottom, 1, 32L);
        this.LJIIZILJ = videoMixerDescription;
        return videoMixerDescription;
    }

    public final void LJII() {
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        if (this.LJFF.get()) {
            ALogger.i("XplayController", "releaseMixStream");
            C0C44 c0c44 = C0C44.LIZ;
            c0c44.LIZ(0, "releaseMixStream", "", true);
            if (this.LIZLLL == null) {
                ALogger.e("XplayController", "releaseMixStream failed, cause: client == null");
                c0c44.LIZ(0, "releaseMixStreamFailed", "releaseMixStream failed, cause: client == null", true);
                return;
            }
            synchronized (this.LJJIIJZLJL) {
                LJIIJ(false);
                Client client = this.LIZLLL;
                if (client != null) {
                    client.LLJI(false);
                }
                InterfaceC644820PAv interfaceC644820PAv = this.LJIJJ;
                if (interfaceC644820PAv != null) {
                    interfaceC644820PAv.LIZLLL(this.LJIL);
                }
                InterfaceC644820PAv interfaceC644820PAv2 = this.LJIJJ;
                if (interfaceC644820PAv2 != null) {
                    interfaceC644820PAv2.LIZLLL(this.LJIJJLI);
                }
                InterfaceC644820PAv interfaceC644820PAv3 = this.LJIJJ;
                if (interfaceC644820PAv3 != null) {
                    interfaceC644820PAv3.LJI(this.LJJII);
                }
                InterfaceC644820PAv interfaceC644820PAv4 = this.LJIJJ;
                if (interfaceC644820PAv4 != null) {
                    interfaceC644820PAv4.LJFF(false);
                }
                InterfaceC644820PAv interfaceC644820PAv5 = this.LJIJJ;
                if (interfaceC644820PAv5 != null) {
                    interfaceC644820PAv5.release();
                }
            }
            RenderView renderView = this.LJJI;
            if (renderView != null) {
                renderView.release();
            }
            this.LJJI = null;
            this.LJJ = null;
            Client client2 = this.LIZLLL;
            if (client2 != null) {
                client2.LIZLLL();
            }
            LJIIIZ(true);
            if (C0Q6W.LLFF().getEnableAnchorPreviewOptimize()) {
                C639320Ovf c639320OvfLJFF = LJFF();
                if (c639320OvfLJFF == null) {
                    ALogger.i("XplayController", "restoreLiveCoreParams failed, cause: originalLiveCoreParams is null");
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("restoreLiveCoreParams, ");
                    sb.append(c639320OvfLJFF);
                    ALogger.i("XplayController", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("restoreLiveCoreParams, ");
                    sb2.append(c639320OvfLJFF);
                    c0c44.LIZ(0, "restoreLiveCoreParams", StringBuilderCache.release(sb2), true);
                    InterfaceC1702406ep<InterfaceC639450Ovs> liveStream = C309360Bxj.LJIIJ().getLiveStream();
                    if (liveStream != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null) {
                        LiveCoreUtilsKt.LIZIZ(liveCore, c639320OvfLJFF);
                    }
                }
            }
            C644790PAs c644790PAs = this.LJI;
            c644790PAs.getClass();
            ALogger.i("CustomVideoMixerDetector", "onReleaseMixStream");
            c644790PAs.LIZJ = false;
            QmiHandler.removeCallbacks2(c644790PAs.LIZLLL, c644790PAs.LJ);
        }
    }

    public final void LJIIJJI() {
        TextureView textureView;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        int iValueOf;
        if (!C0Q6W.LLFF().getEnableAnchorPreviewOptimize()) {
            return;
        }
        if (!this.LJFF.get()) {
            ALogger.i("XplayController", "updateLiveCoreParams failed");
            return;
        }
        TextureView textureView2 = this.LJIILL;
        int height = 0;
        if (textureView2 != null && textureView2.getWidth() > 0 && (textureView = this.LJIILL) != null && textureView.getHeight() > 0 && (liveStream = C309360Bxj.LJIIJ().getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null) {
            C639320Ovf c639320Ovf = new C639320Ovf();
            c639320Ovf.LJFF(1);
            TextureView textureView3 = this.LJIILL;
            if (textureView3 != null) {
                iValueOf = Integer.valueOf(textureView3.getWidth());
            } else {
                iValueOf = 0;
            }
            c639320Ovf.LJI(iValueOf);
            TextureView textureView4 = this.LJIILL;
            if (textureView4 != null) {
                height = textureView4.getHeight();
            }
            c639320Ovf.LJ(Integer.valueOf(height));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateLiveCoreParams, ");
            sb.append(c639320Ovf);
            ALogger.i("XplayController", StringBuilderCache.release(sb));
            C0C44 c0c44 = C0C44.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateLiveCoreParams, ");
            sb2.append(c639320Ovf);
            c0c44.LIZ(0, "updateLiveCoreParams", StringBuilderCache.release(sb2), true);
            LiveCoreUtilsKt.LIZIZ(liveCore, c639320Ovf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0120 A[Catch: all -> 0x01bf, TryCatch #0 {, blocks: (B:15:0x0092, B:17:0x009c, B:19:0x00a0, B:20:0x00a4, B:22:0x00aa, B:23:0x00ad, B:25:0x00b1, B:26:0x00b4, B:28:0x00b8, B:29:0x00bb, B:30:0x00e3, B:32:0x00ee, B:34:0x00f4, B:35:0x00f8, B:37:0x00fe, B:38:0x0102, B:40:0x0120, B:41:0x012a, B:43:0x015a, B:44:0x015d, B:46:0x0164, B:47:0x016c, B:49:0x0172, B:50:0x0183, B:53:0x018d), top: B:70:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x015a A[Catch: all -> 0x01bf, TryCatch #0 {, blocks: (B:15:0x0092, B:17:0x009c, B:19:0x00a0, B:20:0x00a4, B:22:0x00aa, B:23:0x00ad, B:25:0x00b1, B:26:0x00b4, B:28:0x00b8, B:29:0x00bb, B:30:0x00e3, B:32:0x00ee, B:34:0x00f4, B:35:0x00f8, B:37:0x00fe, B:38:0x0102, B:40:0x0120, B:41:0x012a, B:43:0x015a, B:44:0x015d, B:46:0x0164, B:47:0x016c, B:49:0x0172, B:50:0x0183, B:53:0x018d), top: B:70:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0164 A[Catch: all -> 0x01bf, TryCatch #0 {, blocks: (B:15:0x0092, B:17:0x009c, B:19:0x00a0, B:20:0x00a4, B:22:0x00aa, B:23:0x00ad, B:25:0x00b1, B:26:0x00b4, B:28:0x00b8, B:29:0x00bb, B:30:0x00e3, B:32:0x00ee, B:34:0x00f4, B:35:0x00f8, B:37:0x00fe, B:38:0x0102, B:40:0x0120, B:41:0x012a, B:43:0x015a, B:44:0x015d, B:46:0x0164, B:47:0x016c, B:49:0x0172, B:50:0x0183, B:53:0x018d), top: B:70:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0172 A[Catch: all -> 0x01bf, TryCatch #0 {, blocks: (B:15:0x0092, B:17:0x009c, B:19:0x00a0, B:20:0x00a4, B:22:0x00aa, B:23:0x00ad, B:25:0x00b1, B:26:0x00b4, B:28:0x00b8, B:29:0x00bb, B:30:0x00e3, B:32:0x00ee, B:34:0x00f4, B:35:0x00f8, B:37:0x00fe, B:38:0x0102, B:40:0x0120, B:41:0x012a, B:43:0x015a, B:44:0x015d, B:46:0x0164, B:47:0x016c, B:49:0x0172, B:50:0x0183, B:53:0x018d), top: B:70:0x0092 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d A[Catch: all -> 0x01bf, TryCatch #0 {, blocks: (B:15:0x0092, B:17:0x009c, B:19:0x00a0, B:20:0x00a4, B:22:0x00aa, B:23:0x00ad, B:25:0x00b1, B:26:0x00b4, B:28:0x00b8, B:29:0x00bb, B:30:0x00e3, B:32:0x00ee, B:34:0x00f4, B:35:0x00f8, B:37:0x00fe, B:38:0x0102, B:40:0x0120, B:41:0x012a, B:43:0x015a, B:44:0x015d, B:46:0x0164, B:47:0x016c, B:49:0x0172, B:50:0x0183, B:53:0x018d), top: B:70:0x0092 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.revenue.game.xplay.XplayAnchorController.LJIIIIZZ():void");
    }

    @Override // X.InterfaceC651690PaW
    public final void LIZ(ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        ALogger.i("XplayController", "showAnchorPreview");
        TextureView textureView = new TextureView(this.LIZ);
        this.LJIILL = textureView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textureView, new ViewGroup.LayoutParams(-1, -1));
        parentView.addView(this.LJIILL);
        this.LJIILLIIL = new RenderView(this.LJIILL);
    }

    public final void LJIIIZ(boolean z) {
        ILayerControl layerControl;
        ILayerControl.ILayer localOriginLayer;
        if (C0Q6W.LLFF().getEnableHideAnchorLayer()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateAnchorLayerVisibility, isVisible: ");
            sb.append(z);
            ALogger.i("XplayController", StringBuilderCache.release(sb));
            LiveCore liveCore = this.LJ;
            if (liveCore != null && (layerControl = liveCore.getLayerControl()) != null && (localOriginLayer = layerControl.getLocalOriginLayer()) != null) {
                localOriginLayer.setEnable(z);
            }
        }
    }

    public final void LJIIJ(boolean z) {
        C0C44 c0c44 = C0C44.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMixing: ");
        sb.append(z);
        c0c44.LIZ(0, "updateIsMixing", StringBuilderCache.release(sb), true);
        this.LJFF.set(z);
        this.LIZIZ.LJZ(Boolean.valueOf(z), "is_xplay_mixing");
    }

    @Override // X.InterfaceC651690PaW
    public final void LIZIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGameState, isGameStart: ");
        sb.append(z);
        ALogger.i("XplayController", StringBuilderCache.release(sb));
        if (!z && this.LJIIIIZZ) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a841));
            ALogger.i("XplayController", "updateGameState -> stopPlugin");
            C0C44 c0c44 = C0C44.LIZ;
            c0c44.LIZ(0, "onGameEndStopPlugin", "", true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("source: ");
            sb2.append("multilink game stop");
            c0c44.LIZ(0, "stopPlugin", StringBuilderCache.release(sb2), true);
            ViewGroup viewGroup = this.LJIIJ;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            ViewGroup viewGroup2 = this.LJIIJ;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.LJIIJJI;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup3);
            }
            ViewGroup viewGroup4 = this.LJIIJJI;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(8);
            }
            IMiddlewareInteractGameService iMiddlewareInteractGameService = (IMiddlewareInteractGameService) ServiceManager.getService(IMiddlewareInteractGameService.class);
            if (iMiddlewareInteractGameService != null) {
                iMiddlewareInteractGameService.stopRunningPlugin("multilink game stop");
            }
        }
    }

    @Override // X.InterfaceC651690PaW
    public final void LIZJ(C644850PAy info, InterfaceC651700PaX interfaceC651700PaX) {
        Client client;
        LiveCore liveCore;
        InterfaceC644810PAu interfaceC644810PAu;
        ViewGroup viewGroupLJII;
        ViewGroup viewGroupLIZ;
        int i;
        Config.MixStreamType mixStreamType;
        Client client2;
        C641020OyP config;
        ViewGroup viewGroup;
        ViewGroup viewGroupLJIILLIIL;
        Observable<Unit> observableLIZJ;
        Disposable disposableSubscribe;
        Observable<InterfaceC644720PAl> observableLIZLLL;
        Disposable disposableSubscribe2;
        Config.MixStreamType mixStreamType2;
        C641020OyP config2;
        C0CL3 c0cl3LJJJJIZL;
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onXplayVisibilityChange, isVisible: ");
        sb.append(info.LIZ);
        ALogger.i("XplayController", StringBuilderCache.release(sb));
        C0C44 c0c44 = C0C44.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isVisible: ");
        sb2.append(info.LIZ);
        c0c44.LIZ(0, "onXplayVisibilityChange", StringBuilderCache.release(sb2), true);
        this.LJIIIIZZ = false;
        this.LJJIII = info.LIZ;
        this.LJIIIZ = info;
        C0CBI c0cbi = info.LJ;
        if (c0cbi != null) {
            client = c0cbi.getClient();
        } else {
            client = null;
        }
        this.LIZLLL = client;
        C0CBI c0cbi2 = info.LJ;
        if (c0cbi2 != null && (c0cl3LJJJJIZL = c0cbi2.LJJJJIZL()) != null) {
            liveCore = c0cl3LJJJJIZL.LIZIZ;
        } else {
            liveCore = null;
        }
        this.LJ = liveCore;
        this.LJIIJ = info.LIZIZ;
        this.LJIIJJI = info.LIZJ;
        this.LJIIL = info.LIZLLL;
        if (interfaceC651700PaX != null) {
            interfaceC644810PAu = (InterfaceC644810PAu) interfaceC651700PaX.getService(InterfaceC644810PAu.class);
        } else {
            interfaceC644810PAu = null;
        }
        this.LJIILIIL = interfaceC644810PAu;
        boolean z = info.LIZ;
        if (interfaceC644810PAu != null) {
            viewGroupLJII = interfaceC644810PAu.LJII();
        } else {
            viewGroupLJII = null;
        }
        InterfaceC644810PAu interfaceC644810PAu2 = this.LJIILIIL;
        if (interfaceC644810PAu2 != null) {
            viewGroupLIZ = interfaceC644810PAu2.LIZ();
        } else {
            viewGroupLIZ = null;
        }
        ViewGroup viewGroup2 = this.LJIIJ;
        if (viewGroup2 != null && this.LJIIJJI != null) {
            if (viewGroupLJII == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onXplayVisibilityChange failed, cause: xplayView is null, xplayInstance: ");
                sb3.append(interfaceC651700PaX);
                sb3.append(", mXplayExtContainerService: ");
                sb3.append(this.LJIILIIL);
                ALogger.e("XplayController", StringBuilderCache.release(sb3));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("xplayView is null, xplayInstance: ");
                sb4.append(interfaceC651700PaX);
                sb4.append(", mXplayExtContainerService: ");
                sb4.append(this.LJIILIIL);
                c0c44.LIZ(0, "onXplayVisibilityChangeFailed", StringBuilderCache.release(sb4), true);
                if (z) {
                    C0CHG.LIZ.LIZLLL("show_xplay_failed_cause_xplay_view_null", null, null, false);
                    C0CKS.LIZ.LIZ(LinkMonitorData.XplayShow, null, null, 2, null, "show_xplay_failed_cause_xplay_view_null", null, null, null);
                    return;
                }
                return;
            }
            if (this.LIZLLL == null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("onXplayVisibilityChange failed, cause: client is null, rtcManager: ");
                sb5.append(info.LJ);
                ALogger.e("XplayController", StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("client is null, rtcManager: ");
                sb6.append(info.LJ);
                c0c44.LIZ(0, "onXplayVisibilityChangeFailed", StringBuilderCache.release(sb6), true);
                if (z) {
                    C0CHG.LIZ.LIZLLL("show_xplay_failed_cause_client_null", null, null, false);
                    C0CKS.LIZ.LIZ(LinkMonitorData.XplayShow, null, null, 3, null, "show_xplay_failed_cause_client_null", null, null, null);
                    return;
                }
                return;
            }
            int i2 = 8;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup2.setVisibility(i);
            ViewGroup viewGroup3 = this.LJIIJJI;
            if (viewGroup3 != null) {
                if (z) {
                    i2 = 0;
                }
                viewGroup3.setVisibility(i2);
            }
            if (z) {
                String rtcExtInfo = null;
                C0CKS.LIZ.LIZ(LinkMonitorData.XplayShow, null, null, 0, null, null, null, null, null);
                this.LJII = ((Number) C0Q6W.f.getValue(null, C0Q6W.LIZ[237])).intValue();
                this.LJIIIIZZ = true;
                c0c44.LIZ(0, "showXplayView", "", true);
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("onXplayVisibilityChange, xplayView.parentView(): ");
                sb7.append(UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLJII));
                ALogger.d("XplayController", StringBuilderCache.release(sb7));
                Integer numLJI = C309430Bxq.LJI();
                if (numLJI != null && numLJI.intValue() == 15) {
                    viewGroup = this.LJIIL;
                } else {
                    viewGroup = this.LJIIJ;
                }
                if (UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLJII) == null || !Intrinsics.areEqual(UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLJII), viewGroup)) {
                    ViewGroup viewGroupLJIILLIIL2 = UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLJII);
                    if (viewGroupLJIILLIIL2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL2, viewGroupLJII);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroupLJII, new FrameLayout.LayoutParams(-1, -1));
                    if (viewGroup != null) {
                        viewGroup.addView(viewGroupLJII);
                    }
                }
                if (viewGroupLIZ != null) {
                    viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLIZ);
                } else {
                    viewGroupLJIILLIIL = null;
                }
                if (!Intrinsics.areEqual(viewGroupLJIILLIIL, this.LJIIJJI) && viewGroupLIZ != null) {
                    ViewGroup viewGroupLJIILLIIL3 = UtilityKotlinExtentionsKt.LJIILLIIL(viewGroupLIZ);
                    if (viewGroupLJIILLIIL3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL3, viewGroupLIZ);
                    }
                    ViewGroup viewGroup4 = this.LJIIJJI;
                    if (viewGroup4 != null) {
                        viewGroup4.addView(viewGroupLIZ);
                    }
                }
                if (C0Q6W.LLFF().getEnableSwitchMixType()) {
                    Client client3 = this.LIZLLL;
                    if (client3 != null && (config2 = client3.getConfig()) != null) {
                        mixStreamType2 = config2.LJJIJIIJI;
                    } else {
                        mixStreamType2 = null;
                    }
                    this.LJJIJ = mixStreamType2;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("switchToRtcServerMixType, mMixTypeBefore: ");
                    sb8.append(this.LJJIJ);
                    ALogger.i("XplayController", StringBuilderCache.release(sb8));
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("mMixTypeBefore: ");
                    sb9.append(this.LJJIJ);
                    c0c44.LIZ(0, "switchToRtcServerMixType", StringBuilderCache.release(sb9), true);
                    Config.MixStreamType mixStreamType3 = this.LJJIJ;
                    Config.MixStreamType mixStreamType4 = Config.MixStreamType.SERVER_MIX;
                    if (mixStreamType3 != mixStreamType4) {
                        ALogger.i("XplayController", "switchToRtcServerMixType start");
                        Client client4 = this.LIZLLL;
                        if (client4 != null) {
                            client4.LLLFZ(mixStreamType4);
                        }
                    }
                }
                InterfaceC644810PAu interfaceC644810PAu3 = this.LJIILIIL;
                if (interfaceC644810PAu3 != null && (observableLIZLLL = interfaceC644810PAu3.LIZLLL()) != null && (disposableSubscribe2 = observableLIZLLL.subscribe(new AConsumerS102S0100000_15((Function1) new Function1<InterfaceC644720PAl, Unit>() { // from class: com.bytedance.android.live.liveinteract.revenue.game.xplay.XplayAnchorController$onXplayVisibilityChange$2
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC644720PAl interfaceC644720PAl) throws IOException {
                        ByteBuffer byteBufferSlice;
                        ByteBuffer byteBufferSlice2;
                        ByteBuffer byteBufferSlice3;
                        VideoFrame videoFrame;
                        RenderView renderView;
                        InterfaceC644820PAv interfaceC644820PAv;
                        VideoFrame.TextureBuffer.Type type;
                        InterfaceC644720PAl interfaceC644720PAl2 = interfaceC644720PAl;
                        if (interfaceC644720PAl2 != null) {
                            if (C644700PAj.LIZIZ(interfaceC644720PAl2.LIZ())) {
                                final IByteRtcVideoFrame iByteRtcVideoFrameLIZ = interfaceC644720PAl2.LIZ();
                                Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(iByteRtcVideoFrameLIZ.getTextureMatrix());
                                Intrinsics.checkNotNullExpressionValue(matrixConvertMatrixToAndroidGraphicsMatrix, "convertMatrixToAndroidGraphicsMatrix(...)");
                                int width = iByteRtcVideoFrameLIZ.getWidth();
                                int height = iByteRtcVideoFrameLIZ.getHeight();
                                if (C644700PAj.LIZJ(iByteRtcVideoFrameLIZ)) {
                                    type = VideoFrame.TextureBuffer.Type.OES;
                                } else {
                                    type = VideoFrame.TextureBuffer.Type.RGB;
                                }
                                TextureBufferImpl textureBufferImpl = new TextureBufferImpl(width, height, type, iByteRtcVideoFrameLIZ.getTextureId(), matrixConvertMatrixToAndroidGraphicsMatrix, new TextureBufferImpl.ToI420Interface() { // from class: X.0Ojw
                                    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
                                    public final VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
                                        return null;
                                    }
                                }, new Runnable() { // from class: X.0PAk
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        iByteRtcVideoFrameLIZ.release();
                                        ALogger.d("textureToLiveCoreVideoFame", BuildConfig.BUILD_TYPE);
                                    }
                                });
                                iByteRtcVideoFrameLIZ.retain();
                                ALogger.d("textureToLiveCoreVideoFame", "retain");
                                videoFrame = new VideoFrame(textureBufferImpl, 0, 0L);
                            } else {
                                ByteBuffer byteBufferLIZIZ = interfaceC644720PAl2.LIZIZ();
                                int width2 = interfaceC644720PAl2.LIZ().getWidth();
                                int height2 = interfaceC644720PAl2.LIZ().getHeight();
                                int i3 = (width2 + 1) / 2;
                                int i4 = width2 * height2;
                                int i5 = ((height2 + 1) / 2) * i3;
                                int i6 = i4 + i5;
                                if (byteBufferLIZIZ != null) {
                                    byteBufferLIZIZ.position(0);
                                    byteBufferLIZIZ.limit(i4);
                                    byteBufferSlice = byteBufferLIZIZ.slice();
                                    byteBufferLIZIZ.position(i4);
                                    byteBufferLIZIZ.limit(i6);
                                    byteBufferSlice2 = byteBufferLIZIZ.slice();
                                    byteBufferLIZIZ.position(i6);
                                    byteBufferLIZIZ.limit(i6 + i5);
                                    byteBufferSlice3 = byteBufferLIZIZ.slice();
                                } else {
                                    byteBufferSlice = null;
                                    byteBufferSlice2 = null;
                                    byteBufferSlice3 = null;
                                }
                                JavaI420Buffer i420Buffer = JavaI420Buffer.wrap(width2, height2, byteBufferSlice, width2, byteBufferSlice2, i3, byteBufferSlice3, i3, 0L, null);
                                Intrinsics.checkNotNull(i420Buffer);
                                Intrinsics.checkNotNullParameter(i420Buffer, "i420Buffer");
                                if (C0Q6W.LLFF().getDumpXplayVideoFrame() && System.currentTimeMillis() - C644750PAo.LIZ > 5000) {
                                    C644750PAo.LIZ = System.currentTimeMillis();
                                    StringBuilder sb10 = StringBuilderCache.get();
                                    sb10.append("data/data/com.ss.android.ugc.aweme/files/YuvConverter");
                                    sb10.append(TimeUtils.currentTimeMillis());
                                    sb10.append(".yuv");
                                    File file = new File(StringBuilderCache.release(sb10));
                                    ALogger.d("dumpYuv", file.getAbsolutePath());
                                    try {
                                        FileChannel fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(new FileOutputStream(file, false));
                                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(i420Buffer.getDataY());
                                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(i420Buffer.getDataU());
                                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.write(i420Buffer.getDataV());
                                        fileChannelCom_ss_android_ugc_aweme_lancet_FileLancet_getChannel.close();
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.gam.mix5.mix22", "dumyu", "java/io/IOException", ProfileManager.VERSION);
                                        ALogger.e("dumpYuv", e);
                                    }
                                }
                                videoFrame = new VideoFrame(i420Buffer, 0, 0L);
                            }
                            XplayAnchorController xplayAnchorController = this.this$0;
                            if (xplayAnchorController.LJJIII) {
                                xplayAnchorController.LJJIII = false;
                                StringBuilder sb11 = StringBuilderCache.get();
                                sb11.append("onXplayFrame, width: ");
                                sb11.append(videoFrame.getRotatedWidth());
                                sb11.append(", height: ");
                                sb11.append(videoFrame.getRotatedHeight());
                                sb11.append(", thread: ");
                                sb11.append(ThreadMethodProxy.currentThread().getName());
                                String strRelease = StringBuilderCache.release(sb11);
                                ALogger.i("XplayController", strRelease);
                                C0C44 c0c442 = C0C44.LIZ;
                                c0c442.LIZ(0, "onXplayFirstFrameReceived", strRelease, true);
                                ALogger.i("XplayController", "onXplayFirstFrameReceived");
                                if (!xplayAnchorController.LJIIIIZZ) {
                                    ALogger.e("XplayController", "onXplayFirstFrameReceived return, cause: mIsXplayH5Running is false");
                                    C0CHG.LIZ.LIZLLL("mix_frame_failed_cause_xplay_running_false", null, null, false);
                                    c0c442.LIZ(0, "startMixStreamFailed", "mix_frame_failed_cause_xplay_running_false", true);
                                } else if (xplayAnchorController.LIZLLL == null) {
                                    ALogger.e("XplayController", "onXplayFirstFrameReceived return, cause: client is null");
                                    C0CHG.LIZ.LIZLLL("mix_frame_failed_cause_client_null", null, null, false);
                                    c0c442.LIZ(0, "startMixStreamFailed", "mix_frame_failed_cause_client_null", true);
                                } else {
                                    xplayAnchorController.LJIIIIZZ();
                                    C0CHG.LIZ.LIZLLL(null, null, null, true);
                                }
                            }
                            synchronized (xplayAnchorController.LJJIIJZLJL) {
                                if (xplayAnchorController.LJFF.get() && (interfaceC644820PAv = xplayAnchorController.LJIJJ) != null) {
                                    if (C0Q6W.LLFF().LIZ()) {
                                        StringBuilder sb12 = StringBuilderCache.get();
                                        sb12.append("onXplayFrame, width: ");
                                        sb12.append(videoFrame.getRotatedWidth());
                                        sb12.append(", height: ");
                                        sb12.append(videoFrame.getRotatedHeight());
                                        sb12.append(", thread: ");
                                        sb12.append(ThreadMethodProxy.currentThread().getName());
                                        String strRelease2 = StringBuilderCache.release(sb12);
                                        if (C0Q6W.LLFF().LIZ()) {
                                            ALogger.i("XplayController", strRelease2);
                                        }
                                    }
                                    interfaceC644820PAv.LJ(xplayAnchorController.LJIL, videoFrame);
                                }
                            }
                            if (C0Q6W.LLFF().getShowXplayVideoFrame() && (renderView = xplayAnchorController.LJJI) != null) {
                                renderView.onFrame(videoFrame);
                            }
                            videoFrame.release();
                        }
                        return Unit.INSTANCE;
                    }
                }, 123))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe2, this.LJJIIJ);
                }
                InterfaceC644810PAu interfaceC644810PAu4 = this.LJIILIIL;
                if (interfaceC644810PAu4 != null && (observableLIZJ = interfaceC644810PAu4.LIZJ()) != null && (disposableSubscribe = observableLIZJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 280), 123))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.LJJIIJ);
                }
                Client client5 = this.LIZLLL;
                if (client5 != null) {
                    client5.LLIZLLLIL(this.LJIJI);
                }
                this.LJIILJJIL = true;
                InterfaceC644810PAu interfaceC644810PAu5 = this.LJIILIIL;
                if (interfaceC644810PAu5 != null && Intrinsics.areEqual(interfaceC644810PAu5.LJJZ(), Boolean.TRUE)) {
                    LJ();
                    C644670PAg c644670PAg = this.LJJIIZ;
                    InterfaceC644810PAu interfaceC644810PAu6 = this.LJIILIIL;
                    if (interfaceC644810PAu6 != null) {
                        rtcExtInfo = interfaceC644810PAu6.getRtcExtInfo();
                    }
                    c644670PAg.LIZJ(rtcExtInfo);
                    return;
                }
                return;
            }
            c0c44.LIZ(0, "removeXplayView", "", true);
            LJII();
            ViewGroup viewGroup5 = this.LJIIJ;
            if (viewGroup5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup5);
            }
            ViewGroup viewGroup6 = this.LJIIJJI;
            if (viewGroup6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup6);
            }
            if (C0Q6W.LLFF().getEnableSwitchMixType() && (mixStreamType = this.LJJIJ) != null && ((client2 = this.LIZLLL) == null || (config = client2.getConfig()) == null || mixStreamType != config.LJJIJIIJI)) {
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("recoverMixType, mMixTypeBefore: ");
                sb10.append(this.LJJIJ);
                ALogger.i("XplayController", StringBuilderCache.release(sb10));
                StringBuilder sb11 = StringBuilderCache.get();
                sb11.append("mMixTypeBefore: ");
                sb11.append(this.LJJIJ);
                c0c44.LIZ(0, "recoverMixType", StringBuilderCache.release(sb11), true);
                Client client6 = this.LIZLLL;
                if (client6 != null) {
                    client6.LLLFZ(this.LJJIJ);
                }
                this.LJJIJ = null;
            }
            this.LJIILIIL = null;
            this.LJJIIJ.clear();
            this.LJJIIZ.LIZLLL();
            return;
        }
        ALogger.e("XplayController", "onXplayVisibilityChange failed, cause: xplayContainer is null");
        c0c44.LIZ(0, "onXplayVisibilityChangeFailed", "xplayContainer is null", true);
        if (z) {
            C0CHG.LIZ.LIZLLL("show_xplay_failed_cause_xplay_container_null", null, null, false);
            C0CKS.LIZ.LIZ(LinkMonitorData.XplayShow, null, null, 1, null, "show_xplay_failed_cause_xplay_container_null", null, null, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0PAi] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0PAh] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0PAr] */
    public XplayAnchorController(Context context, InterfaceC307540Bun mStore, DataCenter dataCenter, C0C8C scopeProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mStore, "mStore");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(scopeProvider, "scopeProvider");
        this.LIZ = context;
        this.LIZIZ = mStore;
        this.LIZJ = scopeProvider;
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new C644790PAs();
        this.LJII = ((Number) C0Q6W.f.getValue(null, C0Q6W.LIZ[237])).intValue();
        this.LJIILJJIL = true;
        this.LJIJI = new LiveCore.ILiveCoreVideoFrameAvailableListener() { // from class: X.0PAi
            @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveCoreVideoFrameAvailableListener
            public final void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... p4) {
                Intrinsics.checkNotNullParameter(p4, "p4");
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
            public final void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... extraDatas) {
                VideoFrame.TextureBuffer.Type type;
                InterfaceC644820PAv interfaceC644820PAv;
                Intrinsics.checkNotNullParameter(extraDatas, "extraDatas");
                XplayAnchorController xplayAnchorController = this.a;
                if (xplayAnchorController.LJIILJJIL) {
                    xplayAnchorController.LJIILJJIL = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("anchorPreviewVideoFrame, width: ");
                    sb.append(i2);
                    sb.append(", height: ");
                    sb.append(i3);
                    sb.append(", thread: ");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    ALogger.i("XplayController", StringBuilderCache.release(sb));
                    C0C44 c0c44 = C0C44.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("width: ");
                    sb2.append(i2);
                    sb2.append(", height: ");
                    sb2.append(i3);
                    sb2.append(", thread: ");
                    sb2.append(ThreadMethodProxy.currentThread().getName());
                    c0c44.LIZ(0, "onFirstFrameForAnchorPreview", StringBuilderCache.release(sb2), true);
                }
                this.a.LJIJ = extraDatas;
                Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr);
                Intrinsics.checkNotNullExpressionValue(matrixConvertMatrixToAndroidGraphicsMatrix, "convertMatrixToAndroidGraphicsMatrix(...)");
                if (z) {
                    type = VideoFrame.TextureBuffer.Type.OES;
                } else {
                    type = VideoFrame.TextureBuffer.Type.RGB;
                }
                VideoFrame videoFrame = new VideoFrame(new TextureBufferImpl(i2, i3, type, i, matrixConvertMatrixToAndroidGraphicsMatrix, new TextureBufferImpl.ToI420Interface() { // from class: X.0Ojv
                    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
                    public final VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer) {
                        return null;
                    }
                }, new Runnable() { // from class: X.0PAm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                    }
                }), 0, j);
                RenderView renderView = this.a.LJIILLIIL;
                if (renderView != null) {
                    renderView.onFrame(videoFrame);
                }
                XplayAnchorController xplayAnchorController2 = this.a;
                synchronized (xplayAnchorController2.LJJIIJZLJL) {
                    if (xplayAnchorController2.LJFF.get() && (interfaceC644820PAv = xplayAnchorController2.LJIJJ) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("mixFrame anchorPreviewVideoFrame, width: ");
                        sb3.append(i2);
                        sb3.append(", height: ");
                        sb3.append(i3);
                        sb3.append(", thread: ");
                        sb3.append(ThreadMethodProxy.currentThread().getName());
                        String strRelease = StringBuilderCache.release(sb3);
                        if (C0Q6W.LLFF().LIZ()) {
                            ALogger.i("XplayController", strRelease);
                        }
                        interfaceC644820PAv.LJ(xplayAnchorController2.LJIJJLI, videoFrame);
                    }
                }
                videoFrame.release();
            }
        };
        this.LJJIFFI = true;
        this.LJJII = new InterfaceC637150OsA() { // from class: X.0PAh
            @Override // X.InterfaceC637150OsA
            public final /* synthetic */ void LIZIZ() {
            }

            @Override // X.InterfaceC637150OsA
            public final void LIZ(VideoFrame videoFrame) {
                boolean z;
                Object[] objArr;
                RenderView renderView;
                if (videoFrame != null) {
                    XplayAnchorController xplayAnchorController = this.LIZ;
                    if (C0Q6W.LLFF().LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("customVideoFrame, width: ");
                        sb.append(videoFrame.getBuffer().getWidth());
                        sb.append(", height: ");
                        sb.append(videoFrame.getBuffer().getHeight());
                        sb.append(", thread: ");
                        sb.append(ThreadMethodProxy.currentThread().getName());
                        String strRelease = StringBuilderCache.release(sb);
                        xplayAnchorController.getClass();
                        if (C0Q6W.LLFF().LIZ()) {
                            ALogger.i("XplayController", strRelease);
                        }
                    }
                    if (xplayAnchorController.LJJIFFI) {
                        xplayAnchorController.LJJIFFI = false;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("customVideoFrame, width: ");
                        sb2.append(videoFrame.getBuffer().getWidth());
                        sb2.append(", height: ");
                        sb2.append(videoFrame.getBuffer().getHeight());
                        sb2.append(", thread: ");
                        sb2.append(ThreadMethodProxy.currentThread().getName());
                        C0C44.LIZ.LIZ(0, "onFirstFrameForCustomVideoFrameMixer", StringBuilderCache.release(sb2), true);
                        C0CKS c0cks = C0CKS.LIZ;
                        LinkMonitorData linkMonitorData = LinkMonitorData.MixStreamFirstFrameSuccess;
                        HashMap map = new HashMap();
                        map.put("xplay_mix_stream_type", 0);
                        c0cks.LIZ(linkMonitorData, null, null, 0, null, null, null, null, map);
                        C644790PAs c644790PAs = xplayAnchorController.LJI;
                        c644790PAs.getClass();
                        ALogger.i("CustomVideoMixerDetector", "onReceivedFirstMixFrame");
                        c644790PAs.LIZJ = true;
                        QmiHandler.removeCallbacks2(c644790PAs.LIZLLL, c644790PAs.LJ);
                    }
                    VideoFrame.Buffer buffer = videoFrame.getBuffer();
                    Intrinsics.checkNotNull(buffer, "null cannot be cast to non-null type com.ss.avframework.buffer.VideoFrame.TextureBuffer");
                    VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
                    int textureId = textureBuffer.getTextureId();
                    if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                        z = true;
                    } else {
                        z = false;
                    }
                    float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix());
                    Object obj = xplayAnchorController.LJIJ;
                    if (obj instanceof Object[]) {
                        objArr = (Object[]) obj;
                    } else {
                        objArr = null;
                    }
                    if (objArr == null) {
                        Client client = xplayAnchorController.LIZLLL;
                        if (client != null) {
                            client.LLJJJ(GLThreadManager.getEGLContext(), textureId, z, fArrConvertMatrixFromAndroidGraphicsMatrix, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), videoFrame.getTimestampNs() / 1000000, new Object[0]);
                        }
                    } else {
                        Client client2 = xplayAnchorController.LIZLLL;
                        if (client2 != null) {
                            client2.LLJJJ(GLThreadManager.getEGLContext(), textureId, z, fArrConvertMatrixFromAndroidGraphicsMatrix, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), videoFrame.getTimestampNs() / 1000000, Arrays.copyOf(objArr, objArr.length));
                        }
                    }
                    if (C0Q6W.LLFF().getShowCustomMixerVideoFrame() && (renderView = xplayAnchorController.LJJI) != null) {
                        renderView.onFrame(videoFrame);
                    }
                }
            }
        };
        this.LJJIII = true;
        this.LJJIIJ = new CompositeDisposable();
        this.LJJIIJZLJL = new Object();
        this.LJJIIZ = new C644670PAg(scopeProvider);
        this.LJJIIZI = new C0PB4() { // from class: X.0PAr
            @Override // X.C0PB4
            public void onPlayerEvent(int i, JSONObject data) {
                String rtcExtInfo;
                Intrinsics.checkNotNullParameter(data, "data");
                C651630PaQ.f.getClass();
                if (C651620PaP.LIZLLL()) {
                    if (i != 8) {
                        if (i == 41) {
                            int iOptInt = data.optInt("stream_state", 0);
                            int iOptInt2 = data.optInt("error_code", 0);
                            if (iOptInt != 0) {
                                ALogger.e("XplayController", "onPlayerEvent EVENT_MERGE_STREAM_RESULT, failed");
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onPlayerEvent EVENT_MERGE_STREAM_RESULT, stream_state: ");
                            sb.append(iOptInt);
                            sb.append(", error_code: ");
                            sb.append(iOptInt2);
                            ALogger.i("XplayController", StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    ALogger.i("XplayController", "onPlayerEvent EVENT_FIRST_FRAME");
                    this.LIZ.LJ();
                    XplayAnchorController xplayAnchorController = this.LIZ;
                    C644670PAg c644670PAg = xplayAnchorController.LJJIIZ;
                    InterfaceC644810PAu interfaceC644810PAu = xplayAnchorController.LJIILIIL;
                    if (interfaceC644810PAu != null) {
                        rtcExtInfo = interfaceC644810PAu.getRtcExtInfo();
                    } else {
                        rtcExtInfo = null;
                    }
                    c644670PAg.LIZJ(rtcExtInfo);
                }
            }
        };
    }
}
