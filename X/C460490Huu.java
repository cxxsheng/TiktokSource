package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.unionpay.UPPayWapActivity;
import com.unionpay.utils.UPUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Huu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460490Huu {
    public static String LIZ = null;
    public static String LIZIZ = null;
    public static String LIZJ = null;
    public static String LIZLLL = null;
    public static String LJ = "";
    public static String LJFF = "";
    public static String LJI = "";
    public static String LJII = "";
    public static boolean LJIIIIZZ = false;
    public static WeakReference LJIIIZ = null;
    public static String LJIIJ = "";
    public static String LJIIJJI = null;
    public static String LJIIL = null;
    public static String LJIILIIL = "";
    public static int LJIILJJIL = 0;
    public static boolean LJIILL = false;
    public static boolean LJIILLIIL = false;
    public static C460450Huq LJIIZILJ = null;
    public static Handler LJIJ = null;
    public static String LJIJI = "[{\"package_info\":[{\"schema\":\"com.unionpay\",\"sign\":\"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\":101,\"version\":\".*\"}],\"sort\":100,\"type\":\"app\"}]";
    public static String LJIJJ = "[{\"package_info\": [{\"schema\": \"com.unionpay.tsmservice\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 102,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[2-9].*|^01\\\\.00\\\\.1[012789].*|^01\\\\.00\\\\.0[8-9].*\"},{\"schema\": \"com.unionpay.tsmservice.mi\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 103,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[1-9].*|^01\\\\.00\\\\.0[8-9].*\"}],\"sort\": 100,\"type\": \"app\"}]";
    public static String LJIJJLI = "[{\"package_info\": [{\"schema\": \"com.huawei.wallet\",\"sign\": \"9095F915D6C143A41CE029209AFECB87AB481DDD\",\"sort\": 101,\"version\": \"([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\"},{\"schema\": \"com.huawei.wallet\",\"sign\": \"059e2480adf8c1c5b3d9ec007645ccfc442a23c5\",\"sort\": 102,\"version\": \"([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\\\\.([0-9]\\\\d*)\"},{\"schema\": \"com.unionpay.tsmservice\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 103,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[2-9].*|^01\\\\.00\\\\.1[012789].*|^01\\\\.00\\\\.0[8-9].*\"},{\"schema\": \"com.unionpay.tsmservice.mi\",\"sign\": \"536C79B93ACFBEA950AE365D8CE1AEF91FEA9535\",\"sort\": 104,\"version\": \"^[1-9].*|^0[2-9].*|^01\\\\.[1-9].*|^01\\\\.0[1-9].*|^01\\\\.00\\\\.[1-9].*|^01\\\\.00\\\\.0[8-9].*\"}],\"sort\": 100,\"type\": \"app\"}]";
    public static JSONArray LJIL;
    public static final C460500Huv LJJ = new Handler.Callback() { // from class: X.0Huv
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                LIZ(message);
                StackCarrier.restore();
                return true;
            } catch (Throwable th) {
                StackCarrier.restore();
                throw th;
            }
        }

        public static void LIZ(Message message) throws JSONException, NumberFormatException {
            int i;
            String str;
            String strLIZJ;
            String str2 = "0";
            switch (message.what) {
                case 1001:
                    C460490Huu.LJIILL = true;
                    C460490Huu.LIZJ(C460490Huu.LJIIIIZZ(), C460490Huu.LJIL, C460490Huu.LJIILJJIL);
                    break;
                case 1002:
                    try {
                        if (message.obj != null) {
                            JSONObject jSONObject = new JSONObject((String) message.obj);
                            String strLIZIZ = C0H4G.LIZIZ(jSONObject, "sign");
                            try {
                                i = Integer.parseInt(C460490Huu.LJIILIIL);
                            } catch (Exception unused) {
                                i = 0;
                            }
                            String str3 = new String(Base64.decode(JSONObjectProtectorUtils.getString(jSONObject, "configs"), 2));
                            String str4 = "";
                            if (!jSONObject.has("sePayConf")) {
                                str = "";
                            } else {
                                str = new String(Base64.decode(JSONObjectProtectorUtils.getString(jSONObject, "sePayConf"), 2));
                            }
                            if (!TextUtils.isEmpty(str)) {
                                str4 = str;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str3);
                            sb.append(str4);
                            sb.append(C460490Huu.LJIIJ);
                            String strLJ = C460410Hum.LJ(UPUtils.LIZIZ(StringBuilderCache.release(sb)));
                            try {
                                strLIZJ = UPUtils.LIZJ(UPUtils.forConfig(i, strLIZIZ));
                            } catch (Throwable th) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                strLIZJ = null;
                            }
                            if (!TextUtils.isEmpty(strLIZJ) && strLIZJ.equals(strLJ)) {
                                UPUtils.LIZLLL(C460490Huu.LJIIIIZZ(), (String) message.obj, "configs" + C460490Huu.LJI);
                                UPUtils.LIZLLL(C460490Huu.LJIIIIZZ(), C460490Huu.LJIILIIL, "mode" + C460490Huu.LJI);
                                UPUtils.LIZLLL(C460490Huu.LJIIIIZZ(), C460490Huu.LJIIJ, "or" + C460490Huu.LJI);
                                if (!TextUtils.isEmpty(C460490Huu.LJ)) {
                                    UPUtils.LIZLLL(C460490Huu.LJIIIIZZ(), str4, "se_configs" + C460490Huu.LJ);
                                }
                                if (!C460490Huu.LJIILL) {
                                    C460490Huu.LJIL = C460490Huu.LJFF(new JSONArray(str3));
                                    C460490Huu.LJII(str4);
                                }
                            }
                        }
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (C460490Huu.LJIILL) {
                    }
                    C460490Huu.LIZJ(C460490Huu.LJIIIIZZ(), C460490Huu.LJIL, C460490Huu.LJIILJJIL);
                    break;
                case 1003:
                    QmiHandler.removeMessages2(C460490Huu.LJIJ, 1004);
                    try {
                        Object obj = message.obj;
                        if (obj instanceof Integer) {
                            if (((Integer) obj).intValue() == 1) {
                                str2 = ProfileManager.VERSION;
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    if (C460490Huu.LJIILLIIL) {
                    }
                    C460490Huu.LJI(str2);
                    break;
                case 1004:
                    C460490Huu.LJIILLIIL = true;
                    C460490Huu.LJI(str2);
                    break;
            }
        }
    };

    public static void LIZLLL(Bundle bundle, String str, String str2) {
        if (str == null || str.trim().length() <= 0) {
            return;
        }
        if (str.trim().charAt(0) != '<') {
            bundle.putString("ex_mode", str2);
        } else if (str2 == null || !str2.trim().equalsIgnoreCase("00")) {
            bundle.putBoolean("UseTestMode", true);
        } else {
            bundle.putBoolean("UseTestMode", false);
        }
    }

    public static void LJ(String str, String str2) throws JSONException, NumberFormatException {
        int i;
        Bundle bundle = new Bundle();
        if (!"link".equals(str2)) {
            LIZLLL(bundle, LJIIJ, LJIILIIL);
            bundle.putString("SpId", LJIIJJI);
            bundle.putString("SysProvide", LJIIL);
            try {
                i = Integer.parseInt(LJIILIIL);
            } catch (Exception unused) {
                i = 0;
            }
            if ("wcd".equals(str2)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("os", "android");
                    jSONObject.put("tn", LJIIJ);
                    bundle.putString("paydata", UPUtils.LJ(i, C460410Hum.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject))));
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                bundle.putString("paydata", UPUtils.LJ(i, C460410Hum.LJ(LJIIJ)));
            }
            bundle.putString("pay_tn", LJIIJ);
        }
        bundle.putString("magic_data", "949A1CC");
        bundle.putString("wapurl", str);
        bundle.putString("actionType", str2);
        try {
            Context contextLJIIIIZZ = LJIIIIZZ();
            if (contextLJIIIIZZ != null) {
                Intent intent = new Intent();
                intent.putExtras(bundle);
                intent.setClass(contextLJIIIIZZ, UPPayWapActivity.class);
                if (contextLJIIIIZZ instanceof Activity) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult((Activity) contextLJIIIIZZ, intent, 10);
                } else {
                    intent.addFlags(268435456);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(contextLJIIIIZZ, intent);
                }
            }
        } catch (Exception unused2) {
        }
    }

    public static JSONArray LJFF(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                arrayList.add(jSONArray.optJSONObject(i));
            }
        }
        Collections.sort(arrayList, new Comparator() { // from class: X.0FzS
            public final String a;

            {
                this.a = "";
                this.a = "sort";
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                long jOptLong = ((JSONObject) obj).optLong(this.a);
                long jOptLong2 = ((JSONObject) obj2).optLong(this.a);
                if (jOptLong < jOptLong2) {
                    return -1;
                }
                return jOptLong > jOptLong2 ? 1 : 0;
            }
        });
        JSONArray jSONArray2 = new JSONArray();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            jSONArray2.put(arrayList.get(i2));
        }
        return jSONArray2;
    }

    public static void LJII(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            LIZ = JSONObjectProtectorUtils.getString(jSONObject, "titleLogo");
            LIZIZ = JSONObjectProtectorUtils.getString(jSONObject, "loadingLogo");
            LIZJ = JSONObjectProtectorUtils.getString(jSONObject, "backGroundColor");
            LIZLLL = JSONObjectProtectorUtils.getString(jSONObject, "textColor");
        } catch (Exception unused) {
        }
    }

    public static Context LJIIIIZZ() {
        WeakReference weakReference = LJIIIZ;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public static void LJI(String str) throws JSONException, NumberFormatException {
        int i;
        String strLIZJ;
        try {
            i = Integer.parseInt(LJIILIIL);
        } catch (Exception unused) {
            i = 0;
        }
        try {
            strLIZJ = UPUtils.LIZJ(UPUtils.forUrl(i, true));
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            strLIZJ = null;
        }
        LJIIZILJ = new C460450Huq(strLIZJ);
        String strLIZIZ = LIZIZ(LJIIIIZZ(), str, false);
        C460450Huq c460450Huq = LJIIZILJ;
        c460450Huq.getClass();
        if (strLIZIZ != null) {
            strLIZIZ.getBytes();
            c460450Huq.LIZIZ = strLIZIZ;
        }
        if (LJIJ == null) {
            TransmitHandler transmitHandler = new TransmitHandler(LJJ);
            QmiHandler.setName2(transmitHandler, "UPPayAssistEx_c_W");
            LJIJ = transmitHandler;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().execute(new Runnable() { // from class: X.0Hur
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C460490Huu.LJIJ.sendEmptyMessageDelayed(1001, 800L);
                    C460430Huo c460430Huo = new C460430Huo(C460490Huu.LJIIZILJ, C460410Hum.LIZ(C460490Huu.LJIIIIZZ()));
                    c460430Huo.LIZ();
                    String str2 = c460430Huo.LIZ;
                    Handler handler = C460490Huu.LJIJ;
                    if (handler != null) {
                        Message messageObtainMessage = handler.obtainMessage();
                        messageObtainMessage.what = 1002;
                        messageObtainMessage.obj = str2;
                        QmiHandler.removeMessages2(C460490Huu.LJIJ, 1001);
                        C460490Huu.LJIJ.sendMessage(messageObtainMessage);
                    }
                } catch (Exception unused2) {
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da A[Catch: Exception -> 0x017b, TryCatch #2 {Exception -> 0x017b, blocks: (B:28:0x0081, B:31:0x0097, B:33:0x00a7, B:35:0x00ad, B:36:0x00b5, B:38:0x00da, B:39:0x00de, B:41:0x00eb, B:43:0x00f5, B:44:0x00fb, B:47:0x0110, B:58:0x0143, B:65:0x015d, B:67:0x0173, B:68:0x0177), top: B:105:0x0081, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00eb A[Catch: Exception -> 0x017b, TryCatch #2 {Exception -> 0x017b, blocks: (B:28:0x0081, B:31:0x0097, B:33:0x00a7, B:35:0x00ad, B:36:0x00b5, B:38:0x00da, B:39:0x00de, B:41:0x00eb, B:43:0x00f5, B:44:0x00fb, B:47:0x0110, B:58:0x0143, B:65:0x015d, B:67:0x0173, B:68:0x0177), top: B:105:0x0081, outer: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(android.content.Context r13, java.lang.String r14, boolean r15) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460490Huu.LIZIZ(android.content.Context, java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(android.content.Context r14, org.json.JSONArray r15, int r16) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460490Huu.LIZJ(android.content.Context, org.json.JSONArray, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r5, int r6, java.lang.String r7, java.lang.String r8) throws org.json.JSONException {
        /*
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r1 = "v"
            java.lang.String r0 = "1.5"
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r1 = "os_name"
            java.lang.String r0 = "android"
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L94
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> L94
            if (r0 != 0) goto L29
            java.lang.String r1 = "tn"
            java.lang.String r0 = X.C460410Hum.LJ(r7)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = com.unionpay.utils.UPUtils.LJ(r6, r0)     // Catch: java.lang.Exception -> L94
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L94
        L29:
            java.lang.String r1 = "terminal_version"
            java.lang.String r0 = "3.5.15"
            r3.put(r1, r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r2 = "os_version"
            java.lang.String r1 = android.os.Build.VERSION.RELEASE     // Catch: java.lang.Exception -> L83
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L83
            java.lang.String r4 = ""
            if (r0 != 0) goto L3f
            goto L41
        L3f:
            r0 = r4
            goto L45
        L41:
            java.lang.String r0 = r1.trim()     // Catch: java.lang.Exception -> L83
        L45:
            r3.put(r2, r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r2 = "device_model"
            java.lang.String r1 = android.os.Build.MODEL     // Catch: java.lang.Exception -> L83
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L83
            if (r0 != 0) goto L6e
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Exception -> L83
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L83
            if (r0 != 0) goto L6e
            java.lang.String r0 = " "
            java.lang.String r0 = r1.replace(r0, r4)     // Catch: java.lang.Exception -> L83
        L62:
            r3.put(r2, r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r2 = "app_version"
            if (r5 == 0) goto L7f
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L83
            goto L70
        L6e:
            r0 = r4
            goto L62
        L70:
            if (r0 != 0) goto L7f
            android.content.pm.PackageManager r1 = r5.getPackageManager()     // Catch: java.lang.Exception -> L7f
            r0 = 0
            android.content.pm.PackageInfo r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r8, r0)     // Catch: java.lang.Exception -> L7f
            if (r0 == 0) goto L7f
            java.lang.String r4 = r0.versionName     // Catch: java.lang.Exception -> L7f
        L7f:
            r3.put(r2, r4)     // Catch: java.lang.Exception -> L83
            goto L87
        L83:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Exception -> L94
        L87:
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> L94
            if (r0 != 0) goto L98
            java.lang.String r0 = "package_name"
            r3.put(r0, r8)     // Catch: java.lang.Exception -> L94
            goto L98
        L94:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L98:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C460490Huu.LIZ(android.content.Context, int, java.lang.String, java.lang.String):java.lang.String");
    }
}
