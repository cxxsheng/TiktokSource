package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.twiceverify.TwiceVerifyActivity;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* renamed from: X.0VXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C803570VXk {
    public static volatile C803570VXk LIZIZ;
    public static final AtomicInteger LIZJ = new AtomicInteger(0);
    public final Map<Integer, C803590VXm> LIZ = new ConcurrentHashMap();

    public static C803570VXk LIZJ() {
        if (LIZIZ == null) {
            synchronized (C803570VXk.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C803570VXk();
                }
            }
        }
        return LIZIZ;
    }

    public final C803590VXm LIZIZ(int i) {
        C803590VXm c803590VXm = (C803590VXm) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i));
        if (c803590VXm == null && i <= 0) {
            for (int i2 = LIZJ.get(); i2 > 0; i2--) {
                c803590VXm = (C803590VXm) ((ConcurrentHashMap) this.LIZ).get(Integer.valueOf(i2));
                if (c803590VXm != null) {
                    break;
                }
            }
        }
        return c803590VXm;
    }

    public final void LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTwiceVerifyError, afid=");
        sb.append(i);
        C803580VXl.LIZIZ("TwiceVerifyManager", StringBuilderCache.release(sb));
        C803590VXm c803590VXmLIZIZ = LIZIZ(i);
        if (c803590VXmLIZIZ == null) {
            return;
        }
        C06SW c06sw = c803590VXmLIZIZ.LIZIZ;
        LJI(c803590VXmLIZIZ);
        if (c06sw != null) {
            c06sw.onFail();
        }
    }

    public final void LJI(C803590VXm c803590VXm) {
        if (c803590VXm == null) {
            C803580VXl.LIZIZ("TwiceVerifyManager", "resetStatus entity is null");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetStatus ");
        sb.append(c803590VXm.LIZ);
        C803580VXl.LIZIZ("TwiceVerifyManager", StringBuilderCache.release(sb));
        ((ConcurrentHashMap) this.LIZ).remove(Integer.valueOf(c803590VXm.LIZ));
    }

    public final boolean LJFF(C803590VXm c803590VXm) {
        Activity activityLIZIZ;
        if (c803590VXm == null) {
            return false;
        }
        JSONObject jSONObject = c803590VXm.LIZJ;
        String strOptString = jSONObject.optString("schema");
        String strOptString2 = jSONObject.optString("url");
        c803590VXm.LIZLLL = jSONObject.optJSONObject("biz_params");
        try {
            activityLIZIZ = C804190VZu.LIZIZ();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.ac.twi1.twi3", "realStartTwiceVerify", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (activityLIZIZ != null) {
            boolean zIsFinishing = activityLIZIZ.isFinishing();
            Context applicationContext = activityLIZIZ;
            if (zIsFinishing) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startTwiceVerify, ");
                sb.append(activityLIZIZ.getLocalClassName());
                sb.append(" is finish, use applicationContext");
                C803580VXl.LIZIZ("TwiceVerifyManager", StringBuilderCache.release(sb));
                applicationContext = activityLIZIZ.getApplicationContext();
            }
            C803580VXl.LIZ("TwiceVerifyManager", "startTwiceVerify, startIntent");
            TwiceVerifyActivity.LIZIZ(applicationContext, strOptString, strOptString2, c803590VXm.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            return true;
        }
        C803580VXl.LIZIZ("TwiceVerifyManager", "startTwiceVerify, activity is null");
        LJI(c803590VXm);
        return false;
    }

    public static JSONObject LJ(String str, JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.has("data")) {
            return jSONObject.optJSONObject("data");
        }
        try {
            return new JSONObject(str).optJSONObject("data");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.twi1.twi3", "pad", "java/lang/Exception", ProfileManager.VERSION);
            C803580VXl.LIZJ(6, "TwiceVerifyManager", "", e);
            return null;
        }
    }

    public final boolean LJII(JSONObject jSONObject, C06SW c06sw) {
        String strOptString;
        String string;
        String string2;
        String strOptString2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTwiceVerify ");
        sb.append(jSONObject);
        C803580VXl.LIZIZ("TwiceVerifyManager", StringBuilderCache.release(sb));
        if (jSONObject == null) {
            return false;
        }
        int iAddAndGet = LIZJ.addAndGet(1);
        C803590VXm c803590VXm = new C803590VXm();
        c803590VXm.LIZIZ = c06sw;
        c803590VXm.LIZJ = jSONObject;
        c803590VXm.LIZ = iAddAndGet;
        ((ConcurrentHashMap) this.LIZ).put(Integer.valueOf(iAddAndGet), c803590VXm);
        String strOptString3 = jSONObject.optString("schema");
        String strOptString4 = jSONObject.optString("url");
        if (!TextUtils.isEmpty(strOptString3) && !TextUtils.isEmpty(strOptString4)) {
            boolean zEqualsIgnoreCase = "dialog_verify".equalsIgnoreCase(jSONObject.optString("account_flow", ""));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("dialog_params");
            if (jSONObjectOptJSONObject != null) {
                strOptString2 = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
                strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_DESC);
                string2 = jSONObjectOptJSONObject.optString("confirm_btn_text");
                string = jSONObjectOptJSONObject.optString("cancel_btn_text");
            } else {
                strOptString = null;
                string = null;
                string2 = null;
                strOptString2 = null;
            }
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString(MiPushMessage.KEY_DESC);
            }
            if (TextUtils.isEmpty(string2)) {
                string2 = TTAccountInit.LIZIZ().getString(R.string.__res_0x7f1101b7);
            }
            if (TextUtils.isEmpty(string)) {
                string = TTAccountInit.LIZIZ().getString(R.string.__res_0x7f1101b6);
            }
            if (zEqualsIgnoreCase) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TwiceVerifyManager_startTwiceVerify");
                transmitHandler.post(new C0VP2(this, strOptString2, strOptString, string, c06sw, string2, c803590VXm));
                return true;
            }
            return LJFF(c803590VXm);
        }
        C803580VXl.LIZIZ("TwiceVerifyManager", "startTwiceVerify, schema or url is empty, return");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0059 A[PHI: r3
      0x0059: PHI (r3v1 org.json.JSONObject) = (r3v0 org.json.JSONObject), (r3v2 org.json.JSONObject), (r3v2 org.json.JSONObject) binds: [B:27:0x003e, B:30:0x004f, B:32:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(int r5, java.lang.String r6, java.lang.String r7, org.json.JSONObject r8, boolean r9) {
        /*
            com.ss.android.TTAccountConfig r0 = com.ss.android.account.TTAccountInit.LIZIZ
            r4 = 0
            if (r0 != 0) goto L6
            return r4
        L6:
            X.0VP8 r0 = r0.LJFF()
            if (r0 == 0) goto L13
            boolean r0 = r0.LIZ(r5)
            if (r0 != 0) goto L13
            return r4
        L13:
            r0 = 2046(0x7fe, float:2.867E-42)
            if (r5 == r0) goto L3a
            r0 = 2139(0x85b, float:2.997E-42)
            if (r5 == r0) goto L3a
            r0 = 2148(0x864, float:3.01E-42)
            if (r5 == r0) goto L3a
            r0 = 4023(0xfb7, float:5.637E-42)
            if (r5 == r0) goto L3a
            if (r9 != 0) goto L33
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L40
            java.lang.String r0 = "/passport/"
            boolean r0 = r6.startsWith(r0)
            if (r0 == 0) goto L40
        L33:
            org.json.JSONObject r3 = LJ(r7, r8)
            if (r3 != 0) goto L41
            return r4
        L3a:
            org.json.JSONObject r3 = LJ(r7, r8)
            if (r3 != 0) goto L59
        L40:
            return r4
        L41:
            java.lang.String r1 = "account_flow"
            java.lang.String r0 = ""
            java.lang.String r1 = r3.optString(r1, r0)
            java.lang.String r0 = "verify"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L59
            java.lang.String r0 = "dialog_verify"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L40
        L59:
            java.lang.String r0 = "schema"
            java.lang.String r2 = r3.optString(r0)
            java.lang.String r0 = "url"
            java.lang.String r1 = r3.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L40
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L40
            r4 = 1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C803570VXk.LIZ(int, java.lang.String, java.lang.String, org.json.JSONObject, boolean):boolean");
    }
}
