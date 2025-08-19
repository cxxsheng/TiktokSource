package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TimeZone;
import org.json.JSONObject;

/* renamed from: X.0IAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466250IAa {
    public static volatile long LIZ;
    public static boolean LIZIZ;

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0IBh] */
    public static void LIZIZ(final Context context, final String[] strArr, final boolean z, boolean z2) {
        if (z2 && LIZIZ) {
            return;
        }
        final boolean z3 = !LIZIZ;
        final ?? r6 = new InterfaceC466610IBk() { // from class: X.0IBh
        };
        ThreadMethodProxy.start(new TransmitThread(context, strArr, z, z3, r6) { // from class: X.0I9z
            public CallbackRunnable _d_p;
            public final InterfaceC466610IBk u;
            public final boolean v;
            public final Context w;
            public final String[] x;
            public final long y = System.currentTimeMillis();
            public final SharedPreferences z;

            @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay((IContextGetter) this);
                    LIZLLL();
                } finally {
                    StackCarrier.restore((IContextGetter) this);
                }
            }

            public final void LIZLLL() {
                boolean z4;
                String str;
                C0IA4 c0ia4 = C466420IAr.LIZ().LIZIZ;
                c0ia4.getClass();
                c0ia4.LIZ = System.currentTimeMillis();
                if (C466250IAa.LIZ <= 0) {
                    C466250IAa.LIZ = this.y;
                }
                Context context2 = this.w;
                String[] strArr2 = this.x;
                final boolean z5 = this.v;
                try {
                    DeviceRegisterManager.isTouristMode();
                    StringBuilder sb = new StringBuilder();
                    try {
                        float rawOffset = (TimeZone.getDefault().getRawOffset() * 1.0f) / 3600000.0f;
                        if (rawOffset < -12.0f) {
                            rawOffset = -12.0f;
                        } else if (rawOffset > 12.0f) {
                            rawOffset = 12.0f;
                        }
                        if (DeviceRegisterManager.isEnableTimezoneOpt()) {
                            rawOffset = C466400IAp.LIZ();
                        }
                        C466250IAa.LIZ(sb, "timezone", rawOffset + "", false);
                        DeviceRegisterManager.getAppTraitCallback();
                        String str2 = C466210I9w.LJIJI;
                        if (!TextUtils.isEmpty(str2)) {
                            C466250IAa.LIZ(sb, "package", str2, true);
                            C466250IAa.LIZ(sb, "real_package_name", context2.getPackageName(), true);
                        }
                        C466250IAa.LIZ(sb, "carrier", C453330HjM.LJIIJ(context2), true);
                        C466250IAa.LIZ(sb, "mcc_mnc", C453330HjM.LJIILJJIL(context2), true);
                        C466250IAa.LIZ(sb, "sim_region", C453330HjM.LJIJI(context2), true);
                        C466250IAa.LIZ(sb, "custom_bt", String.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()), true);
                        if (!C466210I9w.LJIILLIIL) {
                            C465900I8r.LIZIZ(context2, sb);
                        }
                        C466250IAa.LIZ(sb, "app_version_minor", DeviceRegisterManager.getAppVersionMinor(), true);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.com.act8.ActiveUser", "activeUser", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    NetUtil.putCommonParamsWithLevel(linkedHashMap, true, Level.L0);
                    for (String str3 : strArr2) {
                        StringBuilder sb2 = new StringBuilder(str3);
                        sb2.append(sb.toString());
                        NetUtil.activePutCommonParams(sb2, linkedHashMap);
                        String string = sb2.toString();
                        String requestId = DeviceRegisterManager.getRequestId();
                        try {
                            if (!TextUtils.isEmpty("req_id")) {
                                string = Uri.parse(string).buildUpon().appendQueryParameter("req_id", requestId).build().toString();
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.com.act8.ActiveUser", "addQuery", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        C21655719iK.LIZLLL("request : " + string);
                        HashMap map = new HashMap();
                        try {
                            Pair<String, String> pairBuildBDNetworkTag = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.common.active.ActiveUser$1
                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public final int triggerType() {
                                    return 0;
                                }

                                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                                public boolean markAsNewUser() {
                                    return z5;
                                }
                            });
                            if (pairBuildBDNetworkTag != null) {
                                map.put((String) pairBuildBDNetworkTag.first, (String) pairBuildBDNetworkTag.second);
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.com.act8.ActiveUser", "activeUser", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                        try {
                            str = NetworkClient.getDefault().get(C466730IBw.LIZLLL(string), map, null);
                            C21655719iK.LIZ("NetworkClient.getDefault().get response:" + str);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.com.act8.ActiveUser", "activeUser", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!StringUtils.isEmpty(str) && "success".equals(new JSONObject(str).optString("message"))) {
                            z4 = true;
                            break;
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.com.act8.ActiveUser", "activeUser", "java/lang/Exception", ProfileManager.VERSION);
                }
                z4 = false;
                if (this.u != null && z4 && !C466250IAa.LIZIZ) {
                    C466250IAa.LIZIZ = z4;
                }
                if (!this.z.contains("is_first_activate_for_app")) {
                    this.z.edit().putBoolean("is_first_activate_for_app", true).apply();
                    C466420IAr.LIZ().LIZIZ.LIZJ = true;
                }
                C0IA4 c0ia42 = C466420IAr.LIZ().LIZIZ;
                c0ia42.getClass();
                c0ia42.LIZIZ = System.currentTimeMillis();
                C466420IAr.LIZ().LIZIZ.LIZLLL = z4;
                C466420IAr.LIZ().LIZIZ.LJFF();
                if (z4) {
                    System.currentTimeMillis();
                    if (C466250IAa.LIZ > 0) {
                        C466250IAa.LIZ = 0L;
                    }
                }
            }

            {
                this.w = context;
                this.x = strArr;
                this.u = r6;
                this.v = z3;
                this.z = C0I8S.LIZ(context);
            }
        });
    }

    public static void LIZ(StringBuilder sb, String str, String str2, boolean z) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (sb.toString().indexOf(63) < 0) {
                sb.append("?");
            } else {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            if (z) {
                str2 = Uri.encode(str2);
            }
            sb.append(str2);
        }
    }
}
