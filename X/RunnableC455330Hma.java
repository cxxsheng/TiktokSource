package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC455330Hma implements Runnable {
    public static boolean E;
    public static boolean F;
    public static boolean G;
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public CallbackRunnable _d_p;
    public final Context a;
    public final JSONObject b;
    public final InterfaceC455320HmZ c;
    public final InterfaceC445790HTi d;
    public boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f1597m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f1598t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final long x;
    public final long y;
    public final boolean z;

    public static List LIZ(SubscriptionManager subscriptionManager) {
        if (HeliosOptimize.shouldSkip(102008, subscriptionManager)) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102008, subscriptionManager, objArr)) {
            return subscriptionManager.getActiveSubscriptionInfoList();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
        extraInfo.setHashTokenValue(-895136454);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102008, "android/telephony/SubscriptionManager", "getActiveSubscriptionInfoList", subscriptionManager, objArr, "java.util.List", extraInfo);
        return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : subscriptionManager.getActiveSubscriptionInfoList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x031a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x033c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x035f  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0377  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0473 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x05f1  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0676  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x06c5 A[Catch: all -> 0x074e, TryCatch #12 {all -> 0x074e, blocks: (B:326:0x068f, B:328:0x0693, B:330:0x069b, B:332:0x06ab, B:333:0x06af, B:335:0x06b9, B:345:0x06de, B:347:0x06e4, B:352:0x06f2, B:354:0x06fc, B:356:0x0702, B:357:0x0708, B:360:0x0710, B:362:0x071a, B:363:0x071f, B:365:0x0725, B:367:0x072d, B:369:0x0733, B:371:0x0741, B:350:0x06eb, B:339:0x06c5, B:341:0x06cf), top: B:466:0x068f }] */
    /* JADX WARN: Removed duplicated region for block: B:362:0x071a A[Catch: all -> 0x074e, TryCatch #12 {all -> 0x074e, blocks: (B:326:0x068f, B:328:0x0693, B:330:0x069b, B:332:0x06ab, B:333:0x06af, B:335:0x06b9, B:345:0x06de, B:347:0x06e4, B:352:0x06f2, B:354:0x06fc, B:356:0x0702, B:357:0x0708, B:360:0x0710, B:362:0x071a, B:363:0x071f, B:365:0x0725, B:367:0x072d, B:369:0x0733, B:371:0x0741, B:350:0x06eb, B:339:0x06c5, B:341:0x06cf), top: B:466:0x068f }] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0741 A[Catch: all -> 0x074e, TryCatch #12 {all -> 0x074e, blocks: (B:326:0x068f, B:328:0x0693, B:330:0x069b, B:332:0x06ab, B:333:0x06af, B:335:0x06b9, B:345:0x06de, B:347:0x06e4, B:352:0x06f2, B:354:0x06fc, B:356:0x0702, B:357:0x0708, B:360:0x0710, B:362:0x071a, B:363:0x071f, B:365:0x0725, B:367:0x072d, B:369:0x0733, B:371:0x0741, B:350:0x06eb, B:339:0x06c5, B:341:0x06cf), top: B:466:0x068f }] */
    /* JADX WARN: Removed duplicated region for block: B:372:0x074c  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x07e5 A[Catch: all -> 0x08a5, TryCatch #5 {all -> 0x08a5, blocks: (B:394:0x07d0, B:396:0x07e5, B:398:0x07eb, B:424:0x0893, B:400:0x07f4, B:402:0x07f8, B:404:0x0807, B:405:0x0809, B:407:0x080f, B:408:0x0811, B:411:0x0819, B:413:0x083c, B:414:0x0842, B:415:0x0848, B:417:0x084e, B:419:0x085e, B:421:0x087f, B:423:0x0885), top: B:453:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:400:0x07f4 A[Catch: all -> 0x08a5, TryCatch #5 {all -> 0x08a5, blocks: (B:394:0x07d0, B:396:0x07e5, B:398:0x07eb, B:424:0x0893, B:400:0x07f4, B:402:0x07f8, B:404:0x0807, B:405:0x0809, B:407:0x080f, B:408:0x0811, B:411:0x0819, B:413:0x083c, B:414:0x0842, B:415:0x0848, B:417:0x084e, B:419:0x085e, B:421:0x087f, B:423:0x0885), top: B:453:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:404:0x0807 A[Catch: all -> 0x08a5, TryCatch #5 {all -> 0x08a5, blocks: (B:394:0x07d0, B:396:0x07e5, B:398:0x07eb, B:424:0x0893, B:400:0x07f4, B:402:0x07f8, B:404:0x0807, B:405:0x0809, B:407:0x080f, B:408:0x0811, B:411:0x0819, B:413:0x083c, B:414:0x0842, B:415:0x0848, B:417:0x084e, B:419:0x085e, B:421:0x087f, B:423:0x0885), top: B:453:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x080f A[Catch: all -> 0x08a5, TryCatch #5 {all -> 0x08a5, blocks: (B:394:0x07d0, B:396:0x07e5, B:398:0x07eb, B:424:0x0893, B:400:0x07f4, B:402:0x07f8, B:404:0x0807, B:405:0x0809, B:407:0x080f, B:408:0x0811, B:411:0x0819, B:413:0x083c, B:414:0x0842, B:415:0x0848, B:417:0x084e, B:419:0x085e, B:421:0x087f, B:423:0x0885), top: B:453:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0817  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x083c A[Catch: all -> 0x08a5, TryCatch #5 {all -> 0x08a5, blocks: (B:394:0x07d0, B:396:0x07e5, B:398:0x07eb, B:424:0x0893, B:400:0x07f4, B:402:0x07f8, B:404:0x0807, B:405:0x0809, B:407:0x080f, B:408:0x0811, B:411:0x0819, B:413:0x083c, B:414:0x0842, B:415:0x0848, B:417:0x084e, B:419:0x085e, B:421:0x087f, B:423:0x0885), top: B:453:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0842 A[Catch: all -> 0x08a5, TryCatch #5 {all -> 0x08a5, blocks: (B:394:0x07d0, B:396:0x07e5, B:398:0x07eb, B:424:0x0893, B:400:0x07f4, B:402:0x07f8, B:404:0x0807, B:405:0x0809, B:407:0x080f, B:408:0x0811, B:411:0x0819, B:413:0x083c, B:414:0x0842, B:415:0x0848, B:417:0x084e, B:419:0x085e, B:421:0x087f, B:423:0x0885), top: B:453:0x07d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:434:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x068f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x03fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0175 A[Catch: all -> 0x01c7, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x01c7, blocks: (B:63:0x0164, B:69:0x0175), top: B:454:0x0164 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0186 A[Catch: all -> 0x01c1, TRY_ENTER, TryCatch #0 {all -> 0x01c1, blocks: (B:76:0x018a, B:77:0x0191, B:79:0x0197, B:80:0x019b, B:82:0x01a1, B:84:0x01b1, B:85:0x01ba, B:75:0x0186), top: B:443:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0197 A[Catch: all -> 0x01c1, TryCatch #0 {all -> 0x01c1, blocks: (B:76:0x018a, B:77:0x0191, B:79:0x0197, B:80:0x019b, B:82:0x01a1, B:84:0x01b1, B:85:0x01ba, B:75:0x0186), top: B:443:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0046  */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.0FtA] */
    /* JADX WARN: Type inference failed for: r1v64, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v76, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC455330Hma.run():void");
    }

    static {
        new AtomicBoolean(false);
    }

    public final JSONArray LIZJ() throws JSONException {
        String[] strArr;
        List<SubscriptionInfo> listLIZ;
        JSONArray jSONArray = new JSONArray();
        if (this.a == null) {
            strArr = new String[0];
        } else {
            strArr = null;
            try {
                InterfaceC455020Hm5 interfaceC455020Hm5 = (InterfaceC455020Hm5) C455610Hn2.LIZ(InterfaceC455020Hm5.class);
                SubscriptionManager subscriptionManagerFrom = SubscriptionManager.from(this.a);
                if (interfaceC455020Hm5 != null) {
                    listLIZ = interfaceC455020Hm5.LIZIZ(subscriptionManagerFrom);
                } else {
                    listLIZ = LIZ(subscriptionManagerFrom);
                }
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    strArr = new String[listLIZ.size()];
                    for (int i = 0; i < listLIZ.size(); i++) {
                        if (interfaceC455020Hm5 != null) {
                            strArr[i] = interfaceC455020Hm5.LIZ(listLIZ.get(i));
                        } else {
                            strArr[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getIccId(listLIZ.get(i));
                        }
                    }
                } else {
                    strArr = new String[0];
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.DeviceInfoCollector", "gsim1ser4num", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        if (strArr == null) {
            return jSONArray;
        }
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("simSerialNumber", str);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.use88.dat.dev32.DeviceInfoCollector", "getSimSerialJsonArray", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static boolean LIZLLL(Context context) {
        if (context != null) {
            if (!C455010Hm4.LJIIIIZZ(context, "com.android.vending")) {
                return false;
            }
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), "com.android.vending", ViewCompat.MEASURED_STATE_TOO_SMALL).applicationInfo.enabled;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.DeviceInfoCollector", "isEnableGoogleService", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return true;
            }
        }
        return true;
    }

    public final void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        try {
            if (jSONObject.optJSONArray("appList") != null && this.p) {
                List<PackageInfo> listLJFF = C455010Hm4.LJFF(this.a, G);
                List<PackageInfo> listLJI = C455010Hm4.LJI(this.a);
                if (listLJFF != null && listLJFF.size() == ((ArrayList) listLJI).size()) {
                    C455040Hm7.LIZ(jSONObject2, "api_is_same_as_command", 1);
                } else {
                    C455040Hm7.LIZ(jSONObject2, "api_is_same_as_command", 0);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.DeviceInfoCollector", "compareObtainAppListMethod", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x036f A[Catch: all -> 0x038c, TryCatch #6 {all -> 0x038c, blocks: (B:136:0x0367, B:138:0x036f, B:140:0x037d), top: B:207:0x0367 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x039d A[Catch: all -> 0x03d8, TryCatch #13 {all -> 0x03d8, blocks: (B:143:0x0394, B:145:0x039d, B:147:0x03a3, B:148:0x03a9, B:150:0x03af, B:152:0x03b5, B:154:0x03c3, B:155:0x03d1, B:156:0x03d4), top: B:221:0x0394 }] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03e9 A[Catch: all -> 0x0407, TryCatch #2 {all -> 0x0407, blocks: (B:159:0x03e0, B:161:0x03e9, B:163:0x03f8), top: B:199:0x03e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0443 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v1, types: [org.json.JSONArray] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10, types: [int] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(android.content.Context r26, org.json.JSONObject r27, X.InterfaceC455320HmZ r28) {
        /*
            Method dump skipped, instructions count: 1235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC455330Hma.LJ(android.content.Context, org.json.JSONObject, X.0HmZ):boolean");
    }

    public RunnableC455330Hma(Context context, C455280HmV c455280HmV, InterfaceC445790HTi interfaceC445790HTi, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        this.a = context;
        this.d = interfaceC445790HTi;
        this.b = jSONObject;
        this.c = c455280HmV;
        if (jSONObject.optInt("collect_app", 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
        if (jSONObject.optInt("forbid_collect_applist_background", 1) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.g = z2;
        if (jSONObject.optInt("collect_recent_app", 1) > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.h = z3;
        if (jSONObject.optInt("forbid_coll_when_ins_gp", 1) > 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.i = z4;
        if (jSONObject.optInt("forbid_coll_when_enable_gps", 0) > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.j = z5;
        if (jSONObject.optInt("forbid_collect_recent_app_when_install_gp", 1) > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.k = z6;
        if (jSONObject.optInt("forbid_collect_recent_app_when_enable_gps", 0) > 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.l = z7;
        if (jSONObject.optInt("can_try_collect_with_command_line", 0) > 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.f1597m = z8;
        if (jSONObject.optInt("can_try_collect_with_scheme_check", 0) > 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.n = z9;
        if (jSONObject.optInt("enable_diff_before_upload_app_list", 1) > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        E = z10;
        if (jSONObject.optInt("enable_check_upload_success_before_diff", 0) > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        F = z11;
        if (jSONObject.optInt("enable_use_cache", 0) > 0) {
            z12 = true;
        } else {
            z12 = false;
        }
        this.o = z12;
        if (jSONObject.optInt("enable_compare_api_and_shell", 0) > 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        this.p = z13;
        if (jSONObject.optInt("enable_collect_with_api", 1) > 0) {
            z14 = true;
        } else {
            z14 = false;
        }
        G = z14;
        if (jSONObject.optInt("collect_font", 0) > 0) {
            z15 = true;
        } else {
            z15 = false;
        }
        this.q = z15;
        if (jSONObject.optInt("collect_font_bitmap", 0) > 0) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.r = z16;
        if (jSONObject.optInt("collect_theme", 0) > 0) {
            z17 = true;
        } else {
            z17 = false;
        }
        this.s = z17;
        if (jSONObject.optInt("collect_theme_bitmap", 0) > 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        this.f1598t = z18;
        this.u = jSONObject.optInt("applist_legal_size", 5);
        if (jSONObject.optInt("is_collect_icon_location", 0) > 0) {
            z19 = true;
        } else {
            z19 = false;
        }
        this.v = z19;
        if (jSONObject.optInt("collect_device_settings_info", 0) > 0) {
            z20 = true;
        } else {
            z20 = false;
        }
        this.w = z20;
        this.x = jSONObject.optLong("c_uuid_first_interval", -1L);
        this.y = jSONObject.optLong("c_uuid_interval", TimeUnit.DAYS.toMillis(7L));
        if (jSONObject.optInt("forbid_coll_without_permission", 1) > 0) {
            z21 = true;
        } else {
            z21 = false;
        }
        this.z = z21;
        if (jSONObject.optInt("enable_collect_app_location_info", 0) > 0) {
            z22 = true;
        } else {
            z22 = false;
        }
        this.A = z22;
        if (jSONObject.optInt("is_collect_all_app_location_info", 0) > 0) {
            z23 = true;
        } else {
            z23 = false;
        }
        this.B = z23;
        if (jSONObject.optInt("collect_sim_serial", 1) > 0) {
            z24 = true;
        } else {
            z24 = false;
        }
        this.C = z24;
        this.D = jSONObject.optInt("collect_app_more_info", 1) > 0;
    }
}
