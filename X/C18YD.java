package X;

import Y.AObjectS135S0000000_44;
import android.graphics.PointF;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.api.SplashLiveEnum;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import com.ss.android.ad.splash.core.model.SplashAdPeriod;
import com.ss.android.ad.splash.core.model.compliance.GestureInteractArea;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18YD, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18YD implements Cloneable, InterfaceC1569450qpo {
    public List<Long> A;
    public C21342518Xk C;
    public String C1;
    public int C2;
    public String C3;
    public int D;
    public List<String> G;
    public List<SplashAdPeriod> G2;
    public List<String> H;
    public boolean H1;
    public Long H2;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public C11HT f4457J;
    public C21490018wh K;
    public boolean L1;
    public String M;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4458O;
    public int P0;
    public boolean P1;
    public int P2;
    public C18ZO R;
    public C18ZC S;
    public String T;
    public boolean T1;
    public int V0;
    public String V1;
    public C21342918Xo V2;
    public C18XV W;

    /* renamed from: X, reason: collision with root package name */
    public C18YG f4459X;
    public String Z;
    public JSONObject a;
    public C21342218Xh b;
    public C18YE b1;
    public C18XU b2;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public C21342218Xh g2;
    public int h;
    public int i;
    public int j;
    public long k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f4461m;
    public String n;
    public String o;
    public C18YK o3;
    public C21363818cL p;
    public C21351818aP p1;
    public int p2;
    public C21342818Xn q;
    public C21352418aV r;
    public C18YA s;

    /* renamed from: t, reason: collision with root package name */
    public C18YH f4462t;
    public String u;
    public String u1;
    public int u2;
    public String v;
    public boolean v2;
    public String w;
    public int x;
    public String x1;
    public JSONObject x2;
    public String y1;
    public String y2;
    public long z;
    public final List<C18YD> y = new ArrayList();
    public int B = 0;
    public int E = 0;
    public int F = 0;
    public int L = 0;
    public int P = 1;
    public int Q = 0;
    public boolean U = false;
    public int V = 0;

    /* renamed from: Y, reason: collision with root package name */
    public String f4460Y = "web";
    public int H0 = UserPublishActiveness.INVALID_VALUE;
    public int L0 = 0;
    public int g1 = 0;
    public volatile boolean v1 = false;
    public int T2 = -1;

    @Override // X.InterfaceC1569450qpo
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC1569450qpo
    public final String LIZ() {
        return this.N;
    }

    @Override // X.InterfaceC1569450qpo
    public final String LIZIZ() {
        return this.C1;
    }

    @Override // X.InterfaceC1569450qpo
    public final int LIZJ() {
        return this.L;
    }

    @Override // X.InterfaceC1569450qpo
    public final int LJII() {
        return this.V;
    }

    @Override // X.InterfaceC1569450qpo
    public final int LJIIIZ() {
        return this.F;
    }

    @Override // X.InterfaceC1569450qpo
    public final String LJIILIIL() {
        return this.x1;
    }

    @Override // X.InterfaceC1569450qpo
    public final String LJIILL() {
        return this.n;
    }

    @Override // X.InterfaceC1569450qpo
    public final String LJIJJ() {
        return this.Z;
    }

    @Override // X.InterfaceC1569450qpo
    public final int LJIJJLI() {
        return this.g1;
    }

    @Override // X.InterfaceC1569450qpo
    public final String LJIL() {
        return this.w;
    }

    @Override // X.InterfaceC1569450qpo
    public final String LJJ() {
        return this.y1;
    }

    @Override // X.InterfaceC1569450qpo
    public final String LJJI() {
        return this.M;
    }

    @Override // X.InterfaceC1569450qpo
    public final boolean LJJII() {
        return this.T1;
    }

    @Override // X.InterfaceC1569450qpo
    public final JSONObject LJJIIZ() {
        return this.x2;
    }

    @Override // X.InterfaceC1569450qpo
    public final long getId() {
        return this.k;
    }

    @Override // X.InterfaceC1569450qpo
    public final String getWebUrl() {
        return this.v;
    }

    @Override // X.InterfaceC1569450qpo
    public final int LJFF() {
        int i = this.T2;
        if (i >= 0) {
            return i;
        }
        return this.B;
    }

    public final boolean LJJJJI() {
        if (this.L == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJJJJLI() {
        if (this.g == 1) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    @Override // X.InterfaceC1569450qpo
    public final long LJIIZILJ() {
        return this.c + (this.e * 1000);
    }

    public final long LJJIL() {
        return this.c + (this.e * 1000) + (this.d * 1000);
    }

    public final int LJJJ() {
        if (this.T2 >= 0) {
            return this.V2.LIZLLL;
        }
        return this.x;
    }

    public final C21342218Xh LJJJIL() {
        if (this.T2 >= 0) {
            return this.V2.LIZ;
        }
        return this.b;
    }

    public final boolean LJJJJL() {
        if (LJFF() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1569450qpo
    public final boolean LJIIIIZZ() {
        GestureInteractArea gestureInteractArea;
        C21363818cL c21363818cL = this.p;
        if (c21363818cL != null && c21363818cL.LIZ == 12 && (gestureInteractArea = c21363818cL.LJII) != null && C21342318Xi.LJJI(gestureInteractArea.LIZIZ, C18WR.LJII())) {
            return true;
        }
        return false;
    }

    public final boolean LJJIIZI() {
        long j;
        int i;
        if (this.T2 >= 0) {
            j = this.V2.LIZIZ;
        } else {
            j = this.f;
        }
        C18ZC c18zc = this.S;
        if (c18zc != null) {
            i = c18zc.LJIIIZ;
        } else {
            i = 0;
        }
        if (j <= i * 1000) {
            return false;
        }
        return true;
    }

    public final String LJJIJL() {
        String str;
        C18XU c18xu = this.b2;
        if (c18xu == null) {
            return "";
        }
        C21342218Xh c21342218Xh = c18xu.LIZIZ;
        if (c21342218Xh != null) {
            str = c21342218Xh.LIZLLL;
        } else {
            str = null;
        }
        String strLJIILJJIL = C21342318Xi.LJIILJJIL(str);
        if (strLJIILJJIL == null) {
            return "";
        }
        return strLJIILJJIL;
    }

    public final long LJJIZ() {
        long j;
        if (this.T2 >= 0) {
            j = this.V2.LIZIZ;
        } else {
            j = this.f;
        }
        if (j < 1000) {
            return 1000L;
        }
        return j;
    }

    public final boolean LJJJJIZL() {
        if (this.T2 >= 0) {
            if (this.V2.LIZJ != 1) {
                return false;
            }
            return true;
        }
        if (this.h != 1) {
            return false;
        }
        return true;
    }

    public final boolean LJJJJJ() {
        if (LJFF() != 0 && LJFF() != 6) {
            return false;
        }
        return true;
    }

    public final Object clone() {
        try {
            C18YD c18yd = (C18YD) super.clone();
            if (c18yd == null) {
                return this;
            }
            return c18yd;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.mo.spl9", "clo1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return this;
        }
    }

    public final boolean LJJJJ() {
        if (TextUtils.isEmpty(this.l) && TextUtils.isEmpty(this.n) && TextUtils.isEmpty(this.v) && TextUtils.isEmpty(this.o)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJJJL() {
        /*
            r5 = this;
            long r3 = r5.k
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            r2 = 1
            if (r0 <= 0) goto L1f
            X.18Wb r0 = X.C18WZ.LIZLLL()
            boolean r0 = r0.LJJIJIIJI
            if (r0 == 0) goto L20
            int r1 = r5.LJFF()
            if (r1 == 0) goto L2c
            if (r1 == r2) goto L2c
            r0 = 2
            if (r1 == r0) goto L21
            r0 = 6
            if (r1 == r0) goto L2c
        L1f:
            r2 = 0
        L20:
            return r2
        L21:
            X.18Xk r0 = r5.C
            if (r0 == 0) goto L1f
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto L20
            goto L1f
        L2c:
            X.18Xh r0 = r5.LJJJIL()
            if (r0 == 0) goto L1f
            X.18Xh r0 = r5.LJJJIL()
            boolean r0 = r0.LIZJ()
            if (r0 != 0) goto L20
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18YD.LJJJJJL():boolean");
    }

    @Override // X.InterfaceC1569450qpo
    public final String getLogExtra() {
        String str = C18W1.LIZIZ().LJIIIIZZ;
        if (!TextUtils.isEmpty(str) && !this.v1 && this.u != null) {
            synchronized (this) {
                if (!this.v1) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.u);
                        jSONObject.put("vid", str);
                        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        this.v1 = true;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.mo.spl9", "glex", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return this.u;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashAd{mSplashAdImageInfo=");
        sb.append(this.b);
        sb.append(", mFetchTime=");
        sb.append(this.c);
        sb.append(", mExpireSeconds=");
        sb.append(this.d);
        sb.append(", mDisplayAfter=");
        sb.append(this.e);
        sb.append(", mDisplayTimeMs=");
        sb.append(this.f);
        sb.append(", mBannerMode=");
        sb.append(this.g);
        sb.append(", mRepeat=");
        sb.append(this.h);
        sb.append(", mId=");
        sb.append(this.k);
        sb.append(", mOpenUrl='");
        sb.append(this.l);
        sb.append('\'');
        sb.append(", mAppOpenUrl='");
        sb.append(this.f4461m);
        sb.append('\'');
        sb.append(", mMicroAppOpenUrl='");
        sb.append(this.n);
        sb.append('\'');
        sb.append(", mWechatMicroAppOpenUrl='");
        sb.append(this.o);
        sb.append('\'');
        sb.append(", mLogExtra='");
        sb.append(this.u);
        sb.append('\'');
        sb.append(", mWebUrl='");
        sb.append(this.v);
        sb.append('\'');
        sb.append(", mWebTitle='");
        sb.append(this.w);
        sb.append('\'');
        sb.append(", mImageMode=");
        sb.append(this.x);
        sb.append(", mTimeGapSplash=");
        sb.append(this.y);
        sb.append(", mSplashId=");
        sb.append(this.z);
        sb.append(", disablePeriods=");
        sb.append(this.A);
        sb.append(", mInterceptedFlag=");
        sb.append(this.D);
        sb.append(", mSplashType=");
        sb.append(this.B);
        sb.append(", mSplashVideoInfo=");
        sb.append(this.C);
        sb.append(", mCallbackCode=");
        sb.append(this.E);
        sb.append(", mSplashAdLoadType=");
        sb.append(this.F);
        sb.append(", mWebUrlList=");
        sb.append((Object) null);
        sb.append(", mOpenUrlList=");
        sb.append((Object) null);
        sb.append(", mTrackUrlList=");
        sb.append(this.G);
        sb.append(", mClickTrackUrlList=");
        sb.append(this.H);
        sb.append(", mOrientation=");
        sb.append(this.I);
        sb.append(", mCanvasInfo=");
        sb.append(this.f4457J);
        sb.append(", mShareAdInfo=");
        sb.append(this.K);
        sb.append(", mSplashShowType=");
        sb.append(this.L);
        sb.append(", mSplashAdId=");
        sb.append(this.M);
        sb.append(", mNormalSplashAdId=");
        sb.append(this.N);
        sb.append(", isSplashChainForTopView=");
        sb.append(this.f4458O);
        sb.append(", mPredownload=");
        sb.append(this.P);
        sb.append(", mMicroPreload=");
        sb.append(this.Q);
        sb.append(", mPreloadWeb=");
        sb.append(this.V);
        sb.append(", mSplashAdComplianceArea");
        sb.append(this.p);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C18YD) || ((C18YD) obj).k != this.k) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1569450qpo
    public final void LJJIIJ(SplashLiveEnum splashLiveEnum) {
        SplashAdLiveParam splashAdLiveParam;
        SplashAdLiveParam splashAdLiveParam2;
        C21351818aP c21351818aP = this.p1;
        if (c21351818aP != null && (splashAdLiveParam2 = c21351818aP.LJIILLIIL) != null) {
            splashAdLiveParam2.getClass();
            Intrinsics.checkNotNullParameter(splashLiveEnum, "<set-?>");
            splashAdLiveParam2.LIZJ = splashLiveEnum;
        }
        C21363818cL c21363818cL = this.p;
        if (c21363818cL != null && (splashAdLiveParam = c21363818cL.LJJIJ) != null) {
            splashAdLiveParam.getClass();
            Intrinsics.checkNotNullParameter(splashLiveEnum, "<set-?>");
            splashAdLiveParam.LIZJ = splashLiveEnum;
        }
    }

    public final C18YM LJJIJIL(String str) {
        C18YF c18yf = new C18YF();
        c18yf.LIZ = this.k;
        c18yf.LIZIZ = this.u;
        c18yf.LIZJ = str;
        c18yf.LIZLLL = this.I;
        c18yf.LJ = this.D;
        c18yf.LJFF = this.i;
        c18yf.LJII = this.f4457J;
        c18yf.LJI = this.K;
        c18yf.LJIIIIZZ = this.f4459X;
        c18yf.LJIIIZ = null;
        c18yf.LJIIJ = this.x1;
        c18yf.LJIIJJI = this.y1;
        c18yf.LJIIL = this.C1;
        c18yf.LJIILIIL = this.v2;
        c18yf.LJIILJJIL = this.x2;
        c18yf.LJIILL = this.y2;
        return new C18YM(c18yf);
    }

    public final void LJJIJIIJIL(JSONObject jSONObject, long j, boolean z) throws JSONException {
        ArrayList arrayList;
        C18XV c18xv;
        C1918980zvZ c1918980zvZ;
        C18YE c18ye;
        C19522211Jh c19522211Jh;
        C19517611Hn c19517611Hn;
        C18YH c18yh;
        C21342818Xn c21342818Xn;
        boolean z2;
        C21342218Xh c21342218XhLIZ;
        boolean z3;
        C18XU c18xu;
        C18YK c18yk;
        C21342918Xo c21342918Xo;
        C21368618d7 c21368618d7;
        if (j > 0) {
            this.c = j;
        }
        this.a = jSONObject;
        this.k = jSONObject.optLong("id");
        this.v = jSONObject.optString("web_url");
        this.l = jSONObject.optString("open_url");
        this.f4461m = jSONObject.optString("app_open_url");
        this.n = jSONObject.optString("mp_url");
        this.o = jSONObject.optString("wechat_mp_info");
        this.u = jSONObject.optString("log_extra");
        this.E = jSONObject.optInt("callback_code", 0);
        this.b = C21342218Xh.LIZ(jSONObject.optJSONObject("image_info"));
        this.f = jSONObject.optLong("display_time_ms");
        this.h = jSONObject.optInt("repeat");
        this.g = jSONObject.optInt("banner_mode");
        this.F = jSONObject.optInt("splash_load_type", 0);
        this.x = jSONObject.optInt("image_mode", 0);
        this.I = jSONObject.optInt("orientation");
        this.w = jSONObject.optString("web_title");
        this.e = jSONObject.optLong("display_after", 0L);
        this.d = jSONObject.optLong("expire_seconds");
        this.z = jSONObject.optLong("splash_id");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("disable_periods");
        if (jSONArrayOptJSONArray == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(Long.valueOf(jSONArrayOptJSONArray.optLong(i)));
            }
        }
        this.A = arrayList;
        this.D = jSONObject.optInt("intercept_flag");
        this.B = jSONObject.optInt("splash_type");
        this.i = jSONObject.optInt("ad_lp_style");
        this.j = jSONObject.optInt("show_expected");
        this.L = jSONObject.optInt("splash_show_type", 0);
        this.M = jSONObject.optString("splash_ad_id", "");
        this.N = jSONObject.optString("ad_id", "");
        this.f4458O = jSONObject.optBoolean("topview_trace_splash_chain", false);
        this.P = jSONObject.optInt("predownload", 1);
        this.Q = jSONObject.optInt("preload_mp", 0);
        this.T = jSONObject.optString("predownload_text");
        this.V = jSONObject.optInt("preload_web", 0);
        this.f4460Y = jSONObject.optString("type", "web");
        jSONObject.optInt("ad_style", 0);
        this.H0 = jSONObject.optInt("repeat_times", UserPublishActiveness.INVALID_VALUE);
        this.P0 = jSONObject.optInt("logo_color", 0);
        this.V0 = jSONObject.optInt("theme_style", 0);
        jSONObject.optInt("ad_server_select", 0);
        jSONObject.optString("splash_extra");
        this.g1 = jSONObject.optInt("enable_prerender_web", 0);
        if (z) {
            this.c = jSONObject.optLong("model_fetch_time", 0L);
        } else {
            try {
                this.a.putOpt("model_fetch_time", Long.valueOf(this.c));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.mo.spl9", "extbas3i", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.u1 = jSONObject.optString("display_density");
        this.p2 = jSONObject.optInt("launch_type", 0);
        this.u2 = jSONObject.optInt("ad_platform", 0);
        this.v2 = jSONObject.optBoolean("use_goods_detail", false);
        try {
            this.x2 = new JSONObject(jSONObject.optString("raw_live"));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.ad.spl.co.mo.spl9", "extbas3i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        this.y2 = jSONObject.optString("brand_coupon_info");
        this.C2 = jSONObject.optInt("force_realtime", 0);
        this.G2 = C1147780frh.LIZIZ(jSONObject, "period_list", new AObjectS135S0000000_44(3));
        this.H2 = Long.valueOf(jSONObject.optLong("server_ad_start_time"));
        this.P2 = jSONObject.optInt("adapt_resource_density");
        this.C3 = jSONObject.optString("raw_ad_data");
        this.Z = jSONObject.optString("site_id", "");
        if ("canvas".equalsIgnoreCase(jSONObject.optString("style")) && !C20464714vi.LIZIZ(this.Z)) {
            C11HT c11ht = new C11HT();
            this.f4457J = c11ht;
            c11ht.LIZ = this.Z;
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("interval_creative");
        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject != null) {
                    C18YD c18yd = new C18YD();
                    c18yd.LJJIJIIJIL(jSONObjectOptJSONObject, j, z);
                    ((ArrayList) this.y).add(c18yd);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("track_url_list");
        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() != 0) {
            this.G = new ArrayList();
            for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                try {
                    ((ArrayList) this.G).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray3, i3));
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.ad.spl.co.mo.spl9", "exttraur", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("click_track_url_list");
        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() != 0) {
            this.H = new ArrayList();
            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                try {
                    ((ArrayList) this.H).add(JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray4, i4));
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.a.ad.spl.co.mo.spl9", "exttraur", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("share_info");
        if (jSONObjectOptJSONObject2 != null) {
            this.K = new C21490018wh(jSONObjectOptJSONObject2);
        }
        if (LJFF() == 2) {
            C21342518Xk c21342518Xk = new C21342518Xk();
            this.C = c21342518Xk;
            try {
                c21342518Xk.LIZ(JSONObjectProtectorUtils.getJSONObject(jSONObject, "video_info"));
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.ad.spl.co.mo.spl9", "extvii", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.R = C18ZO.LIZ(jSONObject.optJSONObject("label_info"));
        this.S = C18ZC.LIZ(jSONObject.optJSONObject("skip_info"));
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("promotion_icon");
        if (jSONObjectOptJSONObject3 == null) {
            c18xv = null;
        } else {
            jSONObjectOptJSONObject3.optString("promotion_icon_url");
            jSONObjectOptJSONObject3.optLong("promotion_show_time", -1L);
            jSONObjectOptJSONObject3.optInt("promotion_style", 0);
            jSONObjectOptJSONObject3.optString("text", "");
            jSONObjectOptJSONObject3.optInt("promotion_type", 0);
            JSONArray jSONArrayOptJSONArray5 = jSONObjectOptJSONObject3.optJSONArray("icon_coordinate");
            if (jSONArrayOptJSONArray5 != null && jSONArrayOptJSONArray5.length() >= 2) {
                jSONArrayOptJSONArray5.optInt(0);
                jSONArrayOptJSONArray5.optInt(1);
            }
            String strOptString = jSONObjectOptJSONObject3.optString("trans_url");
            jSONObjectOptJSONObject3.optString("background_color");
            c18xv = new C18XV(strOptString);
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("search_info");
            if (jSONObjectOptJSONObject4 == null) {
                c1918980zvZ = null;
            } else {
                C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObjectOptJSONObject4.optJSONObject("icon_info"));
                String keyword = jSONObjectOptJSONObject4.optString("keyword");
                Intrinsics.checkNotNullExpressionValue(keyword, "keyword");
                c1918980zvZ = new C1918980zvZ(c21342218XhLIZ2, keyword);
            }
            c18xv.LIZIZ = c1918980zvZ;
        }
        this.W = c18xv;
        String strOptString2 = jSONObject.optString("download_url", "");
        String strOptString3 = jSONObject.optString("package", "");
        String strOptString4 = jSONObject.optString("app_name", "");
        String strOptString5 = jSONObject.optString("avatar_url", "");
        String str = this.f4460Y;
        C18YG c18yg = new C18YG();
        c18yg.LIZ = str;
        c18yg.LIZIZ = strOptString2;
        c18yg.LIZJ = strOptString4;
        c18yg.LIZLLL = strOptString3;
        c18yg.LJ = strOptString5;
        this.f4459X = c18yg;
        JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("shake_style_info");
        if (jSONObjectOptJSONObject5 == null) {
            c18ye = null;
        } else {
            c18ye = new C18YE();
            int iOptInt = jSONObjectOptJSONObject5.optInt("shake_type", 0);
            if (iOptInt != 0) {
                iOptInt = 3;
            }
            c18ye.LIZ = iOptInt;
            String strOptString6 = jSONObjectOptJSONObject5.optString("tips_text", "摇惊喜");
            c18ye.LIZIZ = strOptString6;
            if (strOptString6.isEmpty()) {
                c18ye.LIZIZ = "摇惊喜";
            }
            c18ye.LIZJ = C21342218Xh.LIZ(jSONObjectOptJSONObject5.optJSONObject("shake_image"));
            JSONArray jSONArrayOptJSONArray6 = jSONObjectOptJSONObject5.optJSONArray("shake_sensitivity");
            ArrayList arrayList2 = new ArrayList();
            if (jSONArrayOptJSONArray6 != null) {
                for (int i5 = 0; i5 < jSONArrayOptJSONArray6.length(); i5++) {
                    JSONObject jSONObjectOptJSONObject6 = jSONArrayOptJSONArray6.optJSONObject(i5);
                    if (jSONObjectOptJSONObject6 == null) {
                        c19517611Hn = null;
                    } else {
                        JSONObject jSONObjectOptJSONObject7 = jSONObjectOptJSONObject6.optJSONObject("schedule");
                        if (jSONObjectOptJSONObject7 == null) {
                            c19522211Jh = null;
                        } else {
                            c19522211Jh = new C19522211Jh(jSONObjectOptJSONObject7.optLong("start"), jSONObjectOptJSONObject7.optLong("end"));
                        }
                        c19517611Hn = new C19517611Hn(c19522211Jh, jSONObjectOptJSONObject6.optInt("sensitivity"));
                    }
                    arrayList2.add(c19517611Hn);
                }
            }
            c18ye.LJ = arrayList2;
            jSONObjectOptJSONObject5.optInt("duration");
            jSONObjectOptJSONObject5.optString("setting_title");
            String strOptString7 = jSONObjectOptJSONObject5.optString("setting_text", "");
            c18ye.LIZLLL = strOptString7;
            if (strOptString7.isEmpty()) {
                c18ye.LIZLLL = "摇一摇设置";
            }
            c18ye.LJFF = jSONObjectOptJSONObject5.optInt("splash_shake_enable_click", 0);
            c18ye.LJI = jSONObjectOptJSONObject5.optInt("splash_shake_click_extra", 0);
            c18ye.LJII = jSONObjectOptJSONObject5.optInt("splash_shake_tips_index", 6);
            c18ye.LJIIIIZZ = jSONObjectOptJSONObject5.optInt("splash_shake_time_after_ms", 0);
            c18ye.LJIILL = jSONObjectOptJSONObject5.optInt("shake_interval", -1);
            c18ye.LJIIIZ = (float) jSONObjectOptJSONObject5.optDouble("shake_accelerometer_x", 1.0d);
            c18ye.LJIIJ = (float) jSONObjectOptJSONObject5.optDouble("shake_accelerometer_y", 1.0d);
            c18ye.LJIIJJI = (float) jSONObjectOptJSONObject5.optDouble("shake_accelerometer_z", 1.0d);
            JSONObject jSONObjectOptJSONObject8 = jSONObjectOptJSONObject5.optJSONObject("splash_shake_compliance");
            if (jSONObjectOptJSONObject8 != null) {
                c18ye.LJIIL = jSONObjectOptJSONObject8.optInt("type");
                c18ye.LJIILLIIL = jSONObjectOptJSONObject8.optInt("shake_angle_x", -1);
                c18ye.LJIIZILJ = jSONObjectOptJSONObject8.optInt("shake_angle_y", -1);
                c18ye.LJIJ = jSONObjectOptJSONObject8.optInt("shake_angle_z", -1);
                c18ye.LJIILIIL = jSONObjectOptJSONObject8.optInt("shake_count", -1);
                c18ye.LJIILJJIL = jSONObjectOptJSONObject8.optInt("shake_time_ms", -1);
            }
            JSONObject jSONObjectOptJSONObject9 = jSONObjectOptJSONObject5.optJSONObject("guide_image_point");
            if (jSONObjectOptJSONObject9 != null) {
                c18ye.LJIJI = new PointF((float) jSONObjectOptJSONObject9.optDouble("center_x"), (float) jSONObjectOptJSONObject9.optDouble("center_y"));
            }
            c18ye.LJIJJ = jSONObjectOptJSONObject5.optString("shake_background_color");
            c18ye.LJIJJLI = (float) jSONObjectOptJSONObject5.optDouble("shake_animation_alpha", 1.0d);
        }
        this.b1 = c18ye;
        this.p1 = C21351718aO.LIZ(jSONObject.optJSONObject("click_area"));
        this.x1 = jSONObject.optString("native_site_config");
        this.y1 = jSONObject.optString("native_site_ad_info");
        this.C1 = jSONObject.optString("app_data");
        this.p = C21363618cJ.LIZ(jSONObject.optJSONObject("compliance_area"));
        JSONObject jSONObjectOptJSONObject10 = jSONObject.optJSONObject("material_area");
        if (jSONObjectOptJSONObject10 == null) {
            c18yh = null;
        } else {
            c18yh = new C18YH(jSONObjectOptJSONObject10.optInt("style"));
        }
        this.f4462t = c18yh;
        this.s = C18Y9.LIZ(jSONObject.optJSONObject("background_area"));
        String strOptString8 = jSONObject.optString("reading_info", "");
        this.V1 = strOptString8;
        if (!TextUtils.isEmpty(strOptString8)) {
            try {
                this.g2 = C21342218Xh.LIZ(new JSONObject(this.V1).optJSONObject("icon_info"));
            } catch (JSONException e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.ad.spl.co.mo.spl9", "extrea7i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
            }
        }
        JSONObject jSONObjectOptJSONObject11 = jSONObject.optJSONObject("splash_module_info");
        if (jSONObjectOptJSONObject11 == null) {
            c21342818Xn = null;
        } else {
            int iOptInt2 = jSONObjectOptJSONObject11.optInt("style");
            ArrayList arrayList3 = new ArrayList();
            JSONArray jSONArrayOptJSONArray7 = jSONObjectOptJSONObject11.optJSONArray("video_list");
            if (jSONArrayOptJSONArray7 != null) {
                int length3 = jSONArrayOptJSONArray7.length();
                for (int i6 = 0; i6 < length3; i6++) {
                    JSONObject jSONObjectOptJSONObject12 = jSONArrayOptJSONArray7.optJSONObject(i6);
                    if (jSONObjectOptJSONObject12 != null) {
                        C21342518Xk c21342518Xk2 = new C21342518Xk();
                        c21342518Xk2.LIZ(jSONObjectOptJSONObject12);
                        arrayList3.add(c21342518Xk2);
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            JSONArray jSONArrayOptJSONArray8 = jSONObjectOptJSONObject11.optJSONArray("video_extra_info_list");
            if (jSONArrayOptJSONArray8 != null) {
                int length4 = jSONArrayOptJSONArray8.length();
                for (int i7 = 0; i7 < length4; i7++) {
                    JSONObject jSONObjectOptJSONObject13 = jSONArrayOptJSONArray8.optJSONObject(i7);
                    if (jSONObjectOptJSONObject13 != null) {
                        arrayList4.add(C204922150j.LIZ(jSONObjectOptJSONObject13));
                    }
                }
            }
            ArrayList arrayList5 = new ArrayList();
            JSONArray jSONArrayOptJSONArray9 = jSONObjectOptJSONObject11.optJSONArray("image_list");
            if (jSONArrayOptJSONArray9 != null) {
                int length5 = jSONArrayOptJSONArray9.length();
                for (int i8 = 0; i8 < length5; i8++) {
                    JSONObject jSONObjectOptJSONObject14 = jSONArrayOptJSONArray9.optJSONObject(i8);
                    if (jSONObjectOptJSONObject14 != null && (c21342218XhLIZ = C21342218Xh.LIZ(jSONObjectOptJSONObject14)) != null) {
                        arrayList5.add(c21342218XhLIZ);
                    }
                }
            }
            ArrayList arrayList6 = new ArrayList();
            JSONArray jSONArrayOptJSONArray10 = jSONObjectOptJSONObject11.optJSONArray("image_extra_info_list");
            if (jSONArrayOptJSONArray10 != null) {
                int length6 = jSONArrayOptJSONArray10.length();
                for (int i9 = 0; i9 < length6; i9++) {
                    JSONObject jSONObjectOptJSONObject15 = jSONArrayOptJSONArray10.optJSONObject(i9);
                    if (jSONObjectOptJSONObject15 != null) {
                        arrayList6.add(C204922150j.LIZ(jSONObjectOptJSONObject15));
                    }
                }
            }
            ArrayList arrayList7 = new ArrayList();
            JSONArray jSONArrayOptJSONArray11 = jSONObjectOptJSONObject11.optJSONArray("title_list");
            if (jSONArrayOptJSONArray11 != null) {
                int length7 = jSONArrayOptJSONArray11.length();
                for (int i10 = 0; i10 < length7; i10++) {
                    JSONObject jSONObjectOptJSONObject16 = jSONArrayOptJSONArray11.optJSONObject(i10);
                    if (jSONObjectOptJSONObject16 != null) {
                        String text = jSONObjectOptJSONObject16.optString("text");
                        String textColor = jSONObjectOptJSONObject16.optString("text_color");
                        int iOptInt3 = jSONObjectOptJSONObject16.optInt("text_size");
                        if (jSONObjectOptJSONObject16.optInt("text_weight") == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        float fOptDouble = (float) jSONObjectOptJSONObject16.optDouble("text_center_x", 0.0d);
                        float fOptDouble2 = (float) jSONObjectOptJSONObject16.optDouble("text_center_y", 0.0d);
                        int iOptInt4 = jSONObjectOptJSONObject16.optInt("location_type", 0);
                        Intrinsics.checkNotNullExpressionValue(text, "text");
                        Intrinsics.checkNotNullExpressionValue(textColor, "textColor");
                        arrayList7.add(new C18YJ(text, textColor, iOptInt3, z2, fOptDouble, fOptDouble2, iOptInt4));
                    }
                }
            }
            c21342818Xn = new C21342818Xn(iOptInt2, arrayList3, arrayList4, arrayList5, arrayList6, arrayList7);
        }
        this.q = c21342818Xn;
        JSONObject jSONObjectOptJSONObject17 = jSONObject.optJSONObject("bds_info");
        if (jSONObjectOptJSONObject17 == null) {
            c18xu = null;
        } else {
            if (jSONObjectOptJSONObject17.optInt("is_zoom_out") == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            c18xu = new C18XU(C21342218Xh.LIZ(jSONObjectOptJSONObject17.optJSONObject("zoom_out_image_info")), z3);
        }
        this.b2 = c18xu;
        this.r = C21352218aT.LIZ(jSONObject.optJSONObject("demotion_area"));
        JSONObject jSONObjectOptJSONObject18 = jSONObject.optJSONObject("float_layer_data");
        if (jSONObjectOptJSONObject18 == null) {
            c18yk = null;
        } else {
            int iOptInt5 = jSONObjectOptJSONObject18.optInt("render_type");
            List listLIZ = C20315614Ul.LIZ(jSONObjectOptJSONObject18.optJSONArray("creative_download_url"));
            String creativeRawData = jSONObjectOptJSONObject18.optString("creative_raw_data");
            String templateUrl = jSONObjectOptJSONObject18.optString("template_url");
            C21342218Xh c21342218XhLIZ3 = C21342218Xh.LIZ(jSONObjectOptJSONObject18.optJSONObject("creative_image"));
            C21342218Xh c21342218XhLIZ4 = C21342218Xh.LIZ(jSONObjectOptJSONObject18.optJSONObject("creative_image_custom"));
            int iOptInt6 = jSONObjectOptJSONObject18.optInt("creative_custom_index");
            int iOptInt7 = jSONObjectOptJSONObject18.optInt("anim_direction");
            int iOptInt8 = jSONObjectOptJSONObject18.optInt("replace_type");
            Intrinsics.checkNotNullExpressionValue(creativeRawData, "creativeRawData");
            Intrinsics.checkNotNullExpressionValue(templateUrl, "templateUrl");
            c18yk = new C18YK(iOptInt5, listLIZ, creativeRawData, templateUrl, c21342218XhLIZ3, c21342218XhLIZ4, iOptInt6, iOptInt7, iOptInt8);
        }
        this.o3 = c18yk;
        C21363818cL c21363818cL = this.p;
        if (c21363818cL != null && (c21368618d7 = c21363818cL.LJIIL) != null) {
            c21368618d7.LIZLLL = c18yk;
        }
        JSONObject jSONObjectOptJSONObject19 = jSONObject.optJSONObject("fallback_info");
        if (jSONObjectOptJSONObject19 == null) {
            c21342918Xo = null;
        } else {
            c21342918Xo = new C21342918Xo(C21342218Xh.LIZ(jSONObjectOptJSONObject19.optJSONObject("image_info")), jSONObjectOptJSONObject19.optLong("display_time_ms"));
        }
        this.V2 = c21342918Xo;
    }
}
