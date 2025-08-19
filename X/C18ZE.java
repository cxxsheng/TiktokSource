package X;

import android.content.Context;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.18ZE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ZE implements InterfaceC21348918Zw, C18ZR {
    public static final /* synthetic */ int e = 0;
    public final C18YD a;
    public InterfaceC21347118Ze b;
    public C18XA c;
    public C21348518Zs d;

    @Override // X.C18ZR
    public final boolean LIZIZ() {
        throw null;
    }

    @Override // X.C18ZR
    public final void LIZJ() {
        C21348518Zs c21348518Zs = this.d;
        if (c21348518Zs != null) {
            c21348518Zs.LIZJ();
        }
    }

    @Override // X.C18ZR
    public final void LJ() {
        C21348518Zs c21348518Zs = this.d;
        if (c21348518Zs != null) {
            c21348518Zs.LJ();
        }
    }

    @Override // X.C18ZR
    public final void LJII() {
        C21348518Zs c21348518Zs = this.d;
        if (c21348518Zs != null) {
            c21348518Zs.LJII();
        }
    }

    @Override // X.InterfaceC21348918Zw
    public final void LIZ() {
        AbstractC21344418Yd abstractC21344418Yd;
        InterfaceC21347118Ze interfaceC21347118Ze = this.b;
        if (interfaceC21347118Ze != null) {
            C18ZD c18zd = (C18ZD) interfaceC21347118Ze;
            Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
            SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
            C18YD splashAd = c18zd.s;
            splashAdViewEventDispatcherLIZ.getClass();
            Intrinsics.checkNotNullParameter(splashAd, "splashAd");
            HashMap map = new HashMap();
            map.put("refer", "setting_page");
            SplashAdViewEventDispatcher.LJ(splashAd, 0.0f, 0.0f, map, null);
            c18zd.f4465t.getClass();
            c18zd.q = 12;
            C18ZS c18zs = c18zd.B;
            if (c18zs != null && (abstractC21344418Yd = c18zs.LIZIZ) != null) {
                abstractC21344418Yd.stop(12);
            }
            QmiHandler.removeMessages2(c18zd.u, 1);
        }
    }

    @Override // X.InterfaceC21348918Zw
    public final void onShake() throws JSONException {
        SplashAdLogger.SHOW.aLogI("BDASplashShakeViewManager", "触发摇一摇", 0L);
        C21348518Zs c21348518Zs = this.d;
        if (c21348518Zs != null) {
            c21348518Zs.setHasShown$SplashAd_release(true);
        }
        InterfaceC21347118Ze interfaceC21347118Ze = this.b;
        if (interfaceC21347118Ze != null) {
            ((C18ZD) interfaceC21347118Ze).LJIIZILJ();
        }
        C18YT c18yt = new C18YT();
        c18yt.LIZ(0, 0);
        c18yt.LJIIJ = "shake";
        c18yt.LIZLLL = "";
        C18YS c18ys = new C18YS(c18yt);
        Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
        C18XT.LIZ().LJI(this.a, c18ys);
        SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
        C18YD splashAd = this.a;
        splashAdViewEventDispatcherLIZ.getClass();
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        C18XO.LIZ().LIZLLL(splashAd, 0L, "shake", null, null);
        SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[shake]埋点", splashAd.k);
        C18YT c18yt2 = new C18YT();
        c18yt2.LIZ(0, 0);
        c18yt2.LIZIZ = true;
        c18yt2.LIZ = "click_normal_area";
        c18yt2.LJ = 0;
        c18yt2.LJFF = false;
        C18XA c18xa = this.c;
        if (c18xa != null) {
            ((C18YN) c18xa).LIZIZ(this.a, new C18YS(c18yt2), null);
        }
        LJFF(2);
    }

    @Override // X.C18ZR
    public final void LJFF(int i) {
        C21348518Zs c21348518Zs = this.d;
        if (c21348518Zs != null) {
            c21348518Zs.LJFF(i);
        }
    }

    public C18ZE(Context mContext, C18YD mSplashAd) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mSplashAd, "mSplashAd");
        this.a = mSplashAd;
    }

    @Override // X.InterfaceC21348918Zw
    public final void LIZLLL(float f, float f2) throws JSONException {
        C18YT c18yt = new C18YT();
        c18yt.LIZ((int) f, (int) f2);
        c18yt.LIZIZ = true;
        c18yt.LIZ = "click_normal_area";
        c18yt.LJ = 0;
        C18XA c18xa = this.c;
        if (c18xa != null) {
            ((C18YN) c18xa).LIZIZ(this.a, new C18YS(c18yt), null);
        }
        InterfaceC21347118Ze interfaceC21347118Ze = this.b;
        if (interfaceC21347118Ze != null) {
            ((C18ZD) interfaceC21347118Ze).LJIIZILJ();
        }
        LJFF(2);
    }
}
