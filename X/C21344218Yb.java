package X;

import Y.ARunnableS175S0200000_44;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.18Yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21344218Yb extends AbstractC21344418Yd {
    public final C0ZRH LIZJ;
    public final Lazy LIZLLL;
    public C18YD LJ;
    public boolean LJFF;
    public boolean LJI;
    public C0IOE LJII;

    @Override // X.C18ZU
    public final void LIZIZ() {
        LIZLLL().setMute(true);
    }

    public final InterfaceC21344318Yc LIZLLL() {
        return (InterfaceC21344318Yc) this.LIZLLL.getValue();
    }

    @Override // X.C18ZU
    public final void destroy() {
        LIZLLL().release();
        C0IOE c0ioe = this.LJII;
        if (c0ioe != null) {
            QmiHandler.removeMessages2(c0ioe, 1);
            this.LJII = null;
        }
    }

    @Override // X.C18ZU
    public final void LIZ() throws JSONException {
        int currentPosition;
        long jLJJIZ;
        C18YD c18yd = this.LJ;
        if (c18yd == null) {
            return;
        }
        C21342518Xk c21342518Xk = c18yd.C;
        if (!this.LJFF) {
            if (this.LJI || LIZLLL().isVideoPlaying()) {
                this.LJFF = true;
                if (c18yd.LJJJJIZL()) {
                    jLJJIZ = c18yd.LJJIZ();
                } else {
                    if (LIZLLL().getCurrentPosition() > 0) {
                        currentPosition = LIZLLL().getCurrentPosition();
                    } else if (c21342518Xk != null) {
                        jLJJIZ = c21342518Xk.LJII;
                    } else {
                        currentPosition = 0;
                    }
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("duration", currentPosition);
                    C18XP.LIZ(c18yd, "show_over", jSONObject, jSONObject2);
                    Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
                    C18XT.LIZ().getClass();
                    SplashAdViewEventDispatcher.LJFF(currentPosition, c18yd);
                }
                currentPosition = (int) jLJJIZ;
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject22 = new JSONObject();
                jSONObject22.put("duration", currentPosition);
                C18XP.LIZ(c18yd, "show_over", jSONObject3, jSONObject22);
                Lazy<SplashAdViewEventDispatcher> lazy2 = SplashAdViewEventDispatcher.LIZIZ;
                C18XT.LIZ().getClass();
                SplashAdViewEventDispatcher.LJFF(currentPosition, c18yd);
            }
        }
    }

    @Override // X.C18ZU
    public final void stop(int i) {
        LIZLLL().stop();
    }

    @Override // X.AbstractC21344418Yd
    public final boolean LIZJ(final C18YD splashAd) {
        String downloadUrl;
        String str;
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        C21342518Xk c21342518Xk = splashAd.C;
        if (c21342518Xk == null) {
            return false;
        }
        this.LJ = splashAd;
        this.LIZ.LIZLLL();
        if (c21342518Xk.LJIIIZ) {
            downloadUrl = C21342318Xi.LJIIIIZZ(c21342518Xk);
        } else {
            downloadUrl = c21342518Xk.getDownloadUrl();
        }
        if (downloadUrl == null) {
            return false;
        }
        this.LIZJ.setVisibility(0);
        if (c21342518Xk.LJIIIIZZ) {
            C0ZRH c0zrh = this.LIZJ;
            int i = c21342518Xk.LJFF;
            int i2 = c21342518Xk.LJ;
            C0ZRF c0zrf = c0zrh.a;
            if (c0zrf != null) {
                c0zrf.g = i;
                c0zrf.h = i2;
                c0zrf.requestLayout();
            }
        }
        LIZLLL().LIZLLL(new AbstractC21377518eY() { // from class: X.18YY
            @Override // X.AbstractC21377518eY
            public final void LIZJ(boolean z) {
            }

            @Override // X.AbstractC21377518eY
            public final void LJI(int i3, int i4) {
            }

            @Override // X.AbstractC21377518eY
            public final void LJ(int i3) {
                System.currentTimeMillis();
                if (splashAd.LJJJJIZL()) {
                    this.LIZ.LIZ.LJII(splashAd.LJJIZ(), false);
                } else {
                    this.LIZ.LIZ.LJII(i3, false);
                }
                this.LIZ.LIZ.LIZ();
                C21344218Yb c21344218Yb = this.LIZ;
                C0IOE c0ioe = c21344218Yb.LJII;
                if (c0ioe != null) {
                    QmiHandler.removeMessages2(c0ioe, 1);
                    c21344218Yb.LJII = null;
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LIZ(int i3, boolean z) {
                C21344218Yb c21344218Yb = this.LIZ;
                c21344218Yb.LJI = true;
                c21344218Yb.LIZ.LIZJ();
            }

            @Override // X.AbstractC21377518eY
            public final void LIZIZ(int i3, String str2, boolean z) {
                C21344218Yb c21344218Yb = this.LIZ;
                C0IOE c0ioe = c21344218Yb.LJII;
                if (c0ioe != null) {
                    QmiHandler.removeMessages2(c0ioe, 1);
                    c21344218Yb.LJII = null;
                }
            }
        });
        InterfaceC21344318Yc interfaceC21344318YcLIZLLL = LIZLLL();
        if (c21342518Xk.LJIIIZ) {
            str = c21342518Xk.LJI;
        } else {
            str = "";
        }
        boolean zLIZJ = interfaceC21344318YcLIZLLL.LIZJ(downloadUrl, 0, c21342518Xk.LJIIIIZZ, splashAd.LJJJJIZL(), str, 1);
        if (zLIZJ) {
            TimonTransmit.android_view_View_post(this.LIZJ, new ARunnableS175S0200000_44(this, c21342518Xk, 16));
            C0IOE c0ioe = new C0IOE(new C0IOF() { // from class: X.18Ya
                @Override // X.C0IOF
                public final void handleMsg(Message message) {
                    C21344218Yb this$0 = this.a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.LIZ.LJ();
                    this$0.LIZLLL().release();
                }
            });
            QmiHandler.setName2(c0ioe, "MiniVideoSplashAdMaterialViewHolder_handleRealtimeDirectlyPlay");
            C0IOE c0ioe2 = c0ioe;
            c0ioe2.sendEmptyMessageDelayed(1, splashAd.LJJIZ() / 2);
            this.LJII = c0ioe2;
        }
        return zLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21344218Yb(C0ZRH mSplashVideoView, C18Z0 materialViewObserver) {
        super(materialViewObserver);
        Intrinsics.checkNotNullParameter(mSplashVideoView, "mSplashVideoView");
        Intrinsics.checkNotNullParameter(materialViewObserver, "materialViewObserver");
        this.LIZJ = mSplashVideoView;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 55));
    }
}
