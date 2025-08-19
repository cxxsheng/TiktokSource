package X;

import Y.ARunnableS54S1100000_44;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* renamed from: X.18ec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21377918ec implements InterfaceC21344318Yc, C0IOF, C0ZRI {
    public final InterfaceC21377718ea a;
    public final C21378118ee b;
    public AbstractC21377518eY c;
    public boolean d;
    public long e;
    public final ArrayList<Runnable> f;
    public final C0IOE g;

    @Override // X.InterfaceC21344318Yc
    public final void LIZ(Surface surface) {
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LIZJ(String videoUrl, int i, boolean z, boolean z2, String str, int i2) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        return false;
    }

    @Override // X.InterfaceC21344318Yc
    public final int getCurrentPosition() {
        return this.b.LIZIZ.getCurrentPosition();
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean isVideoPlaying() {
        if (this.b.LIZ == 4) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21344318Yc
    public final void release() {
        this.a.releaseSurface();
        C21378118ee c21378118ee = this.b;
        c21378118ee.LIZIZ.release();
        c21378118ee.LIZIZ.setOnPreparedListener(null);
        c21378118ee.LIZIZ.setOnBufferingUpdateListener(null);
        c21378118ee.LIZIZ.setOnInfoListener(null);
        c21378118ee.LIZIZ.setOnSeekCompleteListener(null);
        c21378118ee.LIZIZ.setOnCompletionListener(null);
        c21378118ee.LIZIZ.setOnVideoSizeChangedListener(null);
        c21378118ee.LIZIZ.setOnErrorListener(null);
        c21378118ee.LIZ = 8;
        c21378118ee.LIZJ = null;
        this.c = null;
    }

    @Override // X.InterfaceC21344318Yc
    public final void stop() throws IllegalStateException {
        C21378118ee c21378118ee = this.b;
        if (c21378118ee.LIZ == 4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(c21378118ee.LIZIZ);
            c21378118ee.LIZ = 6;
            AbstractC21377518eY abstractC21377518eY = c21378118ee.LIZJ;
            if (abstractC21377518eY != null) {
                abstractC21377518eY.LJI(c21378118ee.LIZIZ.getCurrentPosition(), c21378118ee.LIZIZ.getDuration());
            }
        }
    }

    @Override // X.InterfaceC21344318Yc
    public final void LIZLLL(AbstractC21377518eY abstractC21377518eY) {
        this.c = abstractC21377518eY;
    }

    @Override // X.C0ZRI
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.d = false;
        return false;
    }

    @Override // X.InterfaceC21344318Yc
    public final void setMute(boolean z) {
        this.b.LIZIZ.setVolume(0.0f, 0.0f);
    }

    public C21377918ec(C0ZRH videoView) {
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        this.a = videoView;
        C0IOE c0ioe = new C0IOE(this);
        QmiHandler.setName2(c0ioe, "BDASplashOSVideoController_<init>_weakHandler");
        this.g = c0ioe;
        videoView.setVideoViewCallback(this);
        Intrinsics.checkNotNullExpressionValue(videoView.getViewContext(), "videoView.viewContext");
        C21378118ee c21378118ee = new C21378118ee();
        this.b = c21378118ee;
        this.f = new ArrayList<>();
        c21378118ee.LIZJ = new AbstractC21377518eY() { // from class: X.18eb
            @Override // X.AbstractC21377518eY
            public final void LIZLLL() throws IllegalStateException {
                AbstractC21377518eY abstractC21377518eY = this.LIZ.c;
                if (abstractC21377518eY != null) {
                    abstractC21377518eY.LIZLLL();
                }
                this.LIZ.b.LIZIZ.setLooping(false);
                this.LIZ.setMute(true);
                C21378118ee c21378118ee2 = this.LIZ.b;
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c21378118ee2.LIZIZ);
                c21378118ee2.LIZ = 4;
                AbstractC21377518eY abstractC21377518eY2 = c21378118ee2.LIZJ;
                if (abstractC21377518eY2 != null) {
                    abstractC21377518eY2.LIZJ(false);
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LIZJ(boolean z) {
                AbstractC21377518eY abstractC21377518eY = this.LIZ.c;
                if (abstractC21377518eY != null) {
                    abstractC21377518eY.LIZJ(z);
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LJ(int i) {
                AbstractC21377518eY abstractC21377518eY = this.LIZ.c;
                if (abstractC21377518eY != null) {
                    abstractC21377518eY.LJ(i);
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LIZ(int i, boolean z) {
                AbstractC21377518eY abstractC21377518eY = this.LIZ.c;
                if (abstractC21377518eY != null) {
                    abstractC21377518eY.LIZ(i, z);
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LJFF(int i, boolean z) {
                AbstractC21377518eY abstractC21377518eY = this.LIZ.c;
                if (abstractC21377518eY != null) {
                    abstractC21377518eY.LJFF(i, z);
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LJI(int i, int i2) {
                AbstractC21377518eY abstractC21377518eY = this.LIZ.c;
                if (abstractC21377518eY != null) {
                    abstractC21377518eY.LJI(i, i2);
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LIZIZ(int i, String errorDesc, boolean z) {
                Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
                AbstractC21377518eY abstractC21377518eY = this.LIZ.c;
                if (abstractC21377518eY != null) {
                    abstractC21377518eY.LIZIZ(i, errorDesc, z);
                }
            }
        };
    }

    @Override // X.C0IOF
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 1000) {
            if (isVideoPlaying()) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                long j = this.e;
                long j2 = jUptimeMillis - j;
                long j3 = 100;
                if (j != 0 && j2 > 100) {
                    j3 = 100 - (j2 % 100);
                }
                Message messageObtainMessage = this.g.obtainMessage(1000);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "weakHandler.obtainMessag…_UPDATE_PLAYING_PROGRESS)");
                this.g.sendMessageDelayed(messageObtainMessage, j3);
                this.e = jUptimeMillis;
                return;
            }
            this.e = 0L;
        }
    }

    @Override // X.C0ZRI
    public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.d = true;
        Surface surface2 = this.a.getSurface();
        if (surface2 == null) {
            surface2 = new Surface(surface);
        }
        C21378118ee c21378118ee = this.b;
        c21378118ee.getClass();
        c21378118ee.LIZIZ.setSurface(surface2);
        if (this.d && !this.f.isEmpty()) {
            Iterator it = new ArrayList(this.f).iterator();
            while (it.hasNext()) {
                try {
                    ((Runnable) it.next()).run();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.vi.BDASplashOSVideoController", "execPendingActions", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            this.f.clear();
        }
    }

    @Override // X.InterfaceC21344318Yc
    public final boolean LJ(int i, String videoUrl, String str, boolean z) throws IllegalStateException, JSONException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        if (StringsKt__StringsKt.isBlank(videoUrl) || (str != null && (!StringsKt__StringsKt.isBlank(str)))) {
            return false;
        }
        this.a.setSurfaceViewVisibility(0);
        ARunnableS54S1100000_44 aRunnableS54S1100000_44 = new ARunnableS54S1100000_44(this, videoUrl, 10);
        if (this.d) {
            aRunnableS54S1100000_44.run();
            return true;
        }
        this.f.add(aRunnableS54S1100000_44);
        return true;
    }
}
