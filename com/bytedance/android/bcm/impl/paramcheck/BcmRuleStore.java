package com.bytedance.android.bcm.impl.paramcheck;

import X.C2302581Exp;
import X.C2302631Exu;
import X.C2302661Exx;
import X.C2302671Exy;
import X.C2302721Ey3;
import X.C2302961EyR;
import X.C2302971EyS;
import X.C2304061F0n;
import X.InterfaceC1532090prY;
import X.InterfaceC2302981EyT;
import com.bytedance.android.bcm.api.BcmHostDependManager;
import com.bytedance.android.bcm.impl.model.ParamType;
import com.bytedance.android.bcm.impl.model.ValueType;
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
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS166S0400000_50;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class BcmRuleStore {
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(15));
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final HashMap<String, C2302581Exp> LIZIZ = new HashMap<>();
    public final List<String> LIZJ = new ArrayList();
    public final HashMap<String, C2302671Exy> LIZLLL = new HashMap<>();
    public final Regex LJ = new Regex("[>=]");

    public final void LIZIZ() {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJIL() && this.LIZ.compareAndSet(0, 1)) {
            ALogger aLogger = ALogger.INSTANCE;
            aLogger.bcm("ParamsChecker_RuleStore", false, AFLambdaS348S0000000_50.get$arr$(16));
            if (btmSetting.LIZIZ().LIZJ().LJFF().LIZIZ() != 1 && BtmHostDependManager.INSTANCE.getDebug()) {
                BcmHostDependManager.LJ.getClass();
            } else {
                BcmHostDependManager bcmHostDependManager = BcmHostDependManager.LJ;
                bcmHostDependManager.getClass();
                InterfaceC2302981EyT interfaceC2302981EyT = (InterfaceC2302981EyT) BcmHostDependManager.LIZIZ.getValue(bcmHostDependManager, BcmHostDependManager.LIZ[0]);
                if (interfaceC2302981EyT != null) {
                    try {
                        aLogger.bcm("ParamsChecker_RuleStore", false, new ALambdaS870S0100000_39(interfaceC2302981EyT, 0));
                        interfaceC2302981EyT.LIZIZ(new InterfaceC1532090prY() { // from class: com.bytedance.android.bcm.impl.paramcheck.BcmRuleStore$init$4
                            @Override // X.InterfaceC1532090prY
                            public final void LIZ(InputStream inputStream) {
                                if (this.LIZ.LIZ.compareAndSet(1, 2)) {
                                    ALogger.INSTANCE.bcm("ParamsChecker_RuleStore", false, new ALambdaS841S0100000_10(inputStream, 8));
                                    if (inputStream != null) {
                                        try {
                                            this.LIZ.LIZJ(inputStream);
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.b.a.bc.im.paramcheck.BcmRuleStore$init$4", "callback", "java/lang/Throwable", ProfileManager.VERSION);
                                            C2304061F0n.LIZIZ(4003, "convert json or parse model failed", null, null, th, null, 188);
                                        }
                                    }
                                }
                            }
                        });
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.bc.im.paramcheck.BcmRuleStore", "in", "java/lang/Throwable", ProfileManager.VERSION);
                        C2304061F0n.LIZIZ(4003, "init BcmParamsChecker failed", null, null, th, null, 188);
                        return;
                    }
                }
            }
            aLogger.bcm("ParamsChecker_RuleStore", false, AFLambdaS348S0000000_50.get$arr$(17));
            this.LIZ.set(2);
        }
    }

    public final C2302581Exp LIZ(String str) {
        String strRelease = str;
        String strReplace = null;
        if (this.LIZ.get() == 3) {
            List<String> list = this.LIZJ;
            if (!(list instanceof Collection) || !((ArrayList) list).isEmpty()) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    if (StringsKt__StringsJVMKt.startsWith$default(strRelease, (String) it.next(), false, 2, null)) {
                        return null;
                    }
                }
            }
            HashMap<String, C2302581Exp> map = this.LIZIZ;
            Regex regex = BtmFormatUtils.LIZ;
            if (strRelease != null) {
                strReplace = BtmFormatUtils.LIZ.replace(strRelease, "");
            }
            C2302581Exp c2302581Exp = map.get(strReplace);
            if (c2302581Exp != null) {
                return c2302581Exp;
            }
            HashMap<String, C2302581Exp> map2 = this.LIZIZ;
            if (strRelease.length() == 0) {
                strRelease = "";
            } else {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strRelease, new String[]{"."}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) listSplit$default.get(0));
                    sb.append(".");
                    sb.append((String) listSplit$default.get(1));
                    sb.append(".");
                    sb.append((String) listSplit$default.get(2));
                    strRelease = StringBuilderCache.release(sb);
                }
            }
            C2302581Exp c2302581Exp2 = map2.get(strRelease);
            if (c2302581Exp2 == null) {
                return (C2302581Exp) LJI.getValue();
            }
            return c2302581Exp2;
        }
        LIZIZ();
        return null;
    }

    public final void LIZJ(InputStream inputStream) {
        String strReplace;
        int iCompare;
        int iIntValue;
        List<Object> listLIZLLL;
        ArrayList arrayList;
        Integer intOrNull;
        C2302971EyS model = (C2302971EyS) GsonProtectorUtils.fromJson((Gson) LJFF.getValue(), (Reader) new InputStreamReader(inputStream), C2302971EyS.class);
        Intrinsics.checkExpressionValueIsNotNull(model, "model");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 0;
        Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = 0;
        List<C2302961EyR> listLIZ = model.LIZ().LIZ();
        int i = 1;
        if (listLIZ != null) {
            for (C2302961EyR c2302961EyR : listLIZ) {
                Regex regex = BtmFormatUtils.LIZ;
                String strLIZ = c2302961EyR.LIZ();
                if (strLIZ != null && (strReplace = BtmFormatUtils.LIZ.replace(strLIZ, "")) != null) {
                    List<C2302671Exy> listLIZLLL2 = model.LIZ().LIZLLL();
                    if (listLIZLLL2 != null) {
                        for (C2302671Exy c2302671Exy : listLIZLLL2) {
                            String strLIZ2 = c2302671Exy.LIZ();
                            if (strLIZ2 != null) {
                                this.LIZLLL.put(strLIZ2, c2302671Exy);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    List<C2302721Ey3> listLIZJ = c2302961EyR.LIZJ();
                    if (listLIZJ != null) {
                        for (C2302721Ey3 c2302721Ey3 : listLIZJ) {
                            if (c2302721Ey3.LJ() == ParamType.ENUM && c2302721Ey3.LJII() == ValueType.INT) {
                                List<Object> listLIZLLL3 = c2302721Ey3.LIZLLL();
                                if (listLIZLLL3 != null) {
                                    arrayList = new ArrayList();
                                    for (Object obj : listLIZLLL3) {
                                        if (!(obj instanceof String)) {
                                            obj = null;
                                        }
                                        String str = (String) obj;
                                        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
                                            arrayList.add(intOrNull);
                                        }
                                    }
                                } else {
                                    arrayList = null;
                                }
                                c2302721Ey3.LJIIIZ(arrayList);
                            }
                            if (!Intrinsics.areEqual(c2302721Ey3.LIZIZ(), "") && c2302721Ey3.LJ() != ParamType.UNDEFINED && c2302721Ey3.LJII() != ValueType.UNDEFINED && ((c2302721Ey3.LJ() != ParamType.ENUM || ((listLIZLLL = c2302721Ey3.LIZLLL()) != null && !listLIZLLL.isEmpty())) && c2302721Ey3.LIZ() == i)) {
                                String versionName = BtmHostDependManager.INSTANCE.getVersionName();
                                for (String str2 : c2302721Ey3.LJIIIIZZ()) {
                                    if (!(StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "=", false, 2, (Object) null) & StringsKt__StringsJVMKt.endsWith$default(str2, versionName, false, 2, null))) {
                                        if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) ">", false, 2, (Object) null)) {
                                            String strReplace2 = this.LJ.replace(str2, "");
                                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) versionName, new String[]{"."}, false, 0, 6, (Object) null);
                                            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strReplace2, new String[]{"."}, false, 0, 6, (Object) null);
                                            int size = listSplit$default.size();
                                            int size2 = listSplit$default2.size();
                                            int iMin = Math.min(size, size2);
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 < iMin) {
                                                    Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default.get(i2));
                                                    int iIntValue2 = -1;
                                                    if (intOrNull2 != null) {
                                                        iIntValue = intOrNull2.intValue();
                                                    } else {
                                                        iIntValue = -1;
                                                    }
                                                    Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull((String) listSplit$default2.get(i2));
                                                    if (intOrNull3 != null) {
                                                        iIntValue2 = intOrNull3.intValue();
                                                    }
                                                    iCompare = Intrinsics.compare(iIntValue, iIntValue2);
                                                    if (iCompare != 0) {
                                                        break;
                                                    } else {
                                                        i2++;
                                                    }
                                                } else {
                                                    iCompare = Intrinsics.compare(size, size2);
                                                    break;
                                                }
                                            }
                                            if (iCompare > 0) {
                                            }
                                        }
                                    }
                                    c2302721Ey3.LJIIIIZZ = this.LIZLLL.get(c2302721Ey3.LIZIZ());
                                    arrayList2.add(c2302721Ey3);
                                }
                            }
                            i = 1;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        intRef.element++;
                        this.LIZIZ.put(strReplace, new C2302581Exp(arrayList2, c2302961EyR.LIZLLL()));
                    } else {
                        intRef2.element++;
                    }
                    i = 1;
                }
            }
        }
        ((ArrayList) this.LIZJ).addAll(model.LIZ().LIZIZ());
        C2302661Exx.LIZ = model.LIZ().LIZJ();
        Set<String> setKeySet = this.LIZLLL.keySet();
        Intrinsics.checkExpressionValueIsNotNull(setKeySet, "shouldCheckBcm.keys");
        C2302631Exu.LIZ = setKeySet;
        if (!this.LIZIZ.isEmpty()) {
            this.LIZ.set(3);
            ALogger.INSTANCE.bcm("ParamsChecker_RuleStore", false, new ALambdaS166S0400000_50(this, model, intRef, intRef2, 0));
        }
    }
}
