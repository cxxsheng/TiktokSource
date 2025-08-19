package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0pKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511770pKm {
    public static Long LIZ;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Map LIZ(C16OE protocol, String sessionId, Map map, Function0 gdRequestParams) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<String> list;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(gdRequestParams, "gdRequestParams");
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        HashMap map2 = new HashMap();
        String[] strArrLJIIIZ = protocol.LJIIIZ();
        String str = null;
        if (strArrLJIIIZ != null && (list = ArraysKt___ArraysKt.toList(strArrLJIIIZ)) != null) {
            for (String str2 : list) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "=", false, 2, (Object) str)) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2) {
                        Object obj = listSplit$default.get(0);
                        String str3 = (String) listSplit$default.get(1);
                        if (str3 != null && str3.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            Intrinsics.checkNotNull(str3);
                            map2.put(obj, str3);
                        }
                    }
                    str = null;
                } else {
                    str = null;
                    if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "->", false, 2, (Object) null)) {
                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"->"}, false, 0, 6, (Object) null);
                        if (listSplit$default2.size() == 2) {
                            Object obj2 = listSplit$default2.get(0);
                            Object obj3 = listSplit$default2.get(1);
                            String str4 = (String) map.get(obj2);
                            if (str4 != null) {
                                if (str4.length() == 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                    map2.put(obj3, str4);
                                }
                            }
                        }
                    } else {
                        String str5 = (String) map.get(str2);
                        if (str5 != null) {
                            if (str5.length() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (!z3) {
                                Intrinsics.checkNotNull(str5);
                                map2.put(str2, str5);
                            }
                        }
                    }
                }
            }
        }
        String[] strArrLIZLLL = protocol.LIZLLL();
        if (strArrLIZLLL != null) {
            String[] strArrLJI = protocol.LJI();
            for (String str6 : strArrLIZLLL) {
                int iHashCode = str6.hashCode();
                String str7 = ProfileManager.VERSION;
                switch (iHashCode) {
                    case -1005762265:
                        if (str6.equals("payment_cj_shark_info")) {
                            try {
                                JSONObject jSONObjectLIZIZ = C16VK.LIZIZ(sessionId);
                                if (jSONObjectLIZIZ != null) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZIZ);
                                } else {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = str;
                                }
                                if (C041T.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                                    Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    map2.put("payment_cj_shark_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    break;
                                } else {
                                    break;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.ne.dy.DynamicManager", "appendCommonQuery", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.e("DynamicManager", "DynamicManager cj_info error", e);
                                break;
                            }
                        } else {
                            break;
                        }
                    case -542832487:
                        if (str6.equals("location_permission")) {
                            if (!SimpleLocationHelper.Companion.isLocationEnabled()) {
                                str7 = "0";
                            }
                            map2.put("location_permission", str7);
                            break;
                        } else {
                            break;
                        }
                    case 1643741270:
                        if (str6.equals("get_product_request")) {
                            JSONObject jSONObject = new JSONObject((Map) gdRequestParams.invoke());
                            jSONObject.remove("project_enter_id");
                            if (strArrLJI != null) {
                                for (String str8 : strArrLJI) {
                                    jSONObject.remove(str8);
                                }
                            }
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                            if (C041T.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2)) {
                                map2.put("get_product_request", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                                break;
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case 1661853540:
                        if (str6.equals("session_id")) {
                            map2.put("session_id", sessionId);
                            break;
                        } else {
                            break;
                        }
                }
            }
        }
        return map2;
    }
}
