package X;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.adtracker.AdTrackerSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* renamed from: X.1GOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335871GOw {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v211, types: [java.util.Set] */
    public static Map<String, String> LIZ(String str, boolean z) {
        C20318014Vj c20318014Vj;
        String host;
        List<String> list;
        HashSet hashSet;
        Map<String, String> mapEmptyMap;
        String strLIZ;
        String strLIZ2;
        if (C2335721GOh.LJIIJJI().LIZ) {
            if (!AdTrackerSDK.getInstance().LIZIZ()) {
                return Collections.emptyMap();
            }
            AbstractC2335801GOp abstractC2335801GOp = (AbstractC2335801GOp) ((ConcurrentHashMap) C2335721GOh.LJIIJJI().LIZLLL.LIZ).get("c2s");
            if ((abstractC2335801GOp instanceof C2335661GOb) && (c20318014Vj = ((C2335661GOb) abstractC2335801GOp).LIZIZ) != null) {
                try {
                    host = Uri.parse(str).getHost();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ad.adtracker.uti.HttpUtil", "ghos", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    host = null;
                }
                if (!TextUtils.isEmpty(host) && c20318014Vj.LIZ) {
                    if (c20318014Vj.LJFF == null) {
                        c20318014Vj.LJFF = new ArrayList();
                    }
                    if (!((ArrayList) c20318014Vj.LJFF).contains(host)) {
                        AbstractC2335891GOy abstractC2335891GOy = c20318014Vj.LJII;
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            list = c20318014Vj.LIZLLL;
                        } else {
                            list = c20318014Vj.LJ;
                        }
                        if (list != null) {
                            hashSet = new HashSet(list);
                        } else {
                            hashSet = new HashSet();
                        }
                        HashSet<String> hashSet2 = hashSet;
                        if (Build.VERSION.SDK_INT >= 24) {
                            hashSet2 = (Set) hashSet.stream().filter(new Predicate<String>() { // from class: X.0jFH
                                @Override // java.util.function.Predicate
                                public final boolean test(String str2) {
                                    return !TextUtils.isEmpty(str2);
                                }
                            }).collect(Collectors.toSet());
                        }
                        for (String str2 : hashSet2) {
                            if (str.contains(str2)) {
                                arrayList.add(str2);
                            }
                        }
                        if (abstractC2335891GOy != null) {
                            String strValueOf = String.valueOf(System.currentTimeMillis());
                            HashMap map = new HashMap();
                            if (arrayList.isEmpty()) {
                                map.put("[ss_random]", String.valueOf(new Random().nextLong()));
                                map.put("[ss_timestamp]", strValueOf);
                                mapEmptyMap = map;
                            } else {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    String str3 = (String) it.next();
                                    try {
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.ad.tracker_c2s.cal1.MacroCallback", "generateMacroReplaceMap", "java/lang/Throwable", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                    }
                                    if (!TextUtils.equals("__TS__", str3) && !TextUtils.equals("{TS}", str3)) {
                                        if ((TextUtils.equals("__MAC__", str3) || TextUtils.equals("{MAC}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LJ())) {
                                            String strLIZIZ = C0H87.LIZIZ(abstractC2335891GOy.LJ().replace(Constants.COLON_SEPARATOR, "").toUpperCase());
                                            if (!TextUtils.isEmpty(strLIZIZ)) {
                                                map.put(str3, strLIZIZ);
                                            }
                                        } else if ((TextUtils.equals("__MAC_MD5__", str3) || TextUtils.equals("{MAC_MD5}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LJ())) {
                                            String strLIZIZ2 = C0H87.LIZIZ(abstractC2335891GOy.LJ().replace(Constants.COLON_SEPARATOR, "").toUpperCase());
                                            if (!TextUtils.isEmpty(strLIZIZ2)) {
                                                map.put(str3, strLIZIZ2);
                                            }
                                        } else if ((TextUtils.equals("__MAC1__", str3) || TextUtils.equals("{MAC1}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LJ())) {
                                            String strLIZIZ3 = C0H87.LIZIZ(abstractC2335891GOy.LJ().toUpperCase());
                                            if (!TextUtils.isEmpty(strLIZIZ3)) {
                                                map.put(str3, strLIZIZ3);
                                            }
                                        } else if ((TextUtils.equals("__MAC1_MD5__", str3) || TextUtils.equals("{MAC1_MD5}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LJ())) {
                                            String strLIZIZ4 = C0H87.LIZIZ(abstractC2335891GOy.LJ().toUpperCase());
                                            if (!TextUtils.isEmpty(strLIZIZ4)) {
                                                map.put(str3, strLIZIZ4);
                                            }
                                        } else if ((TextUtils.equals("__ANDROIDID__", str3) || TextUtils.equals("{ANDROIDID}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LIZ())) {
                                            String strLIZIZ5 = C0H87.LIZIZ(abstractC2335891GOy.LIZ());
                                            if (!TextUtils.isEmpty(strLIZIZ5)) {
                                                map.put(str3, strLIZIZ5);
                                            }
                                        } else if ((TextUtils.equals("__ANDROIDID_MD5__", str3) || TextUtils.equals("{ANDROIDID_MD5}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LIZ())) {
                                            String strLIZIZ6 = C0H87.LIZIZ(abstractC2335891GOy.LIZ());
                                            if (!TextUtils.isEmpty(strLIZIZ6)) {
                                                map.put(str3, strLIZIZ6);
                                            }
                                        } else if ((TextUtils.equals("__ANDROIDID1__", str3) || TextUtils.equals("{ANDROIDID1}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LIZ())) {
                                            map.put(str3, abstractC2335891GOy.LIZ());
                                        } else if ((TextUtils.equals("__IMEI__", str3) || TextUtils.equals("{IMEI}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LIZJ())) {
                                            String strLIZIZ7 = C0H87.LIZIZ(abstractC2335891GOy.LIZJ());
                                            if (!TextUtils.isEmpty(strLIZIZ7)) {
                                                map.put(str3, strLIZIZ7);
                                            }
                                        } else if ((TextUtils.equals("__IMEI_MD5__", str3) || TextUtils.equals("{IMEI_MD5}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LIZJ())) {
                                            String strLIZIZ8 = C0H87.LIZIZ(abstractC2335891GOy.LIZJ());
                                            if (!TextUtils.isEmpty(strLIZIZ8)) {
                                                map.put(str3, strLIZIZ8);
                                            }
                                        } else if (TextUtils.equals("__OAID__", str3) || (TextUtils.equals("{OAID}", str3) && !TextUtils.isEmpty(abstractC2335891GOy.LJI()))) {
                                            map.put(str3, abstractC2335891GOy.LJI());
                                        } else if (TextUtils.equals("__OAID_MD5__", str3) || (TextUtils.equals("{OAID_MD5}", str3) && !TextUtils.isEmpty(abstractC2335891GOy.LJI()))) {
                                            String strLIZIZ9 = C0H87.LIZIZ(abstractC2335891GOy.LJI());
                                            if (!TextUtils.isEmpty(strLIZIZ9)) {
                                                map.put(str3, strLIZIZ9);
                                            }
                                        } else if ((TextUtils.equals("__AAID__", str3) || TextUtils.equals("{AAID}", str3)) && !TextUtils.isEmpty("")) {
                                            map.put(str3, "");
                                        } else if ((TextUtils.equals("__OPENUDID__", str3) || TextUtils.equals("{OPENUDID}", str3)) && !TextUtils.isEmpty("")) {
                                            map.put(str3, "");
                                        } else if ((TextUtils.equals("__OS__", str3) || TextUtils.equals("{OS}", str3)) && !TextUtils.isEmpty("0")) {
                                            map.put(str3, "0");
                                        } else if ((TextUtils.equals("__IP__", str3) || TextUtils.equals("{IP}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LIZLLL())) {
                                            map.put(str3, abstractC2335891GOy.LIZLLL());
                                        } else if ((TextUtils.equals("__IPV6__", str3) || TextUtils.equals("{IPV6}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LIZIZ())) {
                                            map.put(str3, abstractC2335891GOy.LIZIZ());
                                        } else if ((TextUtils.equals("__MODEL__", str3) || TextUtils.equals("{MODEL}", str3)) && !TextUtils.isEmpty(abstractC2335891GOy.LJFF())) {
                                            map.put(str3, abstractC2335891GOy.LJFF());
                                        } else if (!TextUtils.equals("__LBS__", str3) && !TextUtils.equals("{LBS}", str3) && !TextUtils.equals("__GEO__", str3) && !TextUtils.equals("{GEO}", str3)) {
                                            if (TextUtils.equals("__UA__", str3) || TextUtils.equals("{UA}", str3)) {
                                                AbstractC2335701GOf abstractC2335701GOf = C2335721GOh.LJIIJJI().LJI;
                                                if (abstractC2335701GOf == null) {
                                                    strLIZ = "";
                                                } else {
                                                    strLIZ = abstractC2335701GOf.LIZ();
                                                }
                                                if (!TextUtils.isEmpty(strLIZ)) {
                                                    AbstractC2335701GOf abstractC2335701GOf2 = C2335721GOh.LJIIJJI().LJI;
                                                    if (abstractC2335701GOf2 == null) {
                                                        strLIZ2 = "";
                                                    } else {
                                                        strLIZ2 = abstractC2335701GOf2.LIZ();
                                                    }
                                                    String strLIZJ = C0H87.LIZJ(C0H87.LIZ(strLIZ2));
                                                    if (!TextUtils.isEmpty(strLIZJ)) {
                                                        map.put(str3, strLIZJ);
                                                    }
                                                }
                                            }
                                            if ((TextUtils.equals("__UOO__", str3) || TextUtils.equals("{UOO}", str3)) && !TextUtils.isEmpty("")) {
                                                map.put(str3, "");
                                            } else if ((TextUtils.equals("__DEVICE_ID__", str3) || TextUtils.equals("{DEVICE_ID}", str3)) && !TextUtils.isEmpty("")) {
                                                map.put(str3, "");
                                            } else if (TextUtils.equals("__OS_STR__", str3) || TextUtils.equals("{OS_STR}", str3)) {
                                                if (!TextUtils.isEmpty("Android")) {
                                                    map.put(str3, "Android");
                                                }
                                            }
                                        }
                                    } else {
                                        map.put(str3, strValueOf);
                                    }
                                }
                                map.put("[ss_random]", String.valueOf(new Random().nextLong()));
                                map.put("[ss_timestamp]", strValueOf);
                                mapEmptyMap = map;
                            }
                        } else {
                            mapEmptyMap = Collections.emptyMap();
                        }
                        arrayList.removeAll(mapEmptyMap.keySet());
                        return mapEmptyMap;
                    }
                }
                Object[] objArr = new Object[1];
                if (host == null) {
                    host = "";
                }
                objArr[0] = host;
                String.format("host is empty or c2s tracker disabled or host[%s]'s macro replacement is forbidden", objArr);
                return Collections.emptyMap();
            }
            IllegalStateException illegalStateException = new IllegalStateException("c2s Tracker has not finished initializing yet");
            illegalStateException.getMessage();
            throw illegalStateException;
        }
        IllegalStateException illegalStateException2 = new IllegalStateException("SDK has not been initialized");
        illegalStateException2.getMessage();
        throw illegalStateException2;
    }
}
