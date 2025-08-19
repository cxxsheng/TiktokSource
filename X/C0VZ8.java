package X;

import Y.AObjectS191S0200000_19;
import Y.AObjectS310S0100000_19;
import android.app.Application;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.api.IBDAccount;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.ss.android.ShowDialogActivity;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.AuthTokenMultiProcessSharedProvider;
import com.ss.android.token.TTTokenMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VZ8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZ8 implements WeakHandler.IHandler {
    public static volatile C0VZ8 H;
    public static final List<C0VZT> I = new CopyOnWriteArrayList();

    /* renamed from: J, reason: collision with root package name */
    public static volatile boolean f2338J = false;
    public static final AtomicBoolean K = new AtomicBoolean(false);
    public static final C0VZ2 L = new C0VSM<Boolean>() { // from class: X.0VZ2
        @Override // X.C0VSM
        public final Boolean LIZIZ() {
            C0VYY.LIZ();
            return Boolean.valueOf(C0VYY.LJJIJIIJIL.LJI);
        }
    };
    public static volatile boolean M;
    public volatile C0HCD A;
    public volatile boolean a;
    public volatile boolean c;
    public volatile boolean d;
    public volatile C0VZB i;
    public volatile Context j;
    public volatile WeakHandler k;
    public volatile boolean n;
    public volatile boolean p;
    public volatile boolean r;
    public volatile boolean s;

    /* renamed from: t, reason: collision with root package name */
    public volatile JSONObject f2340t;
    public volatile C0HCA u;
    public volatile C0HHC v;
    public volatile boolean b = true;
    public final Object e = new Object();
    public volatile C443400HKd f = new C443400HKd("", "");
    public volatile String g = "";
    public volatile String h = "";
    public final AtomicBoolean l = new AtomicBoolean(false);

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f2339m = true;
    public final C0VUN o = new C0VSM<IBDAccount>() { // from class: X.0VUN
        @Override // X.C0VSM
        public final IBDAccount LIZIZ() {
            return C810020VjJ.LJIILJJIL(this.LIZLLL.j);
        }
    };
    public volatile boolean q = true;
    public volatile boolean w = false;
    public volatile Boolean x = null;
    public final Object y = new Object();
    public long z = 0;
    public volatile boolean B = false;
    public final Object C = new Object();
    public final Set<C0VZQ> D = new CopyOnWriteArraySet();
    public long E = 0;
    public final AtomicBoolean F = new AtomicBoolean(false);
    public long G = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0904  */
    /* JADX WARN: Removed duplicated region for block: B:500:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v50, types: [X.0Vnp] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(java.lang.String r32, X.C0VZK r33, java.util.List<X.C0VXG> r34, java.util.List<X.C0VXG> r35) {
        /*
            Method dump skipped, instructions count: 2568
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VZ8.LJIL(java.lang.String, X.0VZK, java.util.List, java.util.List):void");
    }

    public final void LJIJJ() {
        synchronized (this.y) {
            this.w = true;
            this.y.notifyAll();
        }
    }

    public static C0VZ8 LJII() {
        if (H == null) {
            synchronized (C0VZ8.class) {
                if (H == null) {
                    H = new C0VZ8();
                }
            }
        }
        return H;
    }

    public final void LJ() {
        C0VYC.LIZ("TokenFactory", "clearToken");
        LJJII(new C443400HKd("", ""));
    }

    public final C0HCA LJIIJ() {
        if (this.u == null) {
            this.i.getClass();
            String str = null;
            if (TextUtils.isEmpty(null)) {
                str = "token_shared_preference";
            }
            this.u = AuthTokenMultiProcessSharedProvider.getMultiprocessShared(this.j, str, M);
        }
        return this.u;
    }

    public final long LJFF() {
        C0VYY.LIZ();
        boolean z = C0VYY.LJIIJ;
        C0VYY.LIZ();
        boolean z2 = C0VYY.LJIIIZ;
        C0VYY.LIZ();
        boolean z3 = C0VYY.LJIIJJI;
        if (z || z2) {
            C804702yQ c804702yQLIZIZ = C804720Val.LIZJ().LIZIZ(this.j, z3);
            if (z) {
                return c804702yQLIZIZ.LIZ;
            }
        }
        return this.E;
    }

    public final String LJIIIIZZ() {
        C0VRX.LIZ();
        if (!C0VRX.LJIILLIIL) {
            return "";
        }
        LJIIZILJ("getLastSameUserToken", true);
        if (M) {
            return this.g;
        }
        C0HHC c0hhc = this.v;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(c0hhc.LIZ.getContentResolver(), c0hhc.LIZ("get_last_same_user_token", null), null, null, null, null);
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query == null || !cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
            return "";
        }
        return cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("last_token"));
    }

    public final C443400HKd LJIIL() {
        LJIIZILJ("getTokenObject", true);
        if (M) {
            return this.f;
        }
        C0HHC c0hhc = this.v;
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(c0hhc.LIZ.getContentResolver(), c0hhc.LIZ("get_token_object", null), null, null, null, null);
        String str = "";
        if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
            String string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("token"));
            String string2 = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("ts_sign"));
            if (string == null) {
                string = "";
            }
            if (string2 != null) {
                str = string2;
            }
            return new C443400HKd(string, str);
        }
        return new C443400HKd("", "");
    }

    public final void LJJ() {
        C0VRX.LIZ();
        if (!C0VRX.LJIILLIIL) {
            return;
        }
        LJIIZILJ("saveLastToken", true);
        if (M) {
            synchronized (this.e) {
                C0VYC.LIZ("TokenFactory", "save last token");
                this.g = this.f.LIZ;
                C0HC9 c0hc9LIZ = LJIIJ().LIZ();
                c0hc9LIZ.LIZIZ("x-tt-token-last", this.f.LIZ);
                c0hc9LIZ.LIZ();
            }
            return;
        }
        C0HHC c0hhc = this.v;
        GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(c0hhc.LIZ.getContentResolver(), c0hhc.LIZ("save_last_token", null), new ContentValues(), null, null);
    }

    public final void LIZJ() {
        if (this.l.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TokenFactory.afterInit, sIsMainProcess: ");
            sb.append(M);
            C0VYC.LIZLLL("TokenFactory", StringBuilderCache.release(sb));
            this.k.post(new C0VZI());
            if (M) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(C0VT7.LIZ("/passport/account/info/v2/"));
                sb2.append("cache");
                final String strRelease = StringBuilderCache.release(sb2);
                boolean zIsLogin = LIZ().isLogin();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("isLogin = ");
                sb3.append(zIsLogin);
                C0VYC.LIZ("TokenFactory", StringBuilderCache.release(sb3));
                if (zIsLogin) {
                    C0VYY.LIZ();
                    if (C0VYY.LJFF) {
                        C0VYC.LIZ("TokenFactory", "do account/info request, login");
                        C0VP0.LIZ().LJIILL("boot", null);
                    }
                } else {
                    String strLIZ = C437160GyN.LIZIZ().LIZ(strRelease, null);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("cache = ");
                    sb4.append(strLIZ);
                    C0VYC.LIZ("TokenFactory", StringBuilderCache.release(sb4));
                    if (TextUtils.isEmpty(strLIZ)) {
                        C0VYC.LIZ("TokenFactory", "do account/info request, un-login");
                        C0VP0.LIZ().LJIILL(LiveAudienceAvatarConfig.DEFAULT, new C0VGQ() { // from class: X.0VOl
                            @Override // X.AbstractC795540V2n
                            public final void LJFF(BaseApiResponse baseApiResponse) throws JSONException {
                                try {
                                    C810030VjK c810030VjK = ((C795340V1t) baseApiResponse).LIZ;
                                    if (c810030VjK != null && c810030VjK.LIZ > 0) {
                                        TTTokenMonitor.onEvent("syn_login_status_error", null);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenFactory$10", "osu", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                                C437160GyN.LIZIZ().LJ(System.currentTimeMillis() + 86400000, strRelease, "whatever", null);
                            }

                            @Override // X.AbstractC795540V2n
                            public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                                C437160GyN.LIZIZ().LJ(86400000 + System.currentTimeMillis(), strRelease, "whatever", null);
                            }
                        });
                    }
                }
                LJJIIJ(true, null, null, null, null, null);
                this.k.sendEmptyMessageDelayed(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 60000L);
            }
        }
    }

    public final void LJIJ() {
        boolean booleanValue;
        boolean z;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0HCA c0hcaLJIIJ = LJIIJ();
        synchronized (this.e) {
            String strLIZIZ = c0hcaLJIIJ.LIZIZ("X-Tt-Token");
            String strLIZIZ2 = "";
            if (!TextUtils.isEmpty(strLIZIZ)) {
                strLIZIZ2 = c0hcaLJIIJ.LIZIZ("ts_sign");
            }
            this.h = c0hcaLJIIJ.LIZIZ("mfa_token");
            this.f = new C443400HKd(strLIZIZ, strLIZIZ2);
            this.z = System.currentTimeMillis() - jCurrentTimeMillis;
            booleanValue = true;
            if (!"change.token".equals(strLIZIZ) && !TextUtils.isEmpty(strLIZIZ)) {
                z = true;
            } else {
                z = false;
            }
            this.c = z;
            this.g = c0hcaLJIIJ.LIZIZ("x-tt-token-last");
        }
        try {
            if (c0hcaLJIIJ.LIZIZ) {
                booleanValue = c0hcaLJIIJ.LIZJ.getBoolean("first_beat", true);
            } else {
                booleanValue = AuthTokenMultiProcessSharedProvider.getBooleanValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(c0hcaLJIIJ.LIZ.getContentResolver(), AuthTokenMultiProcessSharedProvider.getContentUri(c0hcaLJIIJ.LIZ, "first_beat", "boolean"), null, null, null, null), true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tok2.AuthTokenMultiProcessSharedProvider$MultiProcessShared", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
            TTTokenMonitor.LIZLLL(th);
        }
        this.n = booleanValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadTokenDatafromSp. token: ");
        sb.append(this.f.LIZ());
        sb.append(", mfaToken: ");
        sb.append(C0VZU.LIZIZ(this.h));
        sb.append(", isTokenValid: ");
        sb.append(this.c);
        sb.append("loadTokenDuration: ");
        sb.append(this.z);
        sb.append("mLastSameUserToken: ");
        sb.append(C0VZU.LIZIZ(this.g));
        C0VYC.LIZLLL("TokenFactory", StringBuilderCache.release(sb));
    }

    public static void LIZ(C0VZT c0vzt) {
        if (f2338J) {
            c0vzt.onInitFinish();
        } else {
            ((CopyOnWriteArrayList) I).add(c0vzt);
        }
    }

    public static C813110VoI LJIILJJIL(C0VZP c0vzp) {
        InterfaceC812760Vnj interfaceC812760Vnj = C0VZR.LIZ;
        if (interfaceC812760Vnj == null) {
            C0VYC.LJ("TokenFactory", "getUseTicketGuardParams, ticket guard service is null");
            return null;
        }
        return interfaceC812760Vnj.LIZ(c0vzp);
    }

    public static String LJI(String str) {
        int i;
        try {
            if (str.startsWith("https://")) {
                i = 8;
            } else {
                if (!str.startsWith("http://")) {
                    return null;
                }
                i = 7;
            }
            int iIndexOf = str.indexOf(47, i);
            if (iIndexOf > 0) {
                return str.substring(i, iIndexOf).toLowerCase();
            }
            return str.substring(i).toLowerCase();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tok2.TokenFactory", "getHostFromStandardUrl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public static String LJIIIZ(Object obj) {
        if (obj == null) {
            return "";
        }
        String string = obj.toString();
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        if (string.length() > 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string.substring(0, 9));
            sb.append("***");
            sb.append(string.substring(string.length() - 5));
            return StringBuilderCache.release(sb);
        }
        return string;
    }

    public static String LJIILIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Uri.parse(str).getPath();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.tok2.TokenFactory", "gurpat", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public final void LIZLLL(boolean z) {
        synchronized (this.D) {
            Iterator it = ((CopyOnWriteArraySet) this.D).iterator();
            while (it.hasNext()) {
                try {
                    ((C0VZQ) it.next()).LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenFactory", "callbackTicketInit", "java/lang/Exception", ProfileManager.VERSION);
                    C0VYC.LIZJ("TokenFactory", "callbackTicketInit error", e);
                }
            }
            ((CopyOnWriteArraySet) this.D).clear();
        }
    }

    public final void LJJIFFI(boolean z) {
        this.f2339m = z;
        if (!this.f2339m && M && f2338J) {
            String str = this.f.LIZ;
            LJ();
            if (!TextUtils.isEmpty(str)) {
                TTTokenMonitor.LIZIZ("token_disabled", str);
            }
        }
    }

    public final void LJJII(C443400HKd c443400HKd) throws JSONException {
        boolean z = true;
        LJIIZILJ("setTokenObject", true);
        if (M) {
            synchronized (this.e) {
                this.f = c443400HKd;
                C0HC9 c0hc9LIZ = LJIIJ().LIZ();
                c0hc9LIZ.LIZIZ("X-Tt-Token", c443400HKd.LIZ);
                c0hc9LIZ.LIZIZ("ts_sign", c443400HKd.LIZIZ);
                c0hc9LIZ.LIZ();
            }
            String str = c443400HKd.LIZ;
            if ("change.token".equals(str) || TextUtils.isEmpty(str)) {
                z = false;
            }
            this.c = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setTokenObject ");
            sb.append(c443400HKd.LIZ());
            sb.append(" isTokenValid: ");
            sb.append(this.c);
            C0VYC.LIZ("TokenFactory", StringBuilderCache.release(sb));
        } else {
            C0HHC c0hhc = this.v;
            c0hhc.getClass();
            HashMap map = new HashMap();
            map.put("token", c443400HKd.LIZ);
            map.put("ts_sign", c443400HKd.LIZIZ);
            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_update(c0hhc.LIZ.getContentResolver(), c0hhc.LIZ("set_token_object", map), new ContentValues(), null, null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setTokenObject in subprocess ");
            sb2.append(c443400HKd.LIZ());
            C0VYC.LIZ("TokenFactory", StringBuilderCache.release(sb2));
        }
        TicketGuardEventHelper.LJ.LJIIIZ(c443400HKd.LIZ, c443400HKd.LIZIZ);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws JSONException {
        long userId;
        int i = message.what;
        if (i == 1000) {
            Object obj = message.obj;
            if ((obj instanceof Integer) && ((Integer) obj).intValue() == 1) {
                C0VYC.LIZ("TokenFactory", "handleMsg, obj=reveal");
            }
            QmiHandler.removeMessages2(this.k, 1000);
            LJJIIJ(false, null, null, null, null, null);
            return;
        }
        if (i == 2000) {
            if (!M) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            TTAccountInit.getConfig().isLocalTest();
            if (LIZ() != null && LIZ().isLogin() && !this.p) {
                String string = this.j.getString(R.string.__res_0x7f114f56);
                TTTokenMonitor.LIZJ("token_beat_not_poll", string, null);
                sb.append(string);
            }
            if (!this.q) {
                String string2 = this.j.getString(R.string.__res_0x7f111e5e);
                TTTokenMonitor.LIZJ("token_beat_not_config", string2, this.f2340t);
                sb.append(string2);
            }
            if (NetworkUtils.isNetworkAvailable(this.j) && (!this.r || !this.s)) {
                String string3 = this.j.getString(R.string.__res_0x7f1177d0);
                TTTokenMonitor.LIZJ("sdk-version-not-add", string3, null);
                sb.append(string3);
            }
            if (!this.i.LJ) {
                TTTokenMonitor.onTokenEvent("tt_token_not_call_add_host_list", null);
                sb.append(this.j.getString(R.string.__res_0x7f118c32));
            }
            if (!M) {
                return;
            }
            long j = this.z;
            C0VRX.LIZ();
            if (!C0VRX.LJIIL) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("read_cache_duration", j);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorTokenInitFinish", "java/lang/Exception", ProfileManager.VERSION);
            }
            C0VRW.LIZJ("token_init_finish", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return;
        }
        if (i != 3000) {
            return;
        }
        C0VYC.LIZ("TokenFactory", "handleMsg: MSG_ACCOUNT_INFO");
        if (LIZ() != null) {
            userId = LIZ().getUserId();
        } else {
            userId = 0;
        }
        String str = LJIIL().LIZ;
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uid", String.valueOf(userId));
            jSONObject2.put("token", C631990Ojq.LIZLLL(str));
            TTTokenMonitor.onEvent("passport_user_mixed_uid_reveal", jSONObject2);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.tok2.TTTokenMonitor", "monitorUserMixedUidReveal", "org/json/JSONException", ProfileManager.VERSION);
            C0VYC.LIZJ("AccountSDK", "monitorUserMixedUidReveal error", e2);
        }
        C0VP0.LIZ().LJIILL("reveal", new C0VGQ() { // from class: X.0VZN
            @Override // X.AbstractC795540V2n
            public final /* bridge */ /* synthetic */ void LJFF(BaseApiResponse baseApiResponse) {
            }

            @Override // X.AbstractC795540V2n
            public final /* bridge */ /* synthetic */ void LIZLLL(BaseApiResponse baseApiResponse, int i2) {
            }
        });
    }

    public static void LJJI(Context context, C0VZB c0vzb) {
        C0VZ8 c0vz8LJII = LJII();
        if (!c0vz8LJII.B) {
            C0VYC.LIZLLL("TokenFactory", "TokenFactory.tryInitInstance start");
            synchronized (C0VZ8.class) {
                if (c0vz8LJII.B) {
                    return;
                }
                c0vz8LJII.i = c0vzb;
                c0vz8LJII.j = context.getApplicationContext();
                Application application = (Application) c0vz8LJII.j;
                if (application != null) {
                    C804190VZu.LIZJ(application);
                }
                M = C440020H7d.LIZJ(c0vz8LJII.j);
                WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), c0vz8LJII);
                QmiHandler.setName2(weakHandler, "TokenFactory_tryInitInstance_mHandler");
                c0vz8LJII.k = weakHandler;
                c0vz8LJII.LJIIJ();
                c0vz8LJII.B = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TokenFactory.tryInitInstance finish. isMainProcess: ");
                sb.append(M);
                C0VYC.LIZLLL("TokenFactory", StringBuilderCache.release(sb));
            }
        }
    }

    public final boolean LJIILLIIL(String str, String str2) {
        InterfaceC803960VYx interfaceC803960VYx;
        if (TextUtils.isEmpty(str2) || !this.f2339m) {
            return false;
        }
        Set<String> setLIZJ = this.i.LIZJ();
        if (TextUtils.isEmpty(str2) || setLIZJ == null || setLIZJ.isEmpty()) {
            return false;
        }
        Iterator<String> it = setLIZJ.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (!TextUtils.isEmpty(next)) {
                if (!str2.equals(next)) {
                    if (!next.startsWith(".")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(".");
                        sb.append(next);
                        next = StringBuilderCache.release(sb);
                    }
                    if (str2.endsWith(next)) {
                    }
                }
                if (str != null && (interfaceC803960VYx = this.i.LJII) != null && interfaceC803960VYx.LIZ(str)) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public final void LJIIZILJ(String str, boolean z) {
        if (f2338J) {
            if (!z) {
                LIZJ();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenFactory.loadData start, isLazyLoad = ");
        sb.append(z);
        sb.append(" callFrom: ");
        sb.append(str);
        C0VYC.LIZLLL("TokenFactory", StringBuilderCache.release(sb));
        synchronized (this.C) {
            if (f2338J) {
                if (!z) {
                    LIZJ();
                }
                return;
            }
            if (M) {
                if (!TextUtils.isEmpty(this.i.LIZ)) {
                    LJIJ();
                } else {
                    throw new IllegalStateException("not set beat host");
                }
            } else {
                this.v = new C0HHC(this.j);
            }
            this.A = C0HCD.LIZ(this.j, LJIIJ(), M);
            if (M) {
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0VZ9
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String string;
                        int i;
                        String str2;
                        int i2;
                        int i3;
                        C0HCD c0hcd = this.a.A;
                        c0hcd.getClass();
                        C443410HKe.LIZ();
                        int i4 = 0;
                        if (!C443410HKe.LIZIZ) {
                            string = "";
                        } else {
                            c0hcd.LJ();
                            StringBuffer stringBuffer = new StringBuffer();
                            C443410HKe.LIZ();
                            for (String str3 : C443410HKe.LIZJ.LIZJ) {
                                if (stringBuffer.length() > 0) {
                                    stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                stringBuffer.append(str3);
                                stringBuffer.append("=");
                                stringBuffer.append(c0hcd.LIZ.containsKey(str3) ? 1 : 0);
                            }
                            string = stringBuffer.toString();
                        }
                        String strLIZIZ = C631990Ojq.LIZIZ(this.a.i.LIZ, "sessionid");
                        String str4 = this.a.f.LIZ;
                        String str5 = this.a.f.LIZIZ;
                        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(strLIZIZ) && str4.contains(strLIZIZ)) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        boolean zIsLogin = LIZ().isLogin();
                        boolean z2 = !TextUtils.isEmpty(strLIZIZ);
                        boolean z3 = this.a.c;
                        boolean z4 = !TextUtils.isEmpty(str5);
                        C0VRS.LIZIZ();
                        boolean z5 = !TextUtils.isEmpty(C0VRS.LIZJ);
                        String strHost = TTAccountInit.getConfig().host();
                        String strLIZIZ2 = C631990Ojq.LIZIZ(strHost, "passport_csrf_token");
                        if (TextUtils.isEmpty(strLIZIZ2)) {
                            strLIZIZ2 = C631990Ojq.LIZIZ(strHost, "passport_csrf_token_default");
                        }
                        boolean z6 = !TextUtils.isEmpty(strLIZIZ2);
                        String str6 = "none";
                        if (z5) {
                            if (z6) {
                                str2 = "both";
                            } else {
                                str2 = "sp";
                            }
                        } else if (!z6) {
                            str2 = "none";
                        } else {
                            str2 = "cookie";
                        }
                        long userId = LIZ().getUserId();
                        try {
                            JSONObject jSONObject = new JSONObject();
                            if (zIsLogin) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            jSONObject.put("is_login", i2);
                            if (z2) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            jSONObject.put("sessionid", i3);
                            if (z3) {
                                str6 = "default";
                            }
                            jSONObject.put("xtttoken_location", str6);
                            if (z4) {
                                i4 = 1;
                            }
                            jSONObject.put("has_tssign", i4);
                            jSONObject.put("csrf_token_location", str2);
                            jSONObject.put("extra_headers", string);
                            jSONObject.put("uid", String.valueOf(userId));
                            jSONObject.put("token_contains_sessionid", i);
                            TTTokenMonitor.onEvent("passport_load_login_token", jSONObject);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.tok2.TTTokenMonitor", "eventLoadToken", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                });
            }
            LJJIII("init", new C803790VYg(this));
            f2338J = true;
            this.k.post(new C0VZI());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TokenFactory.loadData finish, isLazyLoad = ");
            sb2.append(z);
            sb2.append(" callFrom: ");
            sb2.append(str);
            C0VYC.LIZLLL("TokenFactory", StringBuilderCache.release(sb2));
            f2338J = true;
        }
    }

    public final void LJJIII(String str, C0VZQ c0vzq) {
        if (L.LIZ().booleanValue()) {
            C0VYY.LIZ();
            boolean z = C0VYY.LIZLLL;
            if (!z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("triggerTicketInitNew from=");
                sb.append(str);
                sb.append(", enable=");
                sb.append(z);
                sb.append(", hasCallInitTicket=");
                sb.append(K.get());
                C0VYC.LIZ("TokenFactory", StringBuilderCache.release(sb));
                LJIJJ();
                c0vzq.LIZ();
                return;
            }
            Boolean bool = this.x;
            if (bool != null) {
                bool.booleanValue();
                c0vzq.LIZ();
                return;
            }
            ((CopyOnWriteArraySet) this.D).add(c0vzq);
            if (K.compareAndSet(false, true)) {
                C0VYC.LIZ("TokenFactory", "triggerTicketInitNew isEnableTokenGuard=true, ticket init start");
                C440300H8f.LIZIZ(this.j, new AObjectS310S0100000_19(this, 0));
                LJIJJ();
                return;
            }
            Boolean bool2 = this.x;
            if (bool2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("triggerTicketInitNew from=");
                sb2.append(str);
                sb2.append(", ticket is initialzed");
                C0VYC.LIZ("TokenFactory", StringBuilderCache.release(sb2));
                LIZLLL(bool2.booleanValue());
                return;
            }
            C0VYC.LIZ("TokenFactory", "triggerTicketInitNew isEnableTokenGuard=true, ticket has been inited, waiting for callback");
            return;
        }
        C0VYY.LIZ();
        boolean z2 = C0VYY.LIZLLL;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("triggerTicketInit from=");
        sb3.append(str);
        sb3.append(", enable=");
        sb3.append(z2);
        sb3.append(", hasCallInitTicket=");
        AtomicBoolean atomicBoolean = K;
        sb3.append(atomicBoolean.get());
        C0VYC.LIZ("TokenFactory", StringBuilderCache.release(sb3));
        if (z2) {
            if (atomicBoolean.compareAndSet(false, true)) {
                C0VYC.LIZ("TokenFactory", "isEnableTokenGuard=true, ticket init start");
                C440300H8f.LIZIZ(this.j, new AObjectS191S0200000_19(this, c0vzq, 0));
                return;
            } else {
                LJIJJ();
                c0vzq.LIZ();
                return;
            }
        }
        C0VYC.LIZ("TokenFactory", "isEnableTokenGuard=false, not to init ticket");
        LJIJJ();
        c0vzq.LIZ();
    }

    public static void LIZIZ(Map map, C0VZP c0vzp, C813110VoI c813110VoI) {
        String str;
        List<Pair<String, String>> list;
        String str2 = c0vzp.LIZIZ;
        String str3 = c0vzp.LJ;
        if (C0VZR.LIZ == null) {
            C0VYC.LJ("TokenFactory", "addUseTicketGuardParams, ticket guard service is null");
            TTTokenMonitor.LJIIIZ(c0vzp.LIZIZ, str3, GeckoXAdapter.INVALID_BUCKET_ID, "ticket guard service is null");
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(c0vzp.LIZLLL);
        C0VYY.LIZ();
        boolean z = !C0VYY.LJIILIIL;
        boolean zIsEmpty2 = TextUtils.isEmpty(c0vzp.LJIIIZ);
        if (!zIsEmpty) {
            if (z) {
                if (zIsEmpty2) {
                    str = "tsSign is empty";
                }
            } else if (zIsEmpty2) {
                C0VYC.LJ("TokenFactory", "addUseTicketGuardParams, tsSign is empty, continue sign");
                TTTokenMonitor.LJIIIZ(str2, str3, "-2", "tsSign is empty, continue sign");
            }
            if (c813110VoI != null && (list = c813110VoI.LIZIZ) != null && !list.isEmpty()) {
                map.putAll(C507101rW.LIZ(c813110VoI.LIZIZ));
                return;
            } else {
                TTTokenMonitor.LJIIIZ(str2, str3, "-3", "TicketGuardHeader is null or empty");
                return;
            }
        }
        str = "target is empty";
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addUseTicketGuardParams, ");
        sb.append(str);
        C0VYC.LJ("TokenFactory", StringBuilderCache.release(sb));
        TTTokenMonitor.LJIIIZ(str2, str3, "-2", str);
    }

    public final String LJIIJJI(String str, boolean z, boolean z2) {
        String str2;
        String str3;
        String str4 = this.i.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str4);
        sb.append("/passport/token/beat/v2/");
        C02GI c02gi = new C02GI(StringBuilderCache.release(sb));
        if (z) {
            str2 = "boot";
        } else {
            str2 = "polling";
        }
        if (z2) {
            str2 = "wap_login";
        }
        if (TextUtils.isEmpty(str)) {
            str = str2;
        }
        c02gi.LIZ(Scene.SCENE_SERVICE, str);
        if (this.n) {
            str3 = "true";
        } else {
            str3 = "false";
        }
        c02gi.LIZ("first_beat", str3);
        return c02gi.LIZIZ();
    }

    public final void LJIJJLI(String str, List list, boolean z, Object obj) {
        TTTokenMonitor.LJII(str, list, z);
        if (M && LIZ() != null && LIZ().isLogin()) {
            String str2 = this.f.LIZ;
            LJ();
            TTTokenMonitor.LIZIZ("session_expired", str2);
            if (LIZ() != null) {
                Long lValueOf = Long.valueOf(LIZ().getUserId());
                LIZ().LJ(true);
                TTTokenMonitor.LJIIJ(lValueOf, 0L, TTTokenMonitor.LIZ(str), "session_expired");
            }
            C0VP0.LIZ().LIZIZ("sdk_expired_logout", null, obj, null);
        }
    }

    public static void LJIJI(String str, String str2, String str3, String str4, TTTokenMonitor.SessionExpiredHandleResult sessionExpiredHandleResult) throws JSONException {
        if (TextUtils.equals(str, "frontier")) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, str);
                jSONObject.put("from_host", str2);
                jSONObject.put("from_path", str3);
                jSONObject.put("from_logid", str4);
                jSONObject.put("handle", sessionExpiredHandleResult.name());
                TTTokenMonitor.onEvent("passport_session_expired_result", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.tok2.TTTokenMonitor", "monitorSessionExpiredResult", "java/lang/Exception", ProfileManager.VERSION);
                TTTokenMonitor.LIZLLL(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0032 A[Catch: ParseException -> 0x00bb, TryCatch #0 {ParseException -> 0x00bb, blocks: (B:3:0x0014, B:5:0x001c, B:7:0x002b, B:10:0x003f, B:12:0x0046, B:13:0x0048, B:17:0x009f, B:9:0x0032, B:19:0x00a7), top: B:24:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(long r19, long r21, java.lang.String r23, java.lang.String r24, java.lang.String r25, java.lang.String r26) throws org.json.JSONException, java.text.ParseException {
        /*
            r18 = this;
            java.lang.String r4 = "TokenFactory"
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r1 = "EEE, dd MMM yyyy HH:mm:ss z"
            java.util.Locale r0 = java.util.Locale.US
            r2.<init>(r1, r0)
            java.lang.String r0 = "GMT"
            java.util.TimeZone r0 = java.util.TimeZone.getTimeZone(r0)
            r2.setTimeZone(r0)
            r9 = r24
            java.util.Date r0 = r2.parse(r9)     // Catch: java.text.ParseException -> Lbb
            if (r0 == 0) goto La7
            long r7 = r0.getTime()     // Catch: java.text.ParseException -> Lbb
            X.C0VYY.LIZ()     // Catch: java.text.ParseException -> Lbb
            boolean r0 = X.C0VYY.LJIIJ     // Catch: java.text.ParseException -> Lbb
            r2 = r19
            r1 = r18
            if (r0 != 0) goto L32
            X.C0VYY.LIZ()     // Catch: java.text.ParseException -> Lbb
            boolean r0 = X.C0VYY.LJIIIZ     // Catch: java.text.ParseException -> Lbb
            if (r0 == 0) goto L3f
        L32:
            X.0Val r10 = X.C804720Val.LIZJ()     // Catch: java.text.ParseException -> Lbb
            android.content.Context r11 = r1.j     // Catch: java.text.ParseException -> Lbb
            r12 = r7
            r14 = r2
            r16 = r21
            r10.LIZ(r11, r12, r14, r16)     // Catch: java.text.ParseException -> Lbb
        L3f:
            X.C0VYY.LIZ()     // Catch: java.text.ParseException -> Lbb
            boolean r13 = X.C0VYY.LJJIIZ     // Catch: java.text.ParseException -> Lbb
            if (r13 == 0) goto L48
            r1.E = r7     // Catch: java.text.ParseException -> Lbb
        L48:
            long r0 = r7 - r2
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.text.ParseException -> Lbb
            java.lang.String r6 = "拦截请求返回时间戳完成，下发值 "
            r5.append(r6)     // Catch: java.text.ParseException -> Lbb
            r5.append(r9)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r6 = "，解析转换后 "
            r5.append(r6)     // Catch: java.text.ParseException -> Lbb
            r5.append(r7)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r6 = "，当前时间戳 "
            r5.append(r6)     // Catch: java.text.ParseException -> Lbb
            r5.append(r2)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r2 = "，时间差 "
            r5.append(r2)     // Catch: java.text.ParseException -> Lbb
            r5.append(r0)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r2 = "，是否开启时间优化 "
            r5.append(r2)     // Catch: java.text.ParseException -> Lbb
            r5.append(r13)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r2 = "，path "
            r5.append(r2)     // Catch: java.text.ParseException -> Lbb
            r11 = r25
            r5.append(r11)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r2 = "，logid "
            r5.append(r2)     // Catch: java.text.ParseException -> Lbb
            r12 = r26
            r5.append(r12)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r5)     // Catch: java.text.ParseException -> Lbb
            X.C0VYC.LIZLLL(r4, r2)     // Catch: java.text.ParseException -> Lbb
            r5 = 3600000(0x36ee80, double:1.7786363E-317)
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 > 0) goto L9f
            r5 = -3600000(0xffffffffffc91180, double:NaN)
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 >= 0) goto Lcc
        L9f:
            java.lang.String r10 = LJI(r23)     // Catch: java.text.ParseException -> Lbb
            com.ss.android.token.TTTokenMonitor.LJ(r7, r9, r10, r11, r12, r13)     // Catch: java.text.ParseException -> Lbb
            return
        La7:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.text.ParseException -> Lbb
            java.lang.String r0 = "拦截请求返回时间戳异常，date 解析为空，date="
            r1.append(r0)     // Catch: java.text.ParseException -> Lbb
            r1.append(r9)     // Catch: java.text.ParseException -> Lbb
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.text.ParseException -> Lbb
            X.C0VYC.LIZ(r4, r0)     // Catch: java.text.ParseException -> Lbb
            return
        Lbb:
            r5 = move-exception
            java.lang.String r3 = "c.s.a.tok2.TokenFactory"
            java.lang.String r2 = "handleInterceptServerDate"
            java.lang.String r1 = "java/text/ParseException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)
            java.lang.String r0 = "拦截请求返回时间戳异常"
            X.C0VYC.LIZJ(r4, r0, r5)
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VZ8.LJIILL(long, long, java.lang.String, java.lang.String, java.lang.String, java.lang.String):void");
    }

    public final void LJJIIJ(boolean z, final String str, final String str2, final String str3, final String str4, final Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TokenFactory tryUpdateToken, isBoot=");
        sb.append(z);
        sb.append(", isWap=");
        sb.append(false);
        sb.append(", scene=");
        sb.append(str);
        sb.append(", fromHost=");
        sb.append(str2);
        sb.append(", fromPath=");
        sb.append(str3);
        sb.append(", fromLogid=");
        sb.append(str4);
        sb.append(", isMainProcess=");
        sb.append(M);
        sb.append(", isBeating=");
        sb.append(this.b);
        sb.append(", isUpdateLoading=");
        sb.append(this.a);
        C0VYC.LIZLLL("TokenFactory", StringBuilderCache.release(sb));
        if (!M || !this.b || this.a) {
            return;
        }
        if (!LIZ().isLogin()) {
            C0VYC.LIZLLL("TokenFactory", "TokenFactory tryUpdateToken, not login");
            this.k.sendEmptyMessageDelayed(1000, this.i.LJI);
            return;
        }
        this.a = true;
        this.p = true;
        final String strLJIIJJI = LJIIJJI(str, z, false);
        if (TextUtils.isEmpty(strLJIIJJI)) {
            C0VYC.LJ("TokenFactory", "TokenFactory tryUpdateToken, tokenUrl is empty");
            this.a = false;
        } else {
            C0VRT.LJIILJJIL(this.j, strLJIIJJI, new C0VGS() { // from class: X.0VUM
                @Override // X.AbstractC795540V2n
                public final void LJFF(BaseApiResponse baseApiResponse) throws JSONException {
                    try {
                        this.i.a = false;
                        this.i.k.sendEmptyMessageDelayed(1000, this.i.i.LJI);
                        C0VZ8 c0vz8 = this.i;
                        if (c0vz8.n) {
                            c0vz8.n = false;
                            C0HC9 c0hc9LIZ = c0vz8.LJIIJ().LIZ();
                            c0hc9LIZ.LIZIZ.put("first_beat", Boolean.FALSE);
                            c0hc9LIZ.LIZ();
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenFactory$8", "osu", "java/lang/Exception", ProfileManager.VERSION);
                        TTTokenMonitor.LIZLLL(e);
                    }
                    C0VZ8 c0vz82 = this.i;
                    String str5 = str;
                    String str6 = str2;
                    String str7 = str3;
                    String str8 = str4;
                    TTTokenMonitor.SessionExpiredHandleResult sessionExpiredHandleResult = TTTokenMonitor.SessionExpiredHandleResult.ignore;
                    c0vz82.getClass();
                    C0VZ8.LJIJI(str5, str6, str7, str8, sessionExpiredHandleResult);
                }

                @Override // X.AbstractC795540V2n
                public final void LIZLLL(BaseApiResponse baseApiResponse, int i) throws JSONException {
                    C801910VRa c801910VRa = (C801910VRa) baseApiResponse;
                    try {
                        this.i.a = false;
                        C0VZ8 c0vz8 = this.i;
                        if (c0vz8.n) {
                            c0vz8.n = false;
                            C0HC9 c0hc9LIZ = c0vz8.LJIIJ().LIZ();
                            c0hc9LIZ.LIZIZ.put("first_beat", Boolean.FALSE);
                            c0hc9LIZ.LIZ();
                        }
                        String str5 = c801910VRa.LIZ;
                        String str6 = c801910VRa.logId;
                        TTTokenMonitor.SessionExpiredHandleResult sessionExpiredHandleResult = TTTokenMonitor.SessionExpiredHandleResult.ignore;
                        if ("session_expired".equalsIgnoreCase(str5)) {
                            sessionExpiredHandleResult = TTTokenMonitor.SessionExpiredHandleResult.logout;
                            ArrayList arrayList = new ArrayList();
                            if (!TextUtils.isEmpty(str6)) {
                                arrayList.add(new C0VXG("X-TT-LOGID", str6));
                            }
                            C0VZ8 c0vz82 = this.i;
                            c0vz82.LJIJJLI(strLJIIJJI, arrayList, c0vz82.o.LIZ().isLogin(), obj);
                        } else if (i == 400) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("SDK self-check failed:");
                            sb2.append(c801910VRa.errorMsg);
                            sb2.append(";please check network interceptor work fine");
                            ShowDialogActivity.LIZ(this.i.j, "token sdk status error", StringBuilderCache.release(sb2));
                        } else {
                            String str7 = c801910VRa.mDetailErrorMsg;
                            if (str7 == null) {
                                str7 = "";
                            }
                            TTTokenMonitor.LJIIIIZZ(c801910VRa.error, str7);
                            if (this.i.f2340t == null) {
                                this.i.f2340t = new JSONObject();
                                this.i.f2340t.put("error_code", i);
                                this.i.f2340t.put("error_detail_msg", str7);
                            }
                            if ("Not Found".equalsIgnoreCase(str7)) {
                                this.i.q = false;
                            }
                        }
                        C0VZ8 c0vz83 = this.i;
                        String str8 = str;
                        String str9 = str2;
                        String str10 = str3;
                        String str11 = str4;
                        c0vz83.getClass();
                        C0VZ8.LJIJI(str8, str9, str10, str11, sessionExpiredHandleResult);
                        this.i.k.sendEmptyMessageDelayed(1000, this.i.i.LJI);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.tok2.TokenFactory$8", "oer", "java/lang/Exception", ProfileManager.VERSION);
                        TTTokenMonitor.LIZLLL(e);
                    }
                }
            }).LJIIJJI();
        }
    }
}
