package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.sdk.account.network.dispatcher.IRequest;
import com.bytedance.sdk.account.settings.common.ErrorCodeTransferUtil;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.Lazy;
import kotlin.reflect.KProperty;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0VRO, reason: invalid class name */
/* loaded from: classes13.dex */
public abstract class C0VRO<R extends BaseApiResponse> implements InterfaceC801340VOv, InterfaceC801990VRi {
    public final Context LIZ;
    public C801210VOi LIZIZ;
    public C801250VOm LIZJ;
    public C0VRU LIZLLL;
    public AbsApiCall<R> LJ;
    public final C0VRQ LJFF;
    public String LJII;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public C801290VOq LJIIL;
    public boolean LJIILIIL;
    public final List<Integer> LJI = new ArrayList();
    public int LJIIIIZZ = 0;

    public abstract void LJII(JSONObject jSONObject, JSONObject jSONObject2);

    public abstract void LJIIIZ(JSONObject jSONObject, JSONObject jSONObject2);

    public abstract R LJIIL(boolean z, C801250VOm c801250VOm);

    public abstract void onSendEvent(R r);

    static {
        new Object() { // from class: X.0VRe
        };
        new Object() { // from class: X.0VRf
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0VOq, X.0VRP, java.lang.Object, java.lang.Runnable] */
    public final void LJIIJJI() {
        ?? r4 = new AbstractC801310VOs(this) { // from class: X.0VOq
            public CallbackRunnable _d_p;
            public final InterfaceC801340VOv h;

            @Override // X.C0VRP, java.lang.Runnable
            public final void run() {
                int i;
                C801210VOi c801210VOi;
                C0VRO c0vro = (C0VRO) this.h;
                BaseApiResponse baseApiResponseLIZJ = c0vro.LIZJ();
                C801250VOm c801250VOm = c0vro.LIZJ;
                if (c801250VOm != null) {
                    baseApiResponseLIZJ.mRequestUrl = c801250VOm.LIZLLL;
                    baseApiResponseLIZJ.logId = c801250VOm.LJFF;
                    baseApiResponseLIZJ.secondaryDecisionConf = c801250VOm.LJI;
                    baseApiResponseLIZJ.headers = c801250VOm.LJIIIIZZ;
                    baseApiResponseLIZJ.result = c801250VOm.LJIIIZ;
                    baseApiResponseLIZJ.rawErrorCodeList = c0vro.LJI;
                }
                if (TextUtils.isEmpty(baseApiResponseLIZJ.mRequestUrl) && (c801210VOi = c0vro.LIZIZ) != null) {
                    baseApiResponseLIZJ.mRequestUrl = c801210VOi.LIZ;
                }
                c0vro.onSendEvent(baseApiResponseLIZJ);
                C801250VOm c801250VOm2 = c0vro.LIZJ;
                if (c801250VOm2 != null && (i = c801250VOm2.LIZIZ) != 0 && C0VP7.LIZ.LIZ(i)) {
                    C801280VOp c801280VOp = new C801280VOp(c0vro, false, baseApiResponseLIZJ);
                    Iterator it = ((ArrayList) C801330VOu.LIZIZ).iterator();
                    while (it.hasNext()) {
                        if (((InterfaceC801190VOg) it.next()).LIZ(c0vro.LIZJ.LIZIZ, c0vro.LIZIZ.LIZJ, baseApiResponseLIZJ, c801280VOp)) {
                            return;
                        }
                    }
                    InterfaceC801190VOg interfaceC801190VOg = (InterfaceC801190VOg) ((HashMap) C801330VOu.LIZ).get(Integer.valueOf(c0vro.LIZJ.LIZIZ));
                    if ((interfaceC801190VOg != null && interfaceC801190VOg.LIZ(c0vro.LIZJ.LIZIZ, c0vro.LIZIZ.LIZJ, baseApiResponseLIZJ, c801280VOp)) || c0vro.LJIILIIL(baseApiResponseLIZJ, false)) {
                        return;
                    }
                }
                c0vro.LJI(baseApiResponseLIZJ);
            }

            {
                this.h = this;
            }
        };
        if (r4.a.compareAndSet(false, true)) {
            if (C0VRP.g == null) {
                C0VRP.g = C813620Vp7.LIZ();
            }
            C813620Vp7 c813620Vp7 = C0VRP.g;
            synchronized (c813620Vp7) {
                r4.d = C813620Vp7.LJIILIIL.incrementAndGet();
                if (!c813620Vp7.LIZ) {
                    c813620Vp7.LJFF();
                }
                if (r4.f == IRequest.Priority.IMMEDIATE) {
                    ThreadPlus.submitRunnable(r4);
                } else {
                    QmiHandler.removeMessages2(r4.c, 0);
                    r4.c.sendEmptyMessageDelayed(0, 1000L);
                    c813620Vp7.LJ.add(r4);
                }
            }
        }
        this.LJIIL = r4;
    }

    public final R LIZJ() {
        int iLIZJ;
        T t2;
        String str = "";
        this.LJIILIIL = false;
        try {
            this.LJIILIIL = LIZLLL();
            C0VYC.LIZ("BaseAccountApi", "executeRequest path: " + this.LIZIZ.LIZ + "  executeStatus: " + this.LJIILIIL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.im.BaseAccountApi", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            C0VYC.LIZIZ("BaseAccountApi", "executeRequest failed with exception, path:" + this.LIZIZ.LIZ + ", error:" + th);
            C801250VOm c801250VOm = this.LIZJ;
            Context context = this.LIZ;
            C0VRZ c0vrzLIZ = TTAccountInit.getConfig().LIZ();
            if (c0vrzLIZ == null || (iLIZJ = c0vrzLIZ.LIZJ(context, th)) >= 0) {
                if (th instanceof ConnectTimeoutException) {
                    iLIZJ = -13;
                } else if (th instanceof SocketTimeoutException) {
                    iLIZJ = -14;
                } else {
                    if (th instanceof SocketException) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("api socket exception: ");
                        sb.append(th);
                        C0VYC.LIZ.LIZ(2, "NetUtils", StringBuilderCache.release(sb), null);
                    } else if (th instanceof SSLPeerUnverifiedException) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("api ssl exception: ");
                        sb2.append(th);
                        C0VYC.LIZ.LIZ(2, "NetUtils", StringBuilderCache.release(sb2), null);
                        iLIZJ = -21;
                    } else if (th instanceof IOException) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("api io exception: ");
                        sb3.append(th);
                        C0VYC.LIZ.LIZ(2, "NetUtils", StringBuilderCache.release(sb3), null);
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("api exception: ");
                        sb4.append(th);
                        C0VYC.LJ("NetUtils", StringBuilderCache.release(sb4));
                        iLIZJ = -18;
                    }
                    iLIZJ = -15;
                }
                if (context != null && ((iLIZJ == -15 || iLIZJ == -14) && !C0GAU.LIZ(context))) {
                    iLIZJ = -12;
                }
            }
            c801250VOm.LIZIZ = iLIZJ;
            C0VRW.LIZLLL(this.LIZJ.LIZIZ, this.LIZIZ.LIZ, "", th);
            this.LIZJ.LJ = th.getMessage();
        }
        C0V19 c0v19 = (R) LJIIL(this.LJIILIIL, this.LIZJ);
        int i = c0v19.error;
        if (i != 0) {
            ((ArrayList) this.LJI).add(Integer.valueOf(i));
        }
        int i2 = this.LIZJ.LIZIZ;
        if (i2 < 0) {
            c0v19.error = -1005;
            c0v19.mDetailErrorCode = i2;
            if ((c0v19 instanceof C0V19) && (t2 = c0v19.LIZ) != 0) {
                t2.LIZ = -1005;
            }
        } else {
            if (i2 > 0) {
                c0v19.mDetailErrorCode = i2;
                if (c0v19 instanceof C0V19) {
                }
            }
            return c0v19;
        }
        if (TextUtils.isEmpty(c0v19.mDetailErrorMsg)) {
            String str2 = this.LIZJ.LJ;
            if (str2 != null) {
                str = str2;
            }
            c0v19.mDetailErrorMsg = str;
        }
        String str3 = this.LIZIZ.LIZ;
        C801250VOm c801250VOm2 = this.LIZJ;
        C0VRW.LIZLLL(c801250VOm2.LIZIZ, str3, c801250VOm2.LJ, null);
        return c0v19;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:166:0x03f1. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:307:0x04b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x040b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x03cb A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0249  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VRO.LIZLLL():boolean");
    }

    public static C02GI LJ(String str) {
        C02GI c02gi = new C02GI(str);
        c02gi.LIZ.put("passport-sdk-version", String.valueOf(601138));
        if (C0VRY.LIZ()) {
            c02gi.LIZ("use_new_token_expire_rule", "true");
        }
        c02gi.LIZ("request_from_account_sdk", ProfileManager.VERSION);
        c02gi.LIZ("is_from_ttaccountsdk", ProfileManager.VERSION);
        return c02gi;
    }

    public static boolean LJFF(String str) {
        boolean zLJIILLIIL = false;
        try {
            String host = Uri.parse(str).getHost();
            if (!TTTokenManager.LIZ) {
                return false;
            }
            zLJIILLIIL = C0VZ8.LJII().LJIILLIIL(str, host);
            return zLJIILLIIL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.im.BaseAccountApi", "isAllowShareToken", "java/lang/Throwable", ProfileManager.VERSION);
            C0VYC.LJ("BaseAccountApi", O.C("isArrowShareToken(), parse url fail, ", th.getMessage()));
            return zLJIILLIIL;
        }
    }

    public static JSONObject LJIIIIZZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = null;
        if (jSONObject != null && jSONObject.has("data")) {
            try {
                Object objOpt = jSONObject.opt("data");
                if (objOpt == null) {
                    return null;
                }
                if (objOpt instanceof JSONObject) {
                    return (JSONObject) objOpt;
                }
                if (objOpt instanceof JSONArray) {
                    JSONArray jSONArray = (JSONArray) objOpt;
                    JSONObject jSONObject3 = new JSONObject();
                    try {
                        jSONObject3.put("data", jSONArray);
                        return jSONObject3;
                    } catch (Exception e) {
                        e = e;
                        jSONObject2 = jSONObject3;
                        CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BaseAccountApi", "pad", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return jSONObject2;
                    }
                }
            } catch (Exception e2) {
                e = e2;
            }
        }
        return jSONObject2;
    }

    public final void LJI(R r) {
        JSONObject jSONObjectOptJSONObject;
        if (r != null) {
            int i = r.error;
            KProperty[] kPropertyArr = ErrorCodeTransferUtil.LIZ;
            C0VRX.LIZ();
            JSONObject jSONObject = C0VRX.LIZIZ;
            C0V2F c0v2f = null;
            if (jSONObject != null) {
                jSONObjectOptJSONObject = jSONObject.optJSONObject(String.valueOf(i));
            } else {
                jSONObjectOptJSONObject = null;
            }
            if (jSONObjectOptJSONObject != null) {
                c0v2f = new C0V2F(i, jSONObjectOptJSONObject.optInt("type"), jSONObjectOptJSONObject.optString("info"), jSONObjectOptJSONObject.optString("detail"));
            } else {
                ErrorCodeTransferUtil.LIZJ.getClass();
                Lazy lazy = ErrorCodeTransferUtil.LIZIZ;
                KProperty[] kPropertyArr2 = ErrorCodeTransferUtil.LIZ;
                JSONObject jSONObjectOptJSONObject2 = ((JSONObject) lazy.getValue()).optJSONObject(String.valueOf(i));
                if (jSONObjectOptJSONObject2 != null) {
                    c0v2f = new C0V2F(i, jSONObjectOptJSONObject2.optInt("type"), jSONObjectOptJSONObject2.optString("info"), jSONObjectOptJSONObject2.optString("detail"));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleErrorCodeTask, errorCode: ");
                sb.append(i);
                sb.append(", task: ");
                sb.append(c0v2f);
                C0VYC.LIZ("BaseAccountApi", StringBuilderCache.release(sb));
            }
            r.mErrorCodeTask = c0v2f;
            if (TextUtils.isEmpty(c0v2f.LIZLLL)) {
                c0v2f.LIZLLL = r.errorMsg;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleErrorCodeTask, errorCode: ");
            sb2.append(i);
            sb2.append(", task: ");
            sb2.append(c0v2f);
            C0VYC.LIZ("BaseAccountApi", StringBuilderCache.release(sb2));
        }
        C802020VRl c802020VRl = new C802020VRl(this.LJ, r);
        WeakHandler weakHandler = C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).g1;
        Message messageObtain = Message.obtain(weakHandler, 100);
        messageObtain.obj = c802020VRl;
        weakHandler.sendMessage(messageObtain);
    }

    public final void LIZIZ(String str, List list) {
        if (this.LIZ == null) {
            return;
        }
        try {
            if (LJFF(str)) {
                C810020VjJ c810020VjJLJIILJJIL = C810020VjJ.LJIILJJIL(this.LIZ);
                String strLIZ = c810020VjJLJIILJJIL.LIZ();
                if (!TextUtils.isEmpty(strLIZ)) {
                    list.add(new C0VTE("x-tt-multi-sids", strLIZ));
                }
                String strLIZ2 = c810020VjJLJIILJJIL.y.LIZ();
                if (!TextUtils.isEmpty(strLIZ2)) {
                    list.add(new C0VTE("x-tt-multi-sids-sec", strLIZ2));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BaseAccountApi", "addRequestHeader", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final boolean LJIILIIL(R r, boolean z) {
        C801280VOp c801280VOp = new C801280VOp(this, true, r);
        Iterator it = ((ArrayList) C801330VOu.LIZIZ).iterator();
        while (it.hasNext()) {
            InterfaceC801190VOg interfaceC801190VOg = (InterfaceC801190VOg) it.next();
            if ((interfaceC801190VOg instanceof C0VIN) && ((C0VIN) interfaceC801190VOg).LIZIZ(this.LIZJ.LIZIZ, this.LIZIZ.LIZJ, r, z, c801280VOp)) {
                return true;
            }
        }
        for (InterfaceC801190VOg interfaceC801190VOg2 : ((HashMap) C801330VOu.LIZ).values()) {
            if ((interfaceC801190VOg2 instanceof C0VIN) && ((C0VIN) interfaceC801190VOg2).LIZIZ(this.LIZJ.LIZIZ, this.LIZIZ.LIZJ, r, z, c801280VOp)) {
                return true;
            }
        }
        return false;
    }

    public final void LIZ(String str, List<C0VTE> list) {
        int i;
        try {
            String strLIZIZ = C631990Ojq.LIZIZ(str, "passport_csrf_token");
            if (TextUtils.isEmpty(strLIZIZ)) {
                strLIZIZ = C631990Ojq.LIZIZ(str, "passport_csrf_token_default");
            }
            if (!TextUtils.isEmpty(strLIZIZ)) {
                i = 1;
            } else {
                C0VRS.LIZIZ();
                strLIZIZ = C0VRS.LIZJ;
                if (!TextUtils.isEmpty(strLIZIZ)) {
                    i = -2;
                } else {
                    i = 0;
                }
            }
            Pair pair = new Pair(Integer.valueOf(i), strLIZIZ);
            this.LJIIIIZZ = ((Integer) pair.first).intValue();
            String str2 = (String) pair.second;
            if (!TextUtils.isEmpty(str2)) {
                list.add(new C0VTE("x-tt-passport-csrf-token", str2));
                C0VRS.LIZ(str2);
            } else {
                C0VRS.LIZIZ();
                C0VYC.LIZ("BaseAccountApi", String.format("Csrf token is empty: csrf_token_status=%s", Boolean.valueOf(true ^ TextUtils.isEmpty(C0VRS.LIZJ))));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.im.BaseAccountApi", "addCsrfToken", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C0VRO(Context context, C801210VOi c801210VOi, AbsApiCall absApiCall) {
        this.LIZ = context.getApplicationContext();
        this.LIZIZ = c801210VOi;
        this.LJ = absApiCall;
        if (absApiCall != null) {
            absApiCall.attachController(this);
        }
        C801250VOm c801250VOm = new C801250VOm(c801210VOi);
        this.LIZJ = c801250VOm;
        this.LJFF = new C0VRQ(c801210VOi, c801250VOm);
    }

    public final boolean LJIIJ(String str, JSONObject jSONObject, JSONObject jSONObject2) {
        if (!"success".equals(str)) {
            if ("error".equals(str) || BgAudioManagerClient.API_CALLBACK_EXCEPTION.equals(str)) {
                if (jSONObject2 != null || (jSONObject2 = jSONObject) != null) {
                    if (jSONObject2.has("error_code")) {
                        C801250VOm c801250VOm = this.LIZJ;
                        c801250VOm.LIZIZ = jSONObject2.optInt("error_code", c801250VOm.LIZIZ);
                    } else if (jSONObject2.has("code")) {
                        C801250VOm c801250VOm2 = this.LIZJ;
                        c801250VOm2.LIZIZ = jSONObject2.optInt("code", c801250VOm2.LIZIZ);
                    }
                    this.LIZJ.LIZJ = jSONObject2.optString(MiPushMessage.KEY_DESC);
                    C801250VOm c801250VOm3 = this.LIZJ;
                    c801250VOm3.LJ = c801250VOm3.LIZJ;
                    jSONObject2.optString("verify_center_decision_conf");
                    this.LIZJ.LJI = jSONObject2.optString("verify_center_secondary_decision_conf");
                    LJII(jSONObject2, jSONObject);
                    return false;
                }
                return false;
            }
            return false;
        }
        if (jSONObject2 != null) {
            LJIIIZ(jSONObject, jSONObject2);
            return true;
        }
        return true;
    }
}
