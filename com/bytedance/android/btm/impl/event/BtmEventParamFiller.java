package com.bytedance.android.btm.impl.event;

import X.C2303321Ez1;
import X.InterfaceC2303191Eyo;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmPageInfo;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmEventParamFiller {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(118));

    public static void LIZLLL(Map map, JSONObject jSONObject) throws JSONException {
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            jSONObject.putOpt((String) entry.getKey(), entry.getValue());
        }
    }

    public static void LIZ(String str, JSONObject jSONObject) {
        if (jSONObject.has("btm_id")) {
            String btmId = jSONObject.optString("btm_id");
            jSONObject.remove("btm_id");
            Intrinsics.checkExpressionValueIsNotNull(btmId, "btmId");
            if (btmId.length() == 0) {
                LJ(str, jSONObject, true);
                return;
            }
            if (StringsKt__StringsKt.split$default((CharSequence) btmId, new String[]{"."}, false, 0, 6, (Object) null).size() < 5) {
                BtmMonitor btmMonitor = BtmMonitor.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BtmEventParamFiller fillJSON, ");
                sb.append(str);
                sb.append(" btm_id is ");
                sb.append(btmId);
                IMonitor.DefaultImpls.monitor$default(btmMonitor, 1124, StringBuilderCache.release(sb), null, null, false, 28, null);
            }
            LIZLLL(LIZIZ(btmId, 0, str), jSONObject);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object LIZJ(String str, String str2) {
        boolean z;
        String strLIZJ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        switch (str2.hashCode()) {
            case -1698788323:
                if (str2.equals("btm_pre_show_id")) {
                    String strLIZJ2 = C2303321Ez1.LJFF.LIZJ().LIZJ(str);
                    if (strLIZJ2 == null) {
                        return null;
                    }
                    String str3 = BtmPageRecorder.LIZ;
                    BtmPageInfo btmPageInfoLJ = BtmPageRecorder.LJ(strLIZJ2);
                    if (btmPageInfoLJ == null) {
                        return null;
                    }
                    return btmPageInfoLJ.getBtmShowId();
                }
                break;
            case -675099353:
                if (str2.equals("launch_id")) {
                    return C2303321Ez1.LIZLLL;
                }
                break;
            case -641797191:
                if (str2.equals("btm_show_id")) {
                    String str4 = BtmPageRecorder.LIZ;
                    BtmPageInfo btmPageInfoLJ2 = BtmPageRecorder.LJ(str);
                    if (btmPageInfoLJ2 == null) {
                        return null;
                    }
                    return btmPageInfoLJ2.getBtmShowId();
                }
                break;
            case 97883:
                if (str2.equals("btm")) {
                    return BtmFormatUtils.LJ(str);
                }
                break;
            case 3540684:
                if (str2.equals("step")) {
                    String str5 = BtmPageRecorder.LIZ;
                    BtmPageInfo btmPageInfoLJ3 = BtmPageRecorder.LJ(str);
                    if (btmPageInfoLJ3 == null) {
                        return null;
                    }
                    return Integer.valueOf(btmPageInfoLJ3.getStep());
                }
                break;
            case 33703901:
                if (str2.equals("btm_chain")) {
                    return C2303321Ez1.LJFF.LIZJ().LIZ(20, str);
                }
                break;
            case 205634239:
                if (str2.equals("btm_pre")) {
                    return BtmFormatUtils.LJ(C2303321Ez1.LJFF.LIZJ().LIZJ(str));
                }
                break;
            case 2079692695:
                if (str2.equals("btm_ppre")) {
                    C2303321Ez1 c2303321Ez1 = C2303321Ez1.LJFF;
                    String strLIZJ3 = c2303321Ez1.LIZJ().LIZJ(str);
                    if (strLIZJ3 == null || (strLIZJ = c2303321Ez1.LIZJ().LIZJ(strLIZJ3)) == null) {
                        return null;
                    }
                    return BtmFormatUtils.LJ(strLIZJ);
                }
                break;
        }
        ALogger.INSTANCE.btm("getReportParamsByKey", false, new ALambdaS105S1000000_7(str2, 2));
        return null;
    }

    public static Map LIZIZ(String str, int i, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str != null && str.length() != 0) {
            if (i > 0) {
                linkedHashMap.put("btm_chain", C2303321Ez1.LJFF.LIZJ().LIZ(i, str));
            }
            String str3 = BtmPageRecorder.LIZ;
            BtmPageInfo btmPageInfoLJ = BtmPageRecorder.LJ(str);
            if (btmPageInfoLJ != null) {
                linkedHashMap.put("btm_show_id", btmPageInfoLJ.getBtmShowId());
                if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIJZLJL() == 0) {
                    linkedHashMap.put("btm_instance_id", btmPageInfoLJ.getInstanceId());
                }
            }
            Iterator it = ((CopyOnWriteArrayList) LIZ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC2303191Eyo) it.next()).LIZLLL(str2, str, linkedHashMap, null);
            }
            String strLJ = BtmFormatUtils.LJ(str);
            if (strLJ != null) {
                linkedHashMap.put("btm", strLJ);
                linkedHashMap.put("btm_unit_id", str);
                C2303321Ez1 c2303321Ez1 = C2303321Ez1.LJFF;
                String strLIZJ = c2303321Ez1.LIZJ().LIZJ(str);
                String strLJ2 = BtmFormatUtils.LJ(strLIZJ);
                if (strLJ2 != null) {
                    linkedHashMap.put("btm_pre", strLJ2);
                    BtmSetting btmSetting = BtmSetting.LIZLLL;
                    if (btmSetting.LIZIZ().LIZJ().LJJIIJZLJL() == 0) {
                        linkedHashMap.put("btm_pre_unit_id", strLIZJ);
                    }
                    String strLIZJ2 = c2303321Ez1.LIZJ().LIZJ(strLIZJ);
                    String strLJ3 = BtmFormatUtils.LJ(strLIZJ2);
                    if (strLJ3 != null) {
                        linkedHashMap.put("btm_ppre", strLJ3);
                        if (btmSetting.LIZIZ().LIZJ().LJJIIJZLJL() == 0) {
                            linkedHashMap.put("btm_ppre_unit_id", strLIZJ2);
                        }
                        ALogger aLogger = ALogger.INSTANCE;
                        if (aLogger.getInitTag().length() > 0) {
                            linkedHashMap.put("btm_init_opt_tag", aLogger.getInitTag());
                        }
                    }
                }
            }
            return linkedHashMap;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r12, org.json.JSONObject r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.event.BtmEventParamFiller.LJ(java.lang.String, org.json.JSONObject, boolean):void");
    }
}
