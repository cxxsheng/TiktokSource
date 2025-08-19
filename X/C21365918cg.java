package X;

import android.content.Context;
import android.graphics.PointF;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.model.AdImageInfo;
import com.bytedance.android.ad.sdk.model.AdImageParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.io.File;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21365918cg implements C18ZR, C0IOF {
    public static final /* synthetic */ int o = 0;
    public final int a;
    public final ViewGroup b;
    public final AbstractC21360818br c;
    public InterfaceC21344318Yc d;
    public C21410618jt e;
    public C21370118dM f;
    public long g;
    public boolean h;
    public long i;
    public C0IOE j;
    public final Context k;
    public InterfaceC21372818dn l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4468m;
    public boolean n;

    @Override // X.C18ZR
    public final boolean LIZIZ() {
        throw null;
    }

    @Override // X.C18ZR
    public final void LIZJ() {
        throw null;
    }

    @Override // X.C18ZR
    public final void LJII() {
        throw null;
    }

    public final void LJIIIIZZ() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "fancy_material");
        this.c.LJ("fancy_play", map, new HashMap<>());
    }

    @Override // X.C18ZR
    public final void LJ() {
        if (this.h) {
            LJI(7, System.currentTimeMillis() - this.g);
            InterfaceC21344318Yc interfaceC21344318Yc = this.d;
            if (interfaceC21344318Yc != null) {
                interfaceC21344318Yc.release();
                this.d = null;
            }
            C21410618jt c21410618jt = this.e;
            if (c21410618jt != null) {
                C2354571GzU c2354571GzU = c21410618jt.LIZJ;
                if (c2354571GzU != null) {
                    c2354571GzU.release();
                }
                this.e = null;
            }
            this.h = false;
            InterfaceC21372818dn interfaceC21372818dn = this.l;
            if (interfaceC21372818dn != null) {
                interfaceC21372818dn.LIZ();
            }
        }
        C0IOE c0ioe = this.j;
        if (c0ioe != null) {
            QmiHandler.removeMessages2(c0ioe, 100);
        }
    }

    public final void LIZLLL() {
        int i;
        C0IOE c0ioe = this.j;
        if (c0ioe != null) {
            QmiHandler.removeMessages2(c0ioe, 100);
        }
        if (this.a == 12) {
            i = 1;
        } else {
            i = 0;
        }
        if (this.n) {
            HashMap<String, Object> map = new HashMap<>();
            HashMap<String, Object> map2 = new HashMap<>();
            int i2 = this.a;
            if (i2 == 12 || i2 == 27) {
                map.put("refer", "slide");
                map2.put("interaction", "slide");
                if (this.a == 12) {
                    map2.put("trigger_method", "interactive_gesture");
                }
            }
            this.c.LJI(null, new PointF(0.0f, 0.0f), map, map2, i);
            return;
        }
        this.c.LIZ(null, i);
    }

    public final void LJIIJ(long j) {
        if (j > 0) {
            C0IOE c0ioe = new C0IOE(this);
            QmiHandler.setName2(c0ioe, "EasterEggManagerImpl_startTimeOut");
            C0IOE c0ioe2 = c0ioe;
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            c0ioe2.sendMessageDelayed(messageObtain, j);
            this.j = c0ioe2;
        }
    }

    @Override // X.C18ZR
    public final void LJFF(int i) {
        if (i == 1 && this.h) {
            LJI(2, System.currentTimeMillis() - this.g);
            InterfaceC21344318Yc interfaceC21344318Yc = this.d;
            if (interfaceC21344318Yc != null) {
                interfaceC21344318Yc.release();
                this.d = null;
            }
            C21410618jt c21410618jt = this.e;
            if (c21410618jt != null) {
                C2354571GzU c2354571GzU = c21410618jt.LIZJ;
                if (c2354571GzU != null) {
                    c2354571GzU.release();
                }
                this.e = null;
            }
        }
        C0IOE c0ioe = this.j;
        if (c0ioe != null) {
            QmiHandler.removeMessages2(c0ioe, 100);
        }
    }

    public final void LJIIIZ(int i) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "fancy_material");
        map.put("video_length", Integer.valueOf(i));
        this.c.LJ("fancy_play_over", map, new HashMap<>());
    }

    @Override // X.C0IOF
    public final void handleMsg(Message message) {
        if (message != null && message.what == 100 && !this.f4468m) {
            this.h = false;
            LJIIIZ((int) (System.currentTimeMillis() - this.g));
            LIZLLL();
            this.f4468m = true;
        }
    }

    public final void LJI(int i, long j) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("refer", "fancy_material");
        if (j == 0) {
            map.put("duration", 0);
        } else {
            map.put("duration", Long.valueOf(System.currentTimeMillis() - j));
        }
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("break_reason", Integer.valueOf(i));
        this.c.LJ("fancy_play_break", map, map2);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.18dM] */
    public final boolean LIZ(C21371218dX easterEggData, InterfaceC21372818dn interfaceC21372818dn) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(easterEggData, "easterEggData");
        this.l = interfaceC21372818dn;
        this.i = easterEggData.LIZLLL;
        this.n = easterEggData.LJ;
        C21342618Xl c21342618Xl = easterEggData.LIZJ;
        C21342218Xh c21342218Xh = easterEggData.LIZ;
        C21342518Xk c21342518Xk = easterEggData.LIZIZ;
        if (c21342618Xl != null && (strLIZ = c21342618Xl.LIZ()) != null && new File(strLIZ).exists()) {
            this.h = true;
            C21410618jt c21410618jt = new C21410618jt(this.b, new InterfaceC21383018fR() { // from class: X.18dD
                @Override // X.InterfaceC21383018fR
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC21383018fR
                public final void onFail() {
                    C21365918cg c21365918cg = this.LIZ;
                    if (!c21365918cg.f4468m) {
                        c21365918cg.LIZLLL();
                        this.LIZ.f4468m = true;
                    }
                }

                @Override // X.InterfaceC21383018fR
                public final void LIZ() {
                    InterfaceC21372818dn interfaceC21372818dn2 = this.LIZ.l;
                    if (interfaceC21372818dn2 != null) {
                        interfaceC21372818dn2.LIZIZ();
                    }
                    this.LIZ.g = System.currentTimeMillis();
                    this.LIZ.LJIIIIZZ();
                    C21365918cg c21365918cg = this.LIZ;
                    c21365918cg.LJIIJ(c21365918cg.i);
                }

                @Override // X.InterfaceC21383018fR
                public final void onStop() {
                    C21365918cg c21365918cg = this.LIZ;
                    if (!c21365918cg.f4468m) {
                        c21365918cg.h = false;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C21365918cg c21365918cg2 = this.LIZ;
                        c21365918cg2.LJIIIZ((int) (jCurrentTimeMillis - c21365918cg2.g));
                        this.LIZ.LIZLLL();
                        this.LIZ.f4468m = true;
                    }
                }
            });
            c21410618jt.LIZ(c21342618Xl, null, false);
            this.e = c21410618jt;
            return true;
        }
        if (c21342218Xh != null && C21342318Xi.LJJ(c21342218Xh)) {
            if (C21342318Xi.LJJI(c21342218Xh, C18WR.LJII())) {
                SplashAdLogger.SHOW.aLogI("InteractEasterEggManagerImpl", "展示常规版彩蛋", 0L);
                this.h = true;
                C21348218Zp c21348218Zp = new C21348218Zp(this.k);
                ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageViewLIZ, new RelativeLayout.LayoutParams(-1, -1));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageViewLIZ, new View.OnClickListener() { // from class: X.18dm
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                    }
                });
                this.b.addView(imageViewLIZ);
                AdImageParams adImageParams = new AdImageParams();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(C21342318Xi.LJIILLIIL(c21342218Xh));
                adImageParams.LIZIZ = Uri.parse(StringBuilderCache.release(sb));
                c21348218Zp.LIZIZ(new InterfaceC21372118dg() { // from class: X.18dA
                    @Override // X.InterfaceC21372118dg
                    public final void LIZIZ() {
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onSuccess(AdImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZLLL() {
                        InterfaceC21372818dn interfaceC21372818dn2 = this.LIZ.l;
                        if (interfaceC21372818dn2 != null) {
                            interfaceC21372818dn2.LIZIZ();
                        }
                        this.LIZ.g = System.currentTimeMillis();
                        this.LIZ.LJIIIIZZ();
                        C21365918cg c21365918cg = this.LIZ;
                        c21365918cg.LJIIJ(c21365918cg.i);
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZ() {
                        C21365918cg c21365918cg = this.LIZ;
                        if (!c21365918cg.f4468m) {
                            c21365918cg.h = false;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C21365918cg c21365918cg2 = this.LIZ;
                            c21365918cg2.LJIIIZ((int) (jCurrentTimeMillis - c21365918cg2.g));
                            this.LIZ.LIZLLL();
                            this.LIZ.f4468m = true;
                        }
                    }

                    @Override // X.InterfaceC21372118dg
                    public final void LIZJ(InterfaceC21355618b1 animatable) {
                        Intrinsics.checkNotNullParameter(animatable, "animatable");
                    }

                    @Override // com.bytedance.android.ad.sdk.api.image.IAdImageDisplayListener
                    public final void onFailed(String str, Throwable th) {
                        this.LIZ.LIZLLL();
                    }
                }, adImageParams);
                return true;
            }
            LJI(8, 0L);
            LIZLLL();
            return true;
        }
        if (c21342518Xk == null || !C21342318Xi.LJJIFFI(c21342518Xk, C18WR.LJII())) {
            return false;
        }
        if (C21342318Xi.LJJIFFI(c21342518Xk, C18WR.LJII())) {
            SplashAdLogger.SHOW.aLogI("InteractEasterEggManagerImpl", "展示旗舰版彩蛋", 0L);
            this.h = true;
            C0ZRH c0zrh = new C0ZRH(this.k);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0zrh, new RelativeLayout.LayoutParams(-1, -1));
            this.f = new AbstractC21377518eY() { // from class: X.18dM
                @Override // X.AbstractC21377518eY
                public final void LIZJ(boolean z) {
                    InterfaceC21372818dn interfaceC21372818dn2 = this.LIZ.l;
                    if (interfaceC21372818dn2 != null) {
                        interfaceC21372818dn2.LIZIZ();
                    }
                    this.LIZ.g = System.currentTimeMillis();
                    this.LIZ.LJIIIIZZ();
                }

                @Override // X.AbstractC21377518eY
                public final void LIZ(int i, boolean z) {
                    C21365918cg c21365918cg = this.LIZ;
                    c21365918cg.h = false;
                    c21365918cg.LJIIIZ(i);
                    this.LIZ.LIZLLL();
                }

                @Override // X.AbstractC21377518eY
                public final void LIZIZ(int i, String str, boolean z) {
                    this.LIZ.LIZLLL();
                }
            };
            InterfaceC21344318Yc interfaceC21344318YcLIZ = C21371918de.LIZ(c0zrh);
            interfaceC21344318YcLIZ.LIZLLL(this.f);
            this.d = interfaceC21344318YcLIZ;
            if (interfaceC21344318YcLIZ.LJ(C18WZ.LJJIIZ, C21342318Xi.LJIJJ(c21342518Xk, false), c21342518Xk.LJI, c21342518Xk.LJIIIIZZ)) {
                interfaceC21344318YcLIZ.setMute(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c0zrh, new View.OnClickListener() { // from class: X.18dm
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                }
            });
            this.b.addView(c0zrh);
            return true;
        }
        LJI(8, 0L);
        LIZLLL();
        return true;
    }

    public C21365918cg(int i, ViewGroup mParentView, AbstractC21360818br mEventCallback) {
        Intrinsics.checkNotNullParameter(mParentView, "mParentView");
        Intrinsics.checkNotNullParameter(mEventCallback, "mEventCallback");
        this.a = i;
        this.b = mParentView;
        this.c = mEventCallback;
        Context context = mParentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mParentView.context");
        this.k = context;
        this.n = true;
    }
}
