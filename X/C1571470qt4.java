package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.util.ReportUtil;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import org.json.JSONException;

/* renamed from: X.0qt4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571470qt4 {
    public static String LIZLLL() {
        return C1571500qt7.LIZJ().LJFF();
    }

    public static boolean LJI(String str) {
        boolean zStartsWith;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty("https://")) {
            zStartsWith = str.toLowerCase().startsWith("https://".toLowerCase());
        } else {
            zStartsWith = false;
        }
        if (!zStartsWith) {
            C1571430qt0.LIZ("SecLinkHelper");
            return false;
        }
        String host = Uri.parse(LIZLLL()).getHost();
        String host2 = Uri.parse(str).getHost();
        if (host2 == null) {
            C1571430qt0.LIZ("SecLinkHelper");
            return false;
        }
        return host2.equalsIgnoreCase(host);
    }

    public static boolean LJ(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (str2.equals(str)) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("/");
            if (str2.equals(StringBuilderCache.release(sb))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJFF(java.lang.String r6, java.lang.String r7) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto L99
            boolean r0 = X.C1571500qt7.LJII(r7)
            if (r0 == 0) goto L99
            android.net.Uri r5 = android.net.Uri.parse(r6)
            java.lang.String r4 = r5.getScheme()
            boolean r1 = android.text.TextUtils.isEmpty(r4)
            r0 = 1
            if (r1 != 0) goto L9a
            X.0qt7 r3 = X.C1571500qt7.LIZJ()
            X.0qtH r1 = r3.LIZLLL(r7)
            if (r1 == 0) goto L64
            java.util.Set<java.lang.String> r0 = r1.LJ
            if (r0 == 0) goto L64
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L64
            java.util.Set<java.lang.String> r2 = r1.LJ
        L33:
            java.lang.String r1 = "*"
            if (r2 == 0) goto L5f
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L5f
            boolean r0 = r2.contains(r1)
            if (r0 != 0) goto L48
            java.util.Set<java.lang.String> r0 = r3.LIZIZ
            r2.addAll(r0)
        L48:
            boolean r0 = r2.contains(r1)
            if (r0 == 0) goto L81
            java.lang.String r0 = r5.getHost()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L92
            boolean r0 = LJI(r6)
            r0 = r0 ^ 1
            return r0
        L5f:
            java.util.Set<java.lang.String> r2 = r3.LIZIZ
            if (r2 == 0) goto L92
            goto L48
        L64:
            X.0qWF r1 = r3.LIZIZ()
            if (r1 == 0) goto L7f
            X.0qtK r0 = r1.LIZJ
            if (r0 == 0) goto L7f
            java.util.Set<java.lang.String> r0 = r0.LIZLLL
            if (r0 == 0) goto L7f
            java.util.HashSet r0 = (java.util.HashSet) r0
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L7f
            X.0qtK r0 = r1.LIZJ
            java.util.Set<java.lang.String> r2 = r0.LIZLLL
            goto L33
        L7f:
            r2 = 0
            goto L33
        L81:
            java.lang.String r0 = r4.toLowerCase()
            boolean r0 = r2.contains(r0)
            if (r0 == 0) goto L92
            boolean r0 = LJI(r6)
            r0 = r0 ^ 1
            return r0
        L92:
            X.0qW1 r0 = com.bytedance.webx.seclink.SecLinkFacade.LIZIZ
            if (r0 == 0) goto L99
            r0.getClass()
        L99:
            r0 = 0
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1571470qt4.LJFF(java.lang.String, java.lang.String):boolean");
    }

    public static String LIZ(String str, int i, String str2, String str3, String str4, Map map) throws JSONException {
        String str5;
        String str6;
        C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
        if (TextUtils.isEmpty(str2)) {
            if (c1557180qW1 == null) {
                str2 = "";
            } else {
                str2 = c1557180qW1.LIZ;
            }
        }
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || LJI(str)) {
            return str;
        }
        String strLIZLLL = LIZLLL();
        if (LJFF(str, str3)) {
            StringBuilder sb = new StringBuilder();
            sb.append(strLIZLLL);
            if (i > 0) {
                sb.append("/middle-page");
            }
            HashMap map2 = (HashMap) C1557310qWE.LIZ();
            map2.put("aid", str2);
            if (c1557180qW1 != null) {
                str5 = c1557180qW1.LIZIZ;
            } else {
                str5 = "zh";
            }
            map2.put("lang", str5);
            map2.put(Scene.SCENE_SERVICE, str3);
            map2.put("jumper_version", ProfileManager.VERSION);
            map2.put("target", URLEncoder.encode(str));
            if (!TextUtils.isEmpty(str4)) {
                str6 = str4;
            } else {
                str6 = "unknown";
            }
            map2.put("sec_link_biz_tag", str6);
            if (i > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(i);
                sb2.append("");
                map2.put("type", StringBuilderCache.release(sb2));
            }
            if (map != null && map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && entry.getValue() != null && !map2.containsKey(entry.getKey())) {
                        map2.put(URLEncoder.encode((String) entry.getKey()), URLEncoder.encode(entry.getValue().toString()));
                    }
                }
            }
            sb.append("?");
            Iterator it = map2.keySet().iterator();
            while (it.hasNext()) {
                String str7 = (String) it.next();
                String str8 = (String) map2.get(str7);
                sb.append(str7);
                sb.append("=");
                sb.append(str8);
                if (it.hasNext()) {
                    sb.append("&");
                }
            }
            String string = sb.toString();
            ReportUtil.LIZ(strLIZLLL, str, str3, str4, string, true);
            return string;
        }
        ReportUtil.LIZ(strLIZLLL, str, str3, str4, str, false);
        return str;
    }

    public static Future LIZIZ(int i, String str, String str2, String str3, String str4, Map map, boolean z) {
        String str5;
        C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
            if (c1557180qW1 == null) {
                str5 = "";
            } else {
                str5 = c1557180qW1.LIZ;
            }
            if (!TextUtils.isEmpty(str5)) {
                str2 = str5;
            }
        }
        C1571580qtF c1571580qtF = new C1571580qtF();
        c1571580qtF.LIZ = str2;
        c1571580qtF.LIZJ = str;
        c1571580qtF.LIZIZ = str3;
        c1571580qtF.LJFF = i;
        c1571580qtF.LJI = map;
        c1571580qtF.LIZLLL = z;
        c1571580qtF.LJII = str4;
        C1571610qtI c1571610qtILIZ = c1571580qtF.LIZ();
        C1571530qtA.LIZIZ().getClass();
        C1557300qWD c1557300qWDLIZ = C1557300qWD.LIZ();
        CallableC1571480qt5 callableC1571480qt5 = new CallableC1571480qt5(c1571610qtILIZ);
        if (c1557300qWDLIZ.LIZ == null) {
            c1557300qWDLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        }
        return c1557300qWDLIZ.LIZ.submit(callableC1571480qt5);
    }

    public static void LIZJ(String str, String str2, String str3, int i, Map<String, Object> map, String str4, InterfaceC1571670qtO interfaceC1571670qtO, boolean z) throws JSONException {
        boolean z2;
        C1557180qW1 c1557180qW1 = SecLinkFacade.LIZIZ;
        if (TextUtils.isEmpty(str2)) {
            if (c1557180qW1 != null) {
                str2 = c1557180qW1.LIZ;
            } else {
                str2 = "";
            }
        }
        C1571580qtF c1571580qtF = new C1571580qtF();
        c1571580qtF.LIZ = str2;
        c1571580qtF.LIZJ = str;
        c1571580qtF.LIZIZ = str3;
        c1571580qtF.LJ = interfaceC1571670qtO;
        c1571580qtF.LIZLLL = z;
        c1571580qtF.LJFF = i;
        c1571580qtF.LJI = map;
        c1571580qtF.LJII = str4;
        C1571610qtI c1571610qtILIZ = c1571580qtF.LIZ();
        C1571530qtA c1571530qtALIZIZ = C1571530qtA.LIZIZ();
        c1571530qtALIZIZ.getClass();
        String str5 = c1571610qtILIZ.LIZIZ;
        String str6 = c1571610qtILIZ.LIZJ;
        if (!C1571500qt7.LJII(str5)) {
            InterfaceC1571670qtO interfaceC1571670qtO2 = c1571610qtILIZ.LJII;
            if (interfaceC1571670qtO2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene:");
                sb.append(str5);
                sb.append(",sec_link is disable by sec_link_sdk setting cfg");
                interfaceC1571670qtO2.onFail(str6, StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str6)) {
            C1571430qt0.LIZIZ("CheckUrlSecManager");
            InterfaceC1571670qtO interfaceC1571670qtO3 = c1571610qtILIZ.LJII;
            if (interfaceC1571670qtO3 == null) {
                return;
            }
            interfaceC1571670qtO3.onFail(str6, "url is empty");
            return;
        }
        if (LJI(str6)) {
            C1571430qt0.LIZIZ("CheckUrlSecManager");
            InterfaceC1571670qtO interfaceC1571670qtO4 = c1571610qtILIZ.LJII;
            if (interfaceC1571670qtO4 == null) {
                return;
            }
            interfaceC1571670qtO4.onFail(str6, "url start with sec Host");
            return;
        }
        C1557280qWB c1557280qWBLIZIZ = C1571550qtC.LIZ().LIZIZ(c1571610qtILIZ.LIZIZ, c1571610qtILIZ.LIZJ);
        if (c1557280qWBLIZIZ != null) {
            C1571430qt0.LIZIZ("CheckUrlSecManager");
            ReportUtil.LIZLLL(str6, str5, c1571610qtILIZ.LJIIIZ, "task_check", c1557280qWBLIZIZ.LIZLLL);
            InterfaceC1571670qtO interfaceC1571670qtO5 = c1571610qtILIZ.LJII;
            if (interfaceC1571670qtO5 == null) {
                return;
            }
            interfaceC1571670qtO5.LIZ(str6, c1557280qWBLIZIZ);
            return;
        }
        String strLIZ = C1571590qtG.LIZ(c1571610qtILIZ.LIZ, c1571610qtILIZ.LIZIZ, c1571610qtILIZ.LIZJ);
        C1571590qtG c1571590qtG = c1571530qtALIZIZ.LIZ;
        if (c1571590qtG != null && C1571590qtG.LIZ(c1571590qtG.LIZIZ, c1571590qtG.LIZJ, c1571590qtG.LIZLLL).equals(strLIZ)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1571590qtG c1571590qtG2 = c1571530qtALIZIZ.LIZ;
            if (jCurrentTimeMillis - c1571590qtG2.LIZ < 300) {
                synchronized (c1571590qtG2) {
                    z2 = c1571590qtG2.LJI;
                }
                if (z2) {
                    C1571590qtG c1571590qtG3 = c1571530qtALIZIZ.LIZ;
                    C1557280qWB c1557280qWB = c1571590qtG3.LJ;
                    String str7 = c1571590qtG3.LJFF;
                    if (c1557280qWB != null && c1557280qWB.LIZIZ) {
                        InterfaceC1571670qtO interfaceC1571670qtO6 = c1571610qtILIZ.LJII;
                        if (interfaceC1571670qtO6 == null) {
                            return;
                        }
                        interfaceC1571670qtO6.LIZ(str6, c1557280qWB);
                        return;
                    }
                    InterfaceC1571670qtO interfaceC1571670qtO7 = c1571610qtILIZ.LJII;
                    if (interfaceC1571670qtO7 == null) {
                        return;
                    }
                    interfaceC1571670qtO7.onFail(str6, str7);
                    return;
                }
                try {
                    List<C1571610qtI> arrayList = c1571530qtALIZIZ.LIZIZ.get(strLIZ);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        c1571530qtALIZIZ.LIZIZ.put(strLIZ, arrayList);
                    }
                    if (arrayList.contains(c1571610qtILIZ)) {
                        return;
                    }
                    arrayList.add(c1571610qtILIZ);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.webx.sec1.req1.CheckUrlSecManager", "cacheConflictTask", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    InterfaceC1571670qtO interfaceC1571670qtO8 = c1571610qtILIZ.LJII;
                    if (interfaceC1571670qtO8 == null) {
                        return;
                    }
                    interfaceC1571670qtO8.onFail(c1571610qtILIZ.LIZJ, "same url invoke multi_times  u should take a breath");
                    return;
                }
            }
        }
        c1571530qtALIZIZ.LIZ = new C1571590qtG(c1571610qtILIZ.LIZ, c1571610qtILIZ.LIZIZ, c1571610qtILIZ.LIZJ);
        C1557300qWD c1557300qWDLIZ = C1557300qWD.LIZ();
        RunnableC1571540qtB runnableC1571540qtB = new RunnableC1571540qtB(c1571610qtILIZ);
        if (c1557300qWDLIZ.LIZ == null) {
            c1557300qWDLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        }
        c1557300qWDLIZ.LIZ.execute(runnableC1571540qtB);
    }
}
