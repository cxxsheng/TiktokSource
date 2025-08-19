package com.bytedance.android.bcm.impl;

import X.C2302111Ex4;
import X.C2302721Ey3;
import X.C2302731Ey4;
import X.C2302961EyR;
import X.C2302971EyS;
import X.C2304061F0n;
import X.InterfaceC1532090prY;
import X.InterfaceC2302101Ex3;
import X.InterfaceC2302981EyT;
import com.bytedance.android.bcm.api.BcmHostDependManager;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.BcmParamsCheckerOld;
import com.bytedance.android.bcm.impl.model.ParamType;
import com.bytedance.android.bcm.impl.model.ValueType;
import com.bytedance.android.bcm.impl.monitor.TemporaryBcmParamsChecker;
import com.bytedance.android.bcm.impl.paramcheck.BcmRuleStore;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

@Deprecated(message = "old checker class", replaceWith = @ReplaceWith(expression = "BcmParamsChecker", imports = {"com.bytedance.android.bcm.impl.paramcheck"}))
/* loaded from: classes47.dex */
public final class BcmParamsCheckerOld {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(8));
    public static C2302971EyS LIZLLL = new C2302971EyS();
    public static final HashMap<String, C2302731Ey4> LJ = new HashMap<>();
    public static final HashMap<String, C2302731Ey4> LJFF = new HashMap<>();
    public static final HashMap<String, C2302731Ey4> LJI = new HashMap<>();
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(6));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(6));

    public static ReentrantLock LJI() {
        return (ReentrantLock) LIZJ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJII() {
        if (LIZ) {
            return;
        }
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (!btmSetting.LIZIZ().LIZJ().LJIL()) {
            return;
        }
        LJI().lock();
        try {
            if (!LIZ) {
                LIZ = true;
                if (btmSetting.LIZIZ().LIZJ().LJFF().LIZIZ() != 1 && BtmHostDependManager.INSTANCE.getDebug()) {
                    BcmHostDependManager.LJ.getClass();
                } else {
                    BcmHostDependManager bcmHostDependManager = BcmHostDependManager.LJ;
                    bcmHostDependManager.getClass();
                    InterfaceC2302981EyT interfaceC2302981EyT = (InterfaceC2302981EyT) BcmHostDependManager.LIZIZ.getValue(bcmHostDependManager, BcmHostDependManager.LIZ[0]);
                    if (interfaceC2302981EyT != null) {
                        interfaceC2302981EyT.LIZIZ(new InterfaceC1532090prY() { // from class: X.1EyP
                            @Override // X.InterfaceC1532090prY
                            public final void LIZ(InputStream inputStream) {
                                if (inputStream != null) {
                                    try {
                                        BcmParamsCheckerOld.LJIIIIZZ(inputStream);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.bc.im.BcmParamsCheckerOld$init$1", "callback", "java/lang/Exception", ProfileManager.VERSION);
                                        C2304061F0n.LIZIZ(4003, "convert json or parse model failed", null, null, e, null, 188);
                                    }
                                }
                                boolean z = BcmParamsCheckerOld.LIZ;
                                BcmParamsCheckerOld.LIZIZ = true;
                            }
                        });
                    }
                }
                LIZIZ = true;
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static String LJIIJ(String str) {
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "_i", false, 2, (Object) null)) {
            return str;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_i"}, false, 0, 6, (Object) null);
        if (!StringsKt__StringsKt.contains$default((CharSequence) listSplit$default.get(0), (CharSequence) ".d", false, 2, (Object) null)) {
            return str;
        }
        return (String) listSplit$default.get(0);
    }

    public static String LJ(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 3) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append((String) listSplit$default.get(0));
        sb.append(".");
        sb.append((String) listSplit$default.get(1));
        sb.append(".");
        sb.append((String) listSplit$default.get(2));
        return StringBuilderCache.release(sb);
    }

    public static void LJIIIZ(C2302111Ex4 c2302111Ex4) {
        if (c2302111Ex4 != null) {
            try {
                String str = c2302111Ex4.LIZIZ;
                if (str == null) {
                    C2304061F0n.LIZIZ(4001, "pageBtm is null", null, null, null, null, 252);
                    return;
                }
                LIZIZ(str, c2302111Ex4);
                Regex regex = BtmFormatUtils.LIZ;
                String strLJI = BtmFormatUtils.LJI(c2302111Ex4.LIZ);
                if (strLJI == null) {
                    C2304061F0n.LIZIZ(4002, "btmId is null", null, null, null, null, 252);
                    return;
                }
                LIZJ(str, strLJI, c2302111Ex4);
                Iterator it = ((ArrayList) LJIIIIZZ.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2302101Ex3) it.next()).LIZ(str, strLJI, c2302111Ex4);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bc.im.BcmParamsCheckerOld", "innch", "java/lang/Exception", ProfileManager.VERSION);
                C2304061F0n.LIZIZ(4003, "innerCheck exception", null, null, e, null, 188);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static void LJIIIIZZ(InputStream inputStream) {
        Object objFromJson = GsonProtectorUtils.fromJson((Gson) BcmRuleStore.LJFF.getValue(), (Reader) new InputStreamReader(inputStream), (Class<Object>) C2302971EyS.class);
        Intrinsics.checkExpressionValueIsNotNull(objFromJson, "gson.fromJson(InputStrea…eckGeckoData::class.java)");
        LIZLLL = (C2302971EyS) objFromJson;
        ALogger.INSTANCE.btm("bcm_init", false, AFLambdaS348S0000000_50.get$arr$(7));
        List<C2302961EyR> listLIZ = LIZLLL.LIZ().LIZ();
        if (listLIZ != null) {
            for (C2302961EyR c2302961EyR : listLIZ) {
                String strLIZIZ = c2302961EyR.LIZIZ();
                if (strLIZIZ != null) {
                    switch (strLIZIZ.hashCode()) {
                        case 98:
                            if (strLIZIZ.equals("b")) {
                                c2302961EyR.LJ(Intrinsics.stringPlus(c2302961EyR.LIZ(), ".c0.d0"));
                                LIZLLL(c2302961EyR, LJ);
                                break;
                            } else {
                                break;
                            }
                        case 99:
                            if (strLIZIZ.equals("c")) {
                                LIZLLL(c2302961EyR, LJI);
                                break;
                            } else {
                                break;
                            }
                        case 100:
                            if (strLIZIZ.equals("d")) {
                                LIZLLL(c2302961EyR, LJFF);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
        HashMap<String, C2302731Ey4> map = LJI;
        HashMap<String, C2302731Ey4> map2 = LJFF;
        TemporaryBcmParamsChecker.LIZIZ(map, TemporaryBcmParamsChecker.LIZ);
        TemporaryBcmParamsChecker.LIZIZ(map2, TemporaryBcmParamsChecker.LIZIZ);
        boolean z = true;
        if (!(!r0.isEmpty()) && !(!r2.isEmpty())) {
            z = false;
        }
        TemporaryBcmParamsChecker.LIZJ = z;
    }

    public static void LIZIZ(String str, C2302111Ex4 c2302111Ex4) {
        List<C2302721Ey3> list;
        Map<String, BcmParams> map = c2302111Ex4.LIZJ;
        C2302731Ey4 c2302731Ey4 = LJ.get(str);
        if (c2302731Ey4 != null && (list = c2302731Ey4.LIZ) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                LIZ((C2302721Ey3) it.next(), map);
            }
        }
    }

    public static boolean LIZ(C2302721Ey3 c2302721Ey3, Map map) {
        BcmParams bcmParams;
        Object objOpt;
        if (map == null || (bcmParams = (BcmParams) map.get(c2302721Ey3.LIZJ())) == null || (objOpt = bcmParams.opt(c2302721Ey3.LIZIZ())) == null || (((!(objOpt instanceof String) && !(objOpt instanceof JSONObject)) || c2302721Ey3.LJII() != ValueType.STRING) && (!(objOpt instanceof Integer) || c2302721Ey3.LJII() != ValueType.INT))) {
            return false;
        }
        if (c2302721Ey3.LJ() == ParamType.ENUM) {
            List<Object> listLIZLLL = c2302721Ey3.LIZLLL();
            if (listLIZLLL == null) {
                Intrinsics.throwNpe();
            }
            if (!listLIZLLL.contains(objOpt)) {
                return false;
            }
        }
        return true;
    }

    public static void LIZLLL(C2302961EyR c2302961EyR, HashMap map) {
        String strLIZ = c2302961EyR.LIZ();
        if (strLIZ != null) {
            String strLJIIJ = LJIIJ(strLIZ);
            C2302731Ey4 c2302731Ey4 = (C2302731Ey4) map.get(strLJIIJ);
            if (c2302731Ey4 == null) {
                c2302731Ey4 = new C2302731Ey4();
            }
            List<C2302721Ey3> listLIZJ = c2302961EyR.LIZJ();
            if (listLIZJ != null) {
                for (C2302721Ey3 c2302721Ey3 : listLIZJ) {
                    if (!Intrinsics.areEqual(c2302721Ey3.LIZIZ(), "") && !Intrinsics.areEqual(c2302721Ey3.LIZJ(), "") && c2302721Ey3.LJ() != ParamType.UNDEFINED && c2302721Ey3.LJII() != ValueType.UNDEFINED) {
                        ParamType paramTypeLJ = c2302721Ey3.LJ();
                        ParamType paramType = ParamType.ENUM;
                        if (paramTypeLJ != paramType || c2302721Ey3.LIZLLL() != null) {
                            if (c2302721Ey3.LJ() == paramType && c2302721Ey3.LJII() == ValueType.INT) {
                                ArrayList arrayList = new ArrayList();
                                List<Object> listLIZLLL = c2302721Ey3.LIZLLL();
                                if (listLIZLLL != null) {
                                    for (Object obj : listLIZLLL) {
                                        if (obj instanceof Number) {
                                            arrayList.add(Integer.valueOf(((Number) obj).intValue()));
                                        }
                                    }
                                }
                                c2302721Ey3.LJIIIZ(arrayList);
                            }
                            ((ArrayList) c2302731Ey4.LIZ).add(c2302721Ey3);
                        }
                    }
                }
            }
            map.put(strLJIIJ, c2302731Ey4);
        }
    }

    public static List LJFF(String str, String str2, HashMap map) {
        C2302731Ey4 c2302731Ey4 = (C2302731Ey4) map.get(str);
        if (c2302731Ey4 == null) {
            c2302731Ey4 = new C2302731Ey4();
        }
        Iterator it = ((ArrayList) c2302731Ey4.LIZ).iterator();
        while (it.hasNext()) {
            C2302721Ey3 c2302721Ey3 = (C2302721Ey3) it.next();
            if (Intrinsics.areEqual(str2, c2302721Ey3.LIZIZ())) {
                return c2302721Ey3.LIZLLL();
            }
        }
        return null;
    }

    public static void LIZJ(String str, String str2, C2302111Ex4 c2302111Ex4) {
        List<C2302721Ey3> list;
        List<C2302721Ey3> list2;
        Map<String, BcmParams> map = c2302111Ex4.LIZLLL;
        C2302731Ey4 c2302731Ey4 = LJFF.get(LJIIJ(str2));
        if (c2302731Ey4 != null && (list2 = c2302731Ey4.LIZ) != null) {
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                LIZ((C2302721Ey3) it.next(), map);
            }
        }
        C2302731Ey4 c2302731Ey42 = LJI.get(LJ(str2));
        if (c2302731Ey42 != null && (list = c2302731Ey42.LIZ) != null) {
            Iterator it2 = ((ArrayList) list).iterator();
            while (it2.hasNext()) {
                LIZ((C2302721Ey3) it2.next(), map);
            }
        }
        TemporaryBcmParamsChecker.LIZ(str, str2, c2302111Ex4);
    }
}
