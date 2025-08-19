package com.bytedance.android.gamecp.business.download;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C07R4;
import X.C0H6Q;
import X.C0H6R;
import X.C0IQF;
import X.C0XNL;
import X.C11S5;
import X.C11S6;
import X.C11S9;
import X.C11TO;
import X.C11U6;
import X.C1478570oTE;
import X.C1627510sLS;
import X.C183P;
import X.C1921320zzL;
import X.C1921460zzZ;
import X.C19540711Qk;
import X.C19543711Ro;
import X.C19545211Sd;
import X.C19545711Si;
import X.C19552811Vb;
import X.C19600711fe;
import X.C19601211fj;
import X.C19601311fk;
import X.C19602211ft;
import X.C19602311fu;
import X.C19604111gC;
import X.C19610911hI;
import X.C19612611hZ;
import X.C19616311iA;
import X.C19616411iB;
import X.C19617711iO;
import X.C19697811vJ;
import X.C2532109pM;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC1162204Zt;
import X.InterfaceC19601411fl;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS110S0100000_23;
import Y.ADListenerS437S0200000_39;
import android.content.Context;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePlatformType;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.download.DownloadView;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.filter.GPViewFilter;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.whiteboxtest.GamecpWhiteBoxTester;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS960S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadView extends ConstraintLayout implements IGameDownloadListener {
    public static final TokenCert W = TokenCert.Companion.with("bpea-live_game_download_network");
    public String A;
    public String B;
    public final int C;
    public String D;
    public long E;
    public IGameDownloadListener F;
    public CompositeDisposable G;
    public final C19616311iA H;
    public final C0H6Q I;

    /* renamed from: J, reason: collision with root package name */
    public NetworkUtils.NetworkType f5389J;
    public final IGameCPService K;
    public final C19600711fe L;
    public final boolean M;
    public final boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f5390O;
    public boolean P;
    public int Q;
    public String R;
    public boolean S;
    public final boolean T;
    public boolean U;
    public long V;
    public C19545211Sd a;
    public Map<String, String> b;
    public TextView c;
    public View d;
    public ProgressBar e;
    public InterfaceC19601411fl f;
    public boolean g;
    public boolean h;
    public long i;
    public long j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5391m;
    public int n;
    public Drawable o;
    public int p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f5392t;
    public int u;
    public int v;
    public String w;
    public int x;
    public String y;
    public int z;

    public int getLayoutId() {
        return R.layout.__res_0x7f0d141e;
    }

    public String getTrackModuleName() {
        return "download";
    }

    public final int getCurrentProgress() {
        return this.Q;
    }

    public final String getCurrentProgressOpt() {
        return this.R;
    }

    public final C19616311iA getDataContext() {
        return this.H;
    }

    public final View getDownloadBg() {
        return this.d;
    }

    public final C19545211Sd getDownloadInfo() {
        return this.a;
    }

    public final ProgressBar getDownloadPb() {
        return this.e;
    }

    public final TextView getDownloadTv() {
        return this.c;
    }

    public final int getDownloadedText() {
        return this.f5392t;
    }

    public final int getDownloadingBg() {
        return this.l;
    }

    public final int getErrorText() {
        return this.v;
    }

    public final String getErrorTextFromServer() {
        return this.w;
    }

    public final int getInstalledText() {
        return this.u;
    }

    public final InterfaceC19601411fl getMCallback() {
        return this.f;
    }

    public final C19545211Sd getMDownloadInfo() {
        return this.a;
    }

    public final IGameDownloadListener getMListener() {
        return this.F;
    }

    public final int getPauseText() {
        return this.s;
    }

    public final String getProgressText() {
        return this.A;
    }

    public final int getReadyBg() {
        return this.f5391m;
    }

    public final int getReadyText() {
        return this.q;
    }

    public final int getReadyTextColor() {
        return this.r;
    }

    public final boolean getRequestDownloadInfoSuccess() {
        return this.U;
    }

    public final boolean getRequestTraceSuccess() {
        return this.P;
    }

    public final int getUnSupportBg() {
        return this.n;
    }

    public final Drawable getUnSupportBgFromServer() {
        return this.o;
    }

    public final int getUnSupportColor() {
        return this.p;
    }

    public final String getUnSupportText() {
        return this.B;
    }

    public final int getUpdateText() {
        return this.z;
    }

    public final int getViewToken() {
        return this.C;
    }

    public final int getWaitWifiText() {
        return this.x;
    }

    public final String getWaitWifiTextFromServer() {
        return this.y;
    }

    private final int getDetailPageCode() {
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null && c19545211Sd.LJIIIZ) {
            return 902;
        }
        return 305;
    }

    public final Integer getDownloadStatus() {
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null) {
            return Integer.valueOf(c19545211Sd.LJJZZIII);
        }
        return null;
    }

    public final boolean E1() {
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null) {
            if (c19545211Sd.LJJZZIII == 0 || c19545211Sd.LJJZZIII == 5 || c19545211Sd.LJJZZIII == 7) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        Observable.just("").delay(500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS923S0100000_39(this, 28), 0));
        if (this.M) {
            this.G.dispose();
            this.G = new CompositeDisposable();
            L1();
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void onCancel() {
        String str;
        this.Q = 0;
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onCancel();
        }
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJIIJ;
        } else {
            str = null;
        }
        if (AirCompressManager.LJJIIZ(str)) {
            return;
        }
        setText(C826900WPd.LJIIJ(this.q));
        View view = this.d;
        if (view != null) {
            view.setBackgroundResource(this.f5391m);
        }
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void onReady() {
        String str;
        this.Q = 0;
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJIIJ;
        } else {
            str = null;
        }
        if (AirCompressManager.LJJIIZ(str)) {
            onError(0);
            return;
        }
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onReady();
        }
        setText(C826900WPd.LJIIJ(this.q));
        View view = this.d;
        if (view != null) {
            view.setBackgroundResource(this.f5391m);
        }
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void onUpdate() {
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onUpdate();
        }
        setText(C826900WPd.LJIIJ(this.z));
        View view = this.d;
        if (view != null) {
            view.setBackgroundResource(this.f5391m);
        }
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
    }

    private final void L1() {
        Long l;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 73));
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null) {
            l = c19545211Sd.LJJJIL;
        } else {
            l = null;
        }
        if (C11U6.LJII(l)) {
            C0H6Q c0h6q = this.I;
            Context context = getContext();
            TokenCert tokenCert = W;
            c0h6q.getClass();
            c0h6q.LIZ = new WeakReference<>(context);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, c0h6q, intentFilter);
            c0h6q.LIZIZ = NetworkUtils.LIZIZ(context, tokenCert);
            this.I.LIZIZ(this.L);
            C0H6Q c0h6q2 = this.I;
            C19600711fe c19600711fe = this.L;
            ((HashMap) c0h6q2.LIZJ).put(new WeakReference(c19600711fe), tokenCert);
            return;
        }
        setText(this.B);
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(progressBar);
        }
        Drawable drawable = this.o;
        if (drawable != null) {
            ProgressBar progressBar2 = this.e;
            if (progressBar2 != null) {
                progressBar2.setBackground(drawable);
            }
        } else {
            View view = this.d;
            if (view != null) {
                view.setBackgroundResource(this.n);
            }
        }
        TextView textView = this.c;
        if (textView == null) {
            return;
        }
        textView.setTextColor(this.p);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002b A[PHI: r0
      0x002b: PHI (r0v8 java.lang.String) = (r0v2 java.lang.String), (r0v9 java.lang.String) binds: [B:19:0x0028, B:11:0x0014] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getClickId() {
        /*
            r7 = this;
            java.lang.String r6 = ""
            X.11Sd r3 = r7.a
            r1 = 0
            if (r3 == 0) goto Lc
            int r0 = r3.LJIIL
            if (r0 != 0) goto Lc
            r1 = 1
        Lc:
            java.lang.String r2 = "{}"
            if (r1 == 0) goto L17
            if (r3 == 0) goto L2c
            java.lang.String r0 = r3.LJLIIL
            if (r0 != 0) goto L2b
            goto L2c
        L17:
            java.lang.Class<X.11fu> r0 = X.C19602311fu.class
            X.0sLS r1 = X.C183P.LJFF(r0)
            boolean r0 = r1 instanceof X.C19602311fu
            if (r0 != 0) goto L22
            r1 = 0
        L22:
            X.11fu r1 = (X.C19602311fu) r1
            if (r1 == 0) goto L2c
            java.lang.String r0 = r1.y
            if (r0 != 0) goto L2b
            goto L2c
        L2b:
            r2 = r0
        L2c:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L44
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L44
            java.lang.String r0 = "clickid"
            java.lang.String r5 = r1.optString(r0, r6)     // Catch: java.lang.Throwable -> L44
            java.lang.String r0 = "optString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Throwable -> L44
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L42
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L42
            return r5
        L42:
            r4 = move-exception
            goto L46
        L44:
            r4 = move-exception
            r5 = r6
        L46:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.g.bu.do.dow12"
            java.lang.String r0 = "gclid"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadView.getClickId():java.lang.String");
    }

    public final void H1() {
        C19545211Sd c19545211Sd = this.a;
        if ((c19545211Sd != null && c19545211Sd.LJJZZIII == 6) || HostProxy.getHostService().getUserService().user().isLogin()) {
            I1();
            return;
        }
        this.G.add(HostProxy.getHostService().getUserService().user().LIZIZ(getContext(), new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS923S0100000_39(this, 29), 0), new AConsumerS110S0100000_23((Function1) new ALambdaS923S0100000_39(this, 30), 0)));
        GamePromoteTrack.LJIIZILJ(this.a, "not_login");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0047 A[PHI: r0
      0x0047: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v9 java.lang.String), (r0v11 java.lang.String) binds: [B:29:0x0042, B:19:0x002a, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getAnchorId() {
        /*
            r4 = this;
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L45
            int r0 = r0.LJIIL
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        La:
            java.lang.String r2 = ""
            if (r3 == 0) goto L3c
            int r0 = r3.intValue()
            if (r0 != 0) goto L1d
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJII
            if (r0 != 0) goto L47
        L1c:
            return r2
        L1d:
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L2d
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJII
            if (r0 != 0) goto L47
            return r2
        L2d:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 == r0) goto L1c
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L3c
            return r2
        L3c:
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJII
            if (r0 != 0) goto L47
            return r2
        L45:
            r3 = 0
            goto La
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadView.getAnchorId():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x004f A[PHI: r0
      0x004f: PHI (r0v3 java.lang.String) = (r0v2 java.lang.String), (r0v9 java.lang.String), (r0v11 java.lang.String), (r0v13 java.lang.String) binds: [B:33:0x004a, B:28:0x0041, B:19:0x002a, B:12:0x001a] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getItemId() {
        /*
            r4 = this;
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L4d
            int r0 = r0.LJIIL
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        La:
            java.lang.String r2 = ""
            if (r3 == 0) goto L44
            int r0 = r3.intValue()
            if (r0 != 0) goto L1d
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJIIIIZZ
            if (r0 != 0) goto L4f
        L1c:
            return r2
        L1d:
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L2d
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJIIZILJ
            if (r0 != 0) goto L4f
            return r2
        L2d:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 == r0) goto L1c
            int r1 = r3.intValue()
            r0 = 3
            if (r1 != r0) goto L44
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJJJ
            if (r0 != 0) goto L4f
            return r2
        L44:
            X.11Sd r0 = r4.a
            if (r0 == 0) goto L1c
            java.lang.String r0 = r0.LJIIIIZZ
            if (r0 != 0) goto L4f
            return r2
        L4d:
            r3 = 0
            goto La
        L4f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadView.getItemId():java.lang.String");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.G.isDisposed()) {
            this.G.dispose();
        }
        C0H6Q c0h6q = this.I;
        WeakReference<Context> weakReference = c0h6q.LIZ;
        if (weakReference != null && weakReference.get() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c0h6q.LIZ.get(), c0h6q);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.liv626", "unbi", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.I.LIZIZ(this.L);
        Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
        C19601211fj.LIZ().getClass();
    }

    public final void P1() {
        String str;
        String str2;
        String str3;
        String str4;
        if (this.g) {
            return;
        }
        this.g = true;
        setViewTrackInfo(this.a);
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJJJIZL;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        Pair[] pairArr = new Pair[4];
        C19545211Sd c19545211Sd2 = this.a;
        String str5 = "";
        if (c19545211Sd2 == null || (str3 = c19545211Sd2.LJIIJ) == null) {
            str3 = "";
        }
        pairArr[0] = TuplesKt.to("current_game_id", str3);
        C19545211Sd c19545211Sd3 = this.a;
        if (c19545211Sd3 != null && (str4 = c19545211Sd3.LJJJJZI) != null) {
            str5 = str4;
        }
        pairArr[1] = TuplesKt.to("current_game_name", str5);
        pairArr[2] = TuplesKt.to("is_book_trans", str2);
        pairArr[3] = TuplesKt.to("current_game_type", GamePlatformType.MOBILE_GAME.toTrackString());
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        GamePromoteTrack.LIZIZ(mapMutableMapOf);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LJIIZILJ(this, getTrackModuleName(), mapMutableMapOf, new TrackRegisterStrategy() { // from class: X.11TK
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getShowExtraAttrs() {
                return this.LIZ.getShowExtraAttrsMap();
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                Long l;
                C19545211Sd mDownloadInfo = this.LIZ.getMDownloadInfo();
                if (mDownloadInfo != null) {
                    l = mDownloadInfo.LJJJIL;
                } else {
                    l = null;
                }
                if (!C11U6.LJII(l)) {
                    return 3;
                }
                return 7;
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final C11H5 getGPTrackShowConfig() {
                String str6;
                C19545211Sd mDownloadInfo;
                C19545211Sd mDownloadInfo2 = this.LIZ.getMDownloadInfo();
                if (mDownloadInfo2 != null) {
                    str6 = mDownloadInfo2.LJFF;
                } else {
                    str6 = null;
                }
                if (!Intrinsics.areEqual(str6, "promote_detail") || (mDownloadInfo = this.LIZ.getMDownloadInfo()) == null || mDownloadInfo.LJIIIZ) {
                    return null;
                }
                return new C11H5(true, 2);
            }

            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final Map<String, String> getDurationTempExtraAttrs() {
                String str6;
                String str7;
                String str8;
                Pair[] pairArr2 = new Pair[6];
                pairArr2[0] = TuplesKt.to("status", GamePromoteTrack.LJ(this.LIZ.getMDownloadInfo()));
                C19545211Sd mDownloadInfo = this.LIZ.getMDownloadInfo();
                if (mDownloadInfo != null) {
                    str6 = mDownloadInfo.LJLJJL;
                } else {
                    str6 = null;
                }
                pairArr2[1] = TuplesKt.to("button_type", String.valueOf(str6));
                C19545211Sd mDownloadInfo2 = this.LIZ.getMDownloadInfo();
                String str9 = "";
                if (mDownloadInfo2 == null || (str7 = mDownloadInfo2.LJIIJ) == null) {
                    str7 = "";
                }
                pairArr2[2] = TuplesKt.to("current_game_id", str7);
                C19545211Sd mDownloadInfo3 = this.LIZ.getMDownloadInfo();
                if (mDownloadInfo3 != null && (str8 = mDownloadInfo3.LJJJJZI) != null) {
                    str9 = str8;
                }
                pairArr2[3] = TuplesKt.to("current_game_name", str9);
                pairArr2[4] = TuplesKt.to("has_update_download_status", String.valueOf(this.LIZ.S));
                pairArr2[5] = TuplesKt.to("current_game_type", GamePlatformType.MOBILE_GAME.toTrackString());
                return MapsKt__MapsKt.mapOf(pairArr2);
            }

            /* JADX WARN: Removed duplicated region for block: B:125:0x02e7  */
            /* JADX WARN: Removed duplicated region for block: B:127:0x02ee  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:94:0x022b  */
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.String> getClickTempExtraAttrs() {
                /*
                    Method dump skipped, instructions count: 803
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C11TK.getClickTempExtraAttrs():java.util.Map");
            }
        }, true, 32);
        new C19697811vJ(0L, false, 0.0f, false, null, 63).LIZIZ(this, new ALambdaS960S0100000_23(this, 0));
    }

    public final void Z1() {
        Long l;
        String str;
        String str2;
        String str3;
        if (E1() && C19545711Si.LIZ.getValue().LIZ()) {
            this.h = true;
            this.j = System.currentTimeMillis();
            this.i = System.currentTimeMillis();
        }
        if (this.T) {
            P1();
        }
        C19545211Sd c19545211Sd = this.a;
        Integer numValueOf = null;
        if (c19545211Sd != null) {
            l = c19545211Sd.LJJJIL;
        } else {
            l = null;
        }
        if (!C11U6.LJII(l)) {
            C19545211Sd c19545211Sd2 = this.a;
            if (c19545211Sd2 != null && (str3 = c19545211Sd2.LJJIJIL) != null && (true ^ StringsKt__StringsKt.isBlank(str3))) {
                ToastUtil.LIZIZ(str3, 0);
            }
            GameCPLogger.LIZJ("DownloadView", "unsupport android platform");
            GamePromoteTrack.LJIIZILJ(this.a, "unsupport_android");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        C19545211Sd c19545211Sd3 = this.a;
        String str4 = "";
        if (c19545211Sd3 == null || (str = c19545211Sd3.LJJJJZI) == null) {
            str = "";
        }
        jSONObject.put("game_name", str);
        C19545211Sd c19545211Sd4 = this.a;
        if (c19545211Sd4 != null && (str2 = c19545211Sd4.LJIIJ) != null) {
            str4 = str2;
        }
        jSONObject.put("game_id", str4);
        jSONObject.put("is_jump_detail", "0");
        C19545211Sd c19545211Sd5 = this.a;
        if (c19545211Sd5 != null) {
            numValueOf = Integer.valueOf(c19545211Sd5.LJJZZIII);
        }
        jSONObject.put("download_status", String.valueOf(numValueOf));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        GameCPLogger.LIZJ("explain_card_game_button_click", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        HostProxy.getHostService().getHostDownloadService().LLILLIZIL();
        H1();
    }

    public Map<String, String> getShowExtraAttrsMap() {
        String str;
        String str2;
        String str3;
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("status", GamePromoteTrack.LJ(this.a));
        C19545211Sd c19545211Sd = this.a;
        C1627510sLS c1627510sLS = null;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJLJJL;
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("button_type", String.valueOf(str));
        C19545211Sd c19545211Sd2 = this.a;
        String str4 = "";
        if (c19545211Sd2 == null || (str2 = c19545211Sd2.LJIIJ) == null) {
            str2 = "";
        }
        pairArr[2] = TuplesKt.to("current_game_id", str2);
        C19545211Sd c19545211Sd3 = this.a;
        if (c19545211Sd3 == null || (str3 = c19545211Sd3.LJJJJZI) == null) {
            str3 = "";
        }
        pairArr[3] = TuplesKt.to("current_game_name", str3);
        pairArr[4] = TuplesKt.to("current_game_type", GamePlatformType.MOBILE_GAME.toTrackString());
        pairArr[5] = TuplesKt.to("has_update_download_status", String.valueOf(this.S));
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19616411iB.class);
        if (c1627510sLSLJFF instanceof C19616411iB) {
            c1627510sLS = c1627510sLSLJFF;
        }
        pairArr[6] = TuplesKt.to("game_status", C19602211ft.LIZ((C19616411iB) c1627510sLS));
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Map<String, String> map = this.b;
        if (map != null) {
            if (map.containsKey("test_id")) {
                String str5 = map.get("test_id");
                if (str5 == null) {
                    str5 = "";
                }
                mapMutableMapOf.put("test_id", str5);
            }
            if (map.containsKey("test_type")) {
                String str6 = map.get("test_type");
                if (str6 == null) {
                    str6 = "";
                }
                mapMutableMapOf.put("test_type", str6);
            }
            if (map.containsKey("is_get_qualification")) {
                String str7 = map.get("is_get_qualification");
                if (str7 != null) {
                    str4 = str7;
                }
                mapMutableMapOf.put("is_get_qualification", str4);
            }
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Map<String, String> mapLJI = C19543711Ro.LJI(context, this.a);
        if (mapLJI == null) {
            return mapMutableMapOf;
        }
        mapLJI.putAll(mapMutableMapOf);
        return mapLJI;
    }

    public final void Q1() {
        boolean z;
        String str;
        long j;
        Disposable disposableSubscribe;
        double d;
        String str2;
        String str3;
        String str4;
        String str5;
        String ownerUserId;
        String idStr;
        String str6;
        String str7;
        InterfaceC19601411fl interfaceC19601411fl;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        int i;
        IGameCPService iGameCPService;
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null && !c19545211Sd.LJIIIZ && (iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class)) != null) {
            iGameCPService.l(c19545211Sd.LJIIJ);
        }
        C19545211Sd c19545211Sd2 = this.a;
        if (c19545211Sd2 != null && c19545211Sd2.LJIIIZ) {
            z = true;
        } else {
            z = false;
        }
        Double dValueOf = null;
        Long roomId = null;
        if (z) {
            if (c19545211Sd2 != null) {
                str8 = c19545211Sd2.LJJJJZI;
                str9 = c19545211Sd2.LJIIJ;
            } else {
                str8 = null;
                str9 = null;
            }
            Map<String, String> map = this.b;
            if (map != null) {
                str10 = map.get("prorate_max");
            } else {
                str10 = null;
            }
            Map<String, String> map2 = this.b;
            if (map2 != null) {
                str11 = map2.get("prorate_min");
            } else {
                str11 = null;
            }
            Map<String, String> map3 = this.b;
            if (map3 != null) {
                str12 = map3.get("game_rating");
            } else {
                str12 = null;
            }
            C19545211Sd c19545211Sd3 = this.a;
            if (c19545211Sd3 != null) {
                i = c19545211Sd3.LJJZZIII;
            } else {
                i = 0;
            }
            GamePromoteTrack.LIZ(i, str8, str9, str10, str11, str12);
        } else {
            Lazy lazy = LiveBroadcastBaseClient.LIZ;
            GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
            C19545211Sd c19545211Sd4 = this.a;
            if (c19545211Sd4 != null) {
                str = c19545211Sd4.LJIIJ;
            } else {
                str = null;
            }
            long j2 = 0;
            if (c19545211Sd4 != null) {
                j = c19545211Sd4.LJJZZIII;
            } else {
                j = 0;
            }
            Long lValueOf = Long.valueOf(j);
            C19545211Sd c19545211Sd5 = this.a;
            if (c19545211Sd5 != null) {
                j2 = c19545211Sd5.LJIIL;
            }
            Observable<AbstractC19782212Lh<C2532109pM>> observableObserveOn = gamePromoteApi.checkSharkResult("download_begin_shark", str, lValueOf, Long.valueOf(j2)).observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS923S0100000_39(this, 31), 0), new AConsumerS110S0100000_23((Function1) new ALambdaS923S0100000_39(this, 32), 0))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe, this.G);
            }
        }
        C19545211Sd c19545211Sd6 = this.a;
        if (c19545211Sd6 != null && ((c19545211Sd6.LJJZZIII == 0 || c19545211Sd6.LJJZZIII == 7) && (interfaceC19601411fl = this.f) != null)) {
            InterfaceC19601411fl.LIZ.getClass();
            interfaceC19601411fl.onChange(0);
        }
        if (E1()) {
            C19601311fk c19601311fk = C19601311fk.LIZ;
            float fLIZLLL = c19601311fk.getValue().LIZLLL();
            C19545211Sd c19545211Sd7 = this.a;
            if (c19545211Sd7 != null) {
                d = c19545211Sd7.LJJLIIIJ;
            } else {
                d = 0.0d;
            }
            if (d <= fLIZLLL) {
                if (c19545211Sd7 != null) {
                    c19545211Sd7.LJJZZI = false;
                }
                D1(getContext(), this.a, true);
                C19545211Sd c19545211Sd8 = this.a;
                if (c19545211Sd8 != null) {
                    C11TO.LIZ.getClass();
                    C11TO.LIZ(c19545211Sd8);
                }
                C19545211Sd c19545211Sd9 = this.a;
                if (c19545211Sd9 != null && c19545211Sd9.LJIIL == 0 && Intrinsics.areEqual(c19545211Sd9.LJFF, "promote_detail")) {
                    Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                    JSONObject jSONObject = new JSONObject();
                    if (roomLIZJ != null) {
                        ownerUserId = roomLIZJ.getOwnerUserId();
                    } else {
                        ownerUserId = null;
                    }
                    jSONObject.putOpt("anchor_id", ownerUserId);
                    if (roomLIZJ != null) {
                        idStr = roomLIZJ.getIdStr();
                    } else {
                        idStr = null;
                    }
                    jSONObject.putOpt("room_id", idStr);
                    C19545211Sd c19545211Sd10 = this.a;
                    if (c19545211Sd10 != null) {
                        str6 = c19545211Sd10.LJJJJZI;
                    } else {
                        str6 = null;
                    }
                    jSONObject.putOpt("game_name", str6);
                    C19545211Sd c19545211Sd11 = this.a;
                    if (c19545211Sd11 != null) {
                        str7 = c19545211Sd11.LJIIJ;
                    } else {
                        str7 = null;
                    }
                    jSONObject.putOpt("game_id", str7);
                    if (roomLIZJ != null) {
                        roomId = roomLIZJ.getRoomId();
                    }
                    C19552811Vb.LJFF("otherclick", "landing_page_new", roomId, jSONObject, true);
                }
                if (NetworkUtils.LIZLLL(getContext(), W)) {
                    ToastUtil.LIZIZ(c19601311fk.getValue().LJ(), 0);
                    return;
                }
                return;
            }
            if (NetworkUtils.LIZLLL(getContext(), W)) {
                JSONObject jSONObject2 = new JSONObject();
                C19545211Sd c19545211Sd12 = this.a;
                if (c19545211Sd12 != null) {
                    str2 = c19545211Sd12.LJJJJZI;
                } else {
                    str2 = null;
                }
                jSONObject2.put("game_name", str2);
                C19545211Sd c19545211Sd13 = this.a;
                if (c19545211Sd13 != null) {
                    str3 = c19545211Sd13.LJIIJ;
                } else {
                    str3 = null;
                }
                jSONObject2.put("game_id", str3);
                C19545211Sd c19545211Sd14 = this.a;
                if (c19545211Sd14 != null) {
                    str4 = c19545211Sd14.LJJJLL;
                } else {
                    str4 = null;
                }
                jSONObject2.put("url", str4);
                C19545211Sd c19545211Sd15 = this.a;
                if (c19545211Sd15 != null) {
                    str5 = c19545211Sd15.LJJLIIIJLLLLLLLZ;
                } else {
                    str5 = null;
                }
                jSONObject2.put("task_group", str5);
                C19610911hI.LIZIZ(1020, jSONObject2);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FlowTipsDialog flowTipsDialog = new FlowTipsDialog(context, new C07R4() { // from class: X.11TT
                    @Override // X.C07R4
                    public final void LIZ() throws JSONException {
                        this.LIZ.getClass();
                        C19545211Sd mDownloadInfo = this.LIZ.getMDownloadInfo();
                        if (mDownloadInfo != null) {
                            mDownloadInfo.LJJZZI = true;
                        }
                        DownloadView downloadView = this.LIZ;
                        downloadView.D1(downloadView.getContext(), this.LIZ.getMDownloadInfo(), true);
                        this.LIZ.X1(0);
                    }

                    @Override // X.C07R4
                    public final void onContinue() throws JSONException {
                        this.LIZ.getClass();
                        C19545211Sd mDownloadInfo = this.LIZ.getMDownloadInfo();
                        if (mDownloadInfo != null) {
                            mDownloadInfo.LJJZZI = false;
                        }
                        DownloadView downloadView = this.LIZ;
                        downloadView.D1(downloadView.getContext(), this.LIZ.getMDownloadInfo(), true);
                        this.LIZ.X1(1);
                    }
                });
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(flowTipsDialog, new ADListenerS437S0200000_39(flowTipsDialog, this, 0));
                String strLIZJ = c19601311fk.getValue().LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                Object[] objArr = new Object[1];
                C19545211Sd c19545211Sd16 = this.a;
                if (c19545211Sd16 != null) {
                    dValueOf = Double.valueOf(c19545211Sd16.LJJLIIIJ);
                }
                objArr[0] = dValueOf;
                String str13 = String.format(strLIZJ, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str13, "format(...)");
                String strLIZ = c19601311fk.getValue().LIZ();
                String strLIZIZ = c19601311fk.getValue().LIZIZ();
                flowTipsDialog.setContent(str13);
                flowTipsDialog.setBtn1Text(strLIZ);
                flowTipsDialog.setBtn2Text(strLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(flowTipsDialog);
                GamePromoteTrack.LJIIZILJ(this.a, "mobile_data_warning_dialog");
                return;
            }
        }
        D1(getContext(), this.a, true);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(33:344|(1:348)|349|(30:351|(0)|354|(1:356)(1:380)|357|(1:359)(1:379)|360|(3:364|(1:366)(2:376|(1:378))|367)(0)|368|(1:370)(1:375)|371|(1:373)|374|427|382|(1:386)|387|(1:389)(1:403)|390|(1:392)(1:402)|393|(1:395)(1:401)|396|(1:398)(1:400)|399|406|(1:408)(1:424)|(1:410)(1:423)|411|(2:413|(1:435)(2:421|422))(1:431))(1:381)|353|354|(0)(0)|357|(0)(0)|360|(4:362|364|(0)(0)|367)(0)|368|(0)(0)|371|(0)|374|427|382|(2:384|386)|387|(0)(0)|390|(0)(0)|393|(0)(0)|396|(0)(0)|399|406|(0)(0)|(0)(0)|411|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:404:0x05f9, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:405:0x05fa, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, "c.b.a.g.bu.gam57", "gadtra19ex", "org/json/JSONException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x044e  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x04a4  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04b2  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x04f8  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0557  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0570  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x058e A[PHI: r10
      0x058e: PHI (r10v4 java.lang.String) = (r10v1 java.lang.String), (r10v5 java.lang.String) binds: [B:365:0x056e, B:363:0x056b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x05c0 A[Catch: JSONException -> 0x05f9, TryCatch #1 {JSONException -> 0x05f9, blocks: (B:382:0x05a3, B:384:0x05b4, B:387:0x05b9, B:389:0x05c0, B:390:0x05c2, B:392:0x05cd, B:393:0x05cf, B:395:0x05da, B:396:0x05dc, B:398:0x05e7, B:399:0x05e9), top: B:427:0x05a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x05cd A[Catch: JSONException -> 0x05f9, TryCatch #1 {JSONException -> 0x05f9, blocks: (B:382:0x05a3, B:384:0x05b4, B:387:0x05b9, B:389:0x05c0, B:390:0x05c2, B:392:0x05cd, B:393:0x05cf, B:395:0x05da, B:396:0x05dc, B:398:0x05e7, B:399:0x05e9), top: B:427:0x05a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x05da A[Catch: JSONException -> 0x05f9, TryCatch #1 {JSONException -> 0x05f9, blocks: (B:382:0x05a3, B:384:0x05b4, B:387:0x05b9, B:389:0x05c0, B:390:0x05c2, B:392:0x05cd, B:393:0x05cf, B:395:0x05da, B:396:0x05dc, B:398:0x05e7, B:399:0x05e9), top: B:427:0x05a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x05e7 A[Catch: JSONException -> 0x05f9, TryCatch #1 {JSONException -> 0x05f9, blocks: (B:382:0x05a3, B:384:0x05b4, B:387:0x05b9, B:389:0x05c0, B:390:0x05c2, B:392:0x05cd, B:393:0x05cf, B:395:0x05da, B:396:0x05dc, B:398:0x05e7, B:399:0x05e9), top: B:427:0x05a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x05f3  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x05f5  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x0687  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:431:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5 A[PHI: r1
      0x00a5: PHI (r1v15 java.lang.String) = (r1v1 java.lang.String), (r1v16 java.lang.String) binds: [B:323:0x04e6, B:51:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I1() {
        /*
            Method dump skipped, instructions count: 1694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadView.I1():void");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void LJIJJ(int i) {
        this.S = true;
    }

    public final void setCurrentProgress(int i) {
        this.Q = i;
    }

    public final void setDownloadBg(View view) {
        this.d = view;
    }

    public final void setDownloadPb(ProgressBar progressBar) {
        this.e = progressBar;
    }

    public final void setDownloadTv(TextView textView) {
        this.c = textView;
    }

    public final void setDownloadedText(int i) {
        this.f5392t = i;
    }

    public final void setDownloadingBg(int i) {
        this.l = i;
    }

    public final void setErrorText(int i) {
        this.v = i;
    }

    public final void setExtraGameInfo(Map<String, String> map) {
        this.b = map;
    }

    public final void setInstalledText(int i) {
        this.u = i;
    }

    public final void setMCallback(InterfaceC19601411fl interfaceC19601411fl) {
        this.f = interfaceC19601411fl;
    }

    public final void setMDownloadInfo(C19545211Sd c19545211Sd) {
        this.a = c19545211Sd;
    }

    public final void setMListener(IGameDownloadListener iGameDownloadListener) {
        this.F = iGameDownloadListener;
    }

    public final void setPauseText(int i) {
        this.s = i;
    }

    public final void setReadyBg(int i) {
        this.f5391m = i;
    }

    public final void setReadyText(int i) {
        this.q = i;
    }

    public final void setReadyTextColor(int i) {
        this.r = i;
    }

    public final void setRequestDownloadInfoSuccess(boolean z) {
        this.U = z;
    }

    public final void setRequestTraceSuccess(boolean z) {
        this.P = z;
    }

    public final void setRequesting(boolean z) {
        this.f5390O = z;
    }

    public final void setUnSupportBg(int i) {
        this.n = i;
    }

    public final void setUnSupportBgFromServer(Drawable drawable) {
        this.o = drawable;
    }

    public final void setUnSupportColor(int i) {
        this.p = i;
    }

    public final void setUnSupportText(String str) {
        this.B = str;
    }

    public final void setUpdateText(int i) {
        this.z = i;
    }

    public final void setWaitWifiText(int i) {
        this.x = i;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LLJJ(int i) {
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void R(int i) {
    }

    public final void setCurrentProgressOpt(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.R = str;
    }

    public final void setDownloadStartFinishCallback(InterfaceC19601411fl callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.f = callback;
    }

    public final void setErrorTextFromServer(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.w = str;
    }

    public final void setOnDownloadStateChangeListener(IGameDownloadListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.F = listener;
    }

    public final void setProgressText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.A = str;
    }

    public final void setWaitWifiTextFromServer(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.y = str;
    }

    public static boolean T1(String str) {
        if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "null")) {
            return true;
        }
        return false;
    }

    private final void setViewTrackInfo(C19545211Sd c19545211Sd) {
        GPViewFilter gPViewFilter;
        try {
            HashMap<String, String> map = new HashMap<>();
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            C0IQF c0iqfLJII = GamecpTracker.LJII(this, GPViewTrackData.class);
            if ((c0iqfLJII instanceof GPViewFilter) && (gPViewFilter = (GPViewFilter) c0iqfLJII) != null) {
                gPViewFilter.LIZIZ(this, map, MapsKt__MapsKt.emptyMap(), false, "");
            }
            if (c19545211Sd != null) {
                c19545211Sd.LIZIZ = map;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.dow12", "sevtrai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void LJJI(final String str) {
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        String str2 = null;
        if (AirCompressManager.LJJIIJ(null, str)) {
            if (this.Q == 0) {
                LJJLIIIJJI(new ProgressData(99, "0Kb/s", 0, "0Kb/s", 99, 0L, 0L, 0.0f, "", "0", false));
            }
            C19545211Sd c19545211Sd = this.a;
            if (c19545211Sd != null) {
                str2 = c19545211Sd.LJIIJ;
            }
            AirCompressManager.LJJIJIIJIL(str2, new IAirCompressListener() { // from class: X.11fi
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZIZ(double d) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void onAirCompressFailed() {
                    this.LIZ.setCurrentProgress(0);
                    this.LIZ.onError(0);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZ(int i) {
                    this.LIZ.a2(str);
                }
            });
            return;
        }
        a2(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void LJJLIIIIJ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJLIIIIJ(progressData);
        }
        setText(C826900WPd.LJIIJ(this.s));
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        int iLJI = C11U6.LJI(progressData);
        if (iLJI >= this.Q) {
            ProgressBar progressBar2 = this.e;
            if (progressBar2 != null) {
                progressBar2.setProgress(iLJI);
            }
            this.Q = iLJI;
        }
        View view = this.d;
        if (view != null) {
            view.setBackgroundResource(this.l);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow12", "com_bytedance_android_gamecp_business_download_DownloadView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void X1(int i) throws JSONException {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject = new JSONObject();
        C19545211Sd c19545211Sd = this.a;
        String str4 = null;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJJJZI;
        } else {
            str = null;
        }
        jSONObject.put("game_name", str);
        C19545211Sd c19545211Sd2 = this.a;
        if (c19545211Sd2 != null) {
            str2 = c19545211Sd2.LJIIJ;
        } else {
            str2 = null;
        }
        jSONObject.put("game_id", str2);
        C19545211Sd c19545211Sd3 = this.a;
        if (c19545211Sd3 != null) {
            str3 = c19545211Sd3.LJJJLL;
        } else {
            str3 = null;
        }
        jSONObject.put("url", str3);
        C19545211Sd c19545211Sd4 = this.a;
        if (c19545211Sd4 != null) {
            str4 = c19545211Sd4.LJJLIIIJLLLLLLLZ;
        }
        jSONObject.put("task_group", str4);
        jSONObject.put("continue_download", i);
        C19610911hI.LIZIZ(1021, jSONObject);
    }

    public final void a2(String str) {
        String str2;
        Set<String> set;
        Set<String> set2;
        setText(C826900WPd.LJIIJ(this.f5392t));
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        View view = this.d;
        if (view != null) {
            view.setBackgroundResource(this.f5391m);
        }
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null && (str2 = c19545211Sd.LJIIJ) != null && str2.length() > 0) {
            C19616311iA c19616311iA = this.H;
            if (c19616311iA != null && (set2 = c19616311iA.b) != null && set2.contains(str2)) {
                this.H.b.remove(str2);
            }
            C19616311iA c19616311iA2 = this.H;
            if (c19616311iA2 != null && (set = c19616311iA2.c) != null && !set.contains(str2)) {
                this.H.c.add(str2);
            }
        }
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJI(str);
        }
        InterfaceC19601411fl interfaceC19601411fl = this.f;
        if (interfaceC19601411fl != null) {
            InterfaceC19601411fl.LIZ.getClass();
            interfaceC19601411fl.onChange(1);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void onError(int i) {
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onError(i);
        }
        if (i != 1013 && i != 1049) {
            if (T1(this.w)) {
                setText(this.w);
            } else {
                setText(C826900WPd.LJIIJ(this.v));
            }
            ProgressBar progressBar = this.e;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
            View view = this.d;
            if (view != null) {
                view.setBackgroundResource(this.f5391m);
                return;
            }
            return;
        }
        if (T1(this.y)) {
            setText(this.y);
        } else {
            setText(C826900WPd.LJIIJ(this.x));
        }
        ProgressBar progressBar2 = this.e;
        if (progressBar2 != null) {
            progressBar2.setVisibility(0);
        }
        View view2 = this.d;
        if (view2 == null) {
            return;
        }
        view2.setBackgroundResource(this.l);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void onInstalled(InstalledFinishData installedFinishData) {
        String str;
        C19616311iA c19616311iA;
        Set<String> set;
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.onInstalled(installedFinishData);
        }
        setText(C826900WPd.LJIIJ(this.u));
        ProgressBar progressBar = this.e;
        if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        View view = this.d;
        if (view != null) {
            view.setBackgroundResource(this.f5391m);
        }
        C19545211Sd c19545211Sd = this.a;
        String str2 = null;
        if (c19545211Sd != null && (str = c19545211Sd.LJIIJ) != null && str.length() > 0 && (c19616311iA = this.H) != null && (set = c19616311iA.d) != null) {
            set.add(str);
        }
        C1478570oTE.LIZ().LIZIZ(new Object() { // from class: X.11fo
        });
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        C19545211Sd c19545211Sd2 = this.a;
        if (c19545211Sd2 != null) {
            str2 = c19545211Sd2.LJIIJ;
        }
        AirCompressManager.LJJJIL(str2);
    }

    public final void setDownloadInfo(C19545211Sd c19545211Sd) {
        String str;
        int i;
        C19545211Sd c19545211Sd2 = this.a;
        if (c19545211Sd2 != null) {
            String str2 = c19545211Sd2.LJIIJ;
            if (c19545211Sd != null) {
                str = c19545211Sd.LJIIJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str2, str) && c19545211Sd != null) {
                C19545211Sd c19545211Sd3 = this.a;
                if (c19545211Sd3 != null) {
                    i = c19545211Sd3.LJJZZIII;
                } else {
                    i = 0;
                }
                c19545211Sd.LJJZZIII = i;
            }
        }
        this.a = c19545211Sd;
        Lazy<GamecpWhiteBoxTester> lazy = GamecpWhiteBoxTester.LIZIZ;
        C19601211fj.LIZ().getClass();
        DownloadViewWhiteTestCase.LIZ.getValue().getClass();
        C19601211fj.LIZ().getClass();
        C19601211fj.LIZ().getClass();
        C19601211fj.LIZ().getClass();
        L1();
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public void LJJLIIIJJI(ProgressData progressData) {
        String str;
        C19616311iA c19616311iA;
        Set<String> set;
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        NetworkUtils.NetworkType networkTypeLIZIZ = NetworkUtils.LIZIZ(getContext(), W);
        Intrinsics.checkNotNullExpressionValue(networkTypeLIZIZ, "getNetworkType(...)");
        this.f5389J = networkTypeLIZIZ;
        IGameDownloadListener iGameDownloadListener = this.F;
        if (iGameDownloadListener != null) {
            iGameDownloadListener.LJJLIIIJJI(progressData);
        }
        C19545211Sd c19545211Sd = this.a;
        if (c19545211Sd != null && (str = c19545211Sd.LJIIJ) != null && str.length() > 0 && (c19616311iA = this.H) != null && (set = c19616311iA.b) != null && !set.contains(str)) {
            this.H.b.add(str);
        }
        int iLJI = C11U6.LJI(progressData);
        if (iLJI >= this.Q) {
            String str2 = String.format(this.A, Arrays.copyOf(new Object[]{Integer.valueOf(iLJI)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            setText(str2);
            ProgressBar progressBar = this.e;
            if (progressBar != null) {
                progressBar.setProgress(iLJI);
            }
            this.Q = iLJI;
        }
        ProgressBar progressBar2 = this.e;
        if (progressBar2 != null) {
            progressBar2.setVisibility(0);
        }
        View view = this.d;
        if (view != null) {
            view.setBackgroundResource(this.l);
        }
        if (!this.k) {
            V1(1060, "action -> onProgress");
            V1(1050, "total time");
            this.k = true;
            this.h = false;
        }
    }

    public final void setText(String str) {
        String str2;
        C19545211Sd c19545211Sd;
        String strRelease;
        if (Intrinsics.areEqual(str, C826900WPd.LJIIJ(this.q))) {
            Map<String, String> map = this.b;
            if (map != null) {
                str2 = map.get("show_package_size");
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str2, "true") && (c19545211Sd = this.a) != null) {
                double d = c19545211Sd.LJJLIIIJ;
                if (d > 0.0d) {
                    TextView textView = this.c;
                    if (textView != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append(" | ");
                        DecimalFormat decimalFormat = new DecimalFormat("0.00");
                        if (d > 1024.0d) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(decimalFormat.format(d / 1024.0f));
                            sb2.append("GB");
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(decimalFormat.format(d));
                            sb3.append("MB");
                            strRelease = StringBuilderCache.release(sb3);
                        }
                        sb.append(strRelease);
                        textView.setText(StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
            }
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            textView2.setText(str);
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append(", 按钮");
            textView3.setContentDescription(StringBuilderCache.release(sb4));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DownloadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void e2(int i, Long l) {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject = new JSONObject();
        C19545211Sd c19545211Sd = this.a;
        String str4 = null;
        if (c19545211Sd != null) {
            str = c19545211Sd.LJJJJZI;
        } else {
            str = null;
        }
        jSONObject.put("game_name", str);
        C19545211Sd c19545211Sd2 = this.a;
        if (c19545211Sd2 != null) {
            str2 = c19545211Sd2.LJIIJ;
        } else {
            str2 = null;
        }
        jSONObject.put("game_id", str2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("old_url", this.D);
        if (i == 1033 || i == 1034) {
            C19545211Sd c19545211Sd3 = this.a;
            if (c19545211Sd3 != null) {
                str3 = c19545211Sd3.LJJIII;
            } else {
                str3 = null;
            }
            jSONObject2.put("trace_id", str3);
            C19545211Sd c19545211Sd4 = this.a;
            if (c19545211Sd4 != null) {
                str4 = c19545211Sd4.LJJJLL;
            }
            jSONObject2.put("new_url", str4);
            jSONObject2.put("duration", l);
        }
        C19610911hI.LIZJ(i, jSONObject, jSONObject2);
    }

    public final void V1(int i, String str) {
        String str2;
        Object objValueOf;
        String str3;
        if (!this.h) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.i;
        this.i = System.currentTimeMillis();
        if (i == 1050) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.j;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            C19545211Sd c19545211Sd = this.a;
            String str4 = "";
            if (c19545211Sd == null || (str2 = c19545211Sd.LJJJJZI) == null) {
                str2 = "";
            }
            jSONObject.put("game_name", str2);
            C19545211Sd c19545211Sd2 = this.a;
            if (c19545211Sd2 != null && (str3 = c19545211Sd2.LJIIJ) != null) {
                str4 = str3;
            }
            jSONObject.put("game_id", str4);
            C19545211Sd c19545211Sd3 = this.a;
            if (c19545211Sd3 != null) {
                objValueOf = Double.valueOf(c19545211Sd3.LJJLIIIJ);
            } else {
                objValueOf = 0;
            }
            jSONObject.put("pkg_size", objValueOf);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("load_duration", jCurrentTimeMillis);
            C19610911hI.LIZ(i, jSONObject, jSONObject2, null, LiveTracingMonitor.EventType.BUSSINESS_API_CALL);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.dow12", "modowstti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(": status=");
        sb.append(i);
        sb.append(", ");
        sb.append(jCurrentTimeMillis);
        sb.append("ms");
        GameCPLogger.LIZJ("download_start_spend_time", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d2(java.lang.Long r35, java.lang.String r36) {
        /*
            Method dump skipped, instructions count: 422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadView.d2(java.lang.Long, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v26, types: [X.11fe] */
    public DownloadView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = R.drawable.__res_0x7f082294;
        this.f5391m = R.drawable.__res_0x7f082188;
        this.n = R.drawable.__res_0x7f082174;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823");
        this.q = R.string.__res_0x7f11ac3c;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff");
        this.s = R.string.__res_0x7f11ac3b;
        this.f5392t = R.string.__res_0x7f11ac39;
        this.u = R.string.__res_0x7f11ac3a;
        this.v = R.string.__res_0x7f11ac38;
        this.w = "";
        this.x = R.string.__res_0x7f11ac3e;
        this.y = "";
        this.z = R.string.__res_0x7f11ac3d;
        this.A = "%s%%";
        this.B = C826900WPd.LJIIJ(R.string.__res_0x7f113588);
        this.D = "";
        this.G = new CompositeDisposable();
        this.H = C19616311iA.h.LIZ();
        this.I = new C0H6Q();
        this.f5389J = NetworkUtils.NetworkType.NONE;
        this.K = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        this.L = new C0H6R() { // from class: X.11fe
            @Override // X.C0H6R
            public final void LIZ(NetworkUtils.NetworkType networkType) throws JSONException {
                C19545211Sd mDownloadInfo;
                DownloadView downloadView = this.LIZ;
                if (downloadView.f5389J == NetworkUtils.NetworkType.WIFI) {
                    if ((NetworkUtils.NetworkType.MOBILE_2G == networkType || NetworkUtils.NetworkType.MOBILE_3G == networkType || NetworkUtils.NetworkType.MOBILE_4G == networkType || NetworkUtils.NetworkType.MOBILE == networkType) && (mDownloadInfo = downloadView.getMDownloadInfo()) != null && mDownloadInfo.LJJZZIII == 1) {
                        C19540711Qk c19540711Qk = C19540711Qk.LIZ;
                        final Context context2 = context;
                        final DownloadView downloadView2 = this.LIZ;
                        c19540711Qk.LJ(context2, "", new C11N9() { // from class: X.11TL
                            @Override // X.C11N9
                            public final void LIZ(JSONObject jSONObject) {
                            }

                            @Override // X.C11N9
                            public final void LIZIZ(List<C19545211Sd> downloadList) {
                                Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                                for (C19545211Sd c19545211Sd : downloadList) {
                                    C19545211Sd mDownloadInfo2 = downloadView2.getMDownloadInfo();
                                    if (mDownloadInfo2 != null && c19545211Sd.LJJJJZ == mDownloadInfo2.LJJJJZ && !c19545211Sd.LJJZZI) {
                                        DownloadView downloadView3 = downloadView2;
                                        downloadView3.D1(context2, downloadView3.getMDownloadInfo(), false);
                                    }
                                }
                            }
                        });
                    }
                }
            }
        };
        Boolean value = new SettingKey<Boolean>() { // from class: X.0z1w
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zBooleanValue = value.booleanValue();
        this.M = zBooleanValue;
        Boolean value2 = C1921460zzZ.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        this.N = value2.booleanValue();
        this.R = "0";
        Boolean value3 = new SettingKey<Boolean>() { // from class: X.0Fqg
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        this.T = value3.booleanValue();
        View.inflate(context, getLayoutId(), this);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16l_res_0x7f0ab6e0);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._16l_res_0x7f0ab6e0);
        this.e = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s9e);
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        this.C = DownloadInfoFactory.LJFF();
        if (!zBooleanValue) {
            L1();
        }
    }

    public final void D1(Context context, C19545211Sd c19545211Sd, boolean z) {
        boolean z2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk1;
        String value;
        C19616311iA c19616311iA;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk12;
        String str;
        int i;
        C19616311iA c19616311iA2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtZk13;
        String str2;
        V1(1058, "subscribe -> pre action");
        if (!this.T) {
            P1();
        }
        V1(1059, "setViewTrackInfo");
        if (c19545211Sd != null && c19545211Sd.LJJZZIII == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str3 = null;
        String str4 = "";
        if (z2) {
            C11S9 value2 = C11S6.LIZ.getValue();
            TokenCert tokenCert = DownloadPauseManager.LIZ;
            DownloadPauseManager.LIZLLL = c19545211Sd.LJFF;
            Observable.timer(value2.LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS512S0200000_39(this, c19545211Sd, 13), 0));
            if (Intrinsics.areEqual(c19545211Sd.LJFF, "game_ad") && (c19616311iA2 = this.H) != null && (interfaceC1162204ZtZk13 = c19616311iA2.Zk1()) != null) {
                C19545211Sd c19545211Sd2 = this.a;
                if (c19545211Sd2 != null && (str2 = c19545211Sd2.LJIIJ) != null) {
                    str4 = str2;
                }
                interfaceC1162204ZtZk13.setValue(str4);
            }
        } else {
            C19616311iA c19616311iA3 = this.H;
            if (c19616311iA3 != null && (interfaceC1162204ZtZk1 = c19616311iA3.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null && value.length() != 0 && (c19616311iA = this.H) != null && (interfaceC1162204ZtZk12 = c19616311iA.Zk1()) != null) {
                interfaceC1162204ZtZk12.setValue("");
            }
        }
        GamePromoteTrack.LJIIZILJ(this.a, "start_download");
        Integer value3 = C1921320zzL.LIZ.getValue();
        if ((value3 != null && value3.intValue() == 0) || c19545211Sd == null || c19545211Sd.LJJZZIII != 1) {
            C19540711Qk.LIZ.LIZ(context, c19545211Sd);
        }
        C1478570oTE.LIZ().LIZIZ(new C11S5(c19545211Sd, z));
        C19545211Sd c19545211Sd3 = this.a;
        if (c19545211Sd3 != null) {
            str = c19545211Sd3.LJFF;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "promote_detail")) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
            if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                c1627510sLSLJFF = null;
            }
            C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
            if (c19602311fu != null) {
                str3 = c19602311fu.r;
            }
            if (Intrinsics.areEqual(str3, ProfileManager.VERSION) && c19602311fu.q == 1) {
                String str5 = c19602311fu.y;
                String str6 = c19602311fu.I;
                String str7 = c19602311fu.f3982J;
                String str8 = c19602311fu.K;
                String str9 = c19602311fu.L;
                String str10 = c19602311fu.z;
                C19545211Sd c19545211Sd4 = this.a;
                if (c19545211Sd4 != null) {
                    i = c19545211Sd4.LJJZZIII;
                } else {
                    i = -1;
                }
                GameDetailTrackV2.LJIIIIZZ("otherclick", new C19617711iO(str5, str6, str7, str8, str9, str10, GamePromoteTrack.LJI(i)), c19602311fu.h);
            }
        }
    }
}
