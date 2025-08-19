package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.express.ExprRunner;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.base.models.ExprResponse;
import com.bytedance.ruler.base.models.RuleHardCodeModel;
import com.bytedance.ruler.model.RuleModel;
import com.google.gson.JsonElement;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C718302kU {
    public final C027W LIZ;

    public C718302kU(C027W c027w) {
        this.LIZ = c027w;
    }

    public static C718202kT LIZ(C027W c027w, ExprRunner exprRunner, RuleModel ruleModel) {
        boolean z;
        ExprResponse exprResponseLIZ;
        RuleHardCodeModel ruleHardCodeModel;
        boolean z2;
        JsonElement jsonElementLIZIZ;
        int size;
        Iterator<RuleModel> it;
        InterfaceC718402kV interfaceC718402kV;
        String strLIZ = null;
        C722402l9 c722402l9 = new C722402l9(201, "cel expression is empty.", null, null, null, 28);
        ArrayList arrayList = new ArrayList();
        boolean z3 = false;
        z3 = false;
        int size2 = 0;
        z3 = false;
        if (!TextUtils.isEmpty(ruleModel.LIZ())) {
            if (C721202kx.LJIIZILJ && (interfaceC718402kV = ruleModel.f) != null) {
                C718802kZ c718802kZ = new C718802kZ();
                try {
                    exprResponseLIZ = new ExprResponse(interfaceC718402kV.LIZ(c027w), (Throwable) null, 0, 14);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.rul3.exe.QuickExecutor", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                    exprResponseLIZ = new ExprResponse((Object) null, th, 113, 5);
                }
                c718802kZ.LIZ();
                C718702kY c718702kY = ExprRunner.LJFF;
                String strLIZ2 = ruleModel.LIZ();
                if (strLIZ2 == null) {
                    Intrinsics.throwNpe();
                }
                String str = C721202kx.LJIILJJIL;
                c718702kY.getClass();
                C718702kY.LIZ(exprResponseLIZ, 0, 0, 1, strLIZ2, str, c718802kZ);
            } else {
                if (ruleModel.e != null && (!r8.isEmpty())) {
                    List<? extends InterfaceC719102kc> list = ruleModel.e;
                    if (list == null) {
                        Intrinsics.throwNpe();
                    }
                    String strLIZ3 = ruleModel.LIZ();
                    if (strLIZ3 == null) {
                        Intrinsics.throwNpe();
                    }
                    exprRunner.getClass();
                    C718802kZ c718802kZ2 = new C718802kZ();
                    try {
                        HashMap<String, RuleHardCodeModel> map = exprRunner.LIZ.LIZLLL.LIZ;
                        if (map != null) {
                            ruleHardCodeModel = map.get(strLIZ3);
                        } else {
                            ruleHardCodeModel = null;
                        }
                        if (C715502k2.LIZ && ruleHardCodeModel != null) {
                            exprResponseLIZ = exprRunner.LIZJ(strLIZ3, c027w, c718802kZ2, ruleHardCodeModel).getFirst();
                        } else {
                            exprRunner.LIZJ.getClass();
                            exprResponseLIZ = ExprRunner.LIZLLL(exprRunner, C718502kW.LIZ(list, c027w, c718802kZ2), 0, null, 14);
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.express.ExprRunner", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                        exprResponseLIZ = ExprRunner.LIZLLL(exprRunner, null, 100, th2, 5);
                    }
                    c718802kZ2.LIZ();
                    C718702kY c718702kY2 = ExprRunner.LJFF;
                    String str2 = exprRunner.LIZLLL;
                    c718702kY2.getClass();
                    C718702kY.LIZ(exprResponseLIZ, 1, 1, 0, strLIZ3, str2, c718802kZ2);
                } else {
                    String strLIZ4 = ruleModel.LIZ();
                    if (strLIZ4 == null) {
                        Intrinsics.throwNpe();
                    }
                    exprResponseLIZ = exprRunner.LIZ(c027w, strLIZ4);
                }
            }
            if (exprResponseLIZ.getCode() == 0 && Intrinsics.areEqual(exprResponseLIZ.getResult(), Boolean.TRUE)) {
                z2 = true;
            } else {
                z2 = false;
            }
            int code = exprResponseLIZ.getCode();
            String str3 = exprResponseLIZ.LIZLLL;
            Throwable th3 = exprResponseLIZ.LJ;
            if (z2) {
                jsonElementLIZIZ = ruleModel.LIZIZ();
            } else {
                jsonElementLIZIZ = null;
            }
            c722402l9 = new C722402l9(code, str3, null, th3, jsonElementLIZIZ, 4);
            if (exprResponseLIZ.getCode() == 0 && Intrinsics.areEqual(exprResponseLIZ.getResult(), Boolean.TRUE)) {
                z = true;
                List<RuleModel> list2 = ruleModel.g;
                if (list2 != null && (it = list2.iterator()) != null) {
                    while (it.hasNext()) {
                        C718202kT c718202kTLIZ = LIZ(c027w, exprRunner, it.next());
                        arrayList.add(c718202kTLIZ);
                        if (!c718202kTLIZ.LIZIZ) {
                            break;
                        }
                        c722402l9 = c718202kTLIZ.LIZ;
                    }
                }
                int i = ruleModel.f8108m;
                if (i == 1 || i == 0) {
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("space", ruleModel.k), TuplesKt.to("strategy", ruleModel.j), TuplesKt.to("policy", ruleModel.getKey()));
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("space", "strategy", "policy");
                    List<String> list3 = ruleModel.l;
                    if (list3 != null) {
                        for (String str4 : list3) {
                            mapMutableMapOf.put(str4, String.valueOf(c027w.getValue(str4)));
                            listMutableListOf.add(str4);
                        }
                    }
                    strLIZ = C1250830iXu.LIZ(listMutableListOf, mapMutableMapOf);
                    List listLIZ = C718902ka.LIZ(strLIZ);
                    if (listLIZ != null) {
                        size = listLIZ.size() - 1;
                    } else {
                        size = -1;
                    }
                    if (ruleModel.n == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    long jNanoTime = System.nanoTime() - (ruleModel.o * 1000000000);
                    int i2 = 0;
                    while (true) {
                        if (size >= 0) {
                            if (listLIZ == null) {
                                Intrinsics.throwNpe();
                            }
                            if (((Number) listLIZ.get(size)).longValue() < jNanoTime) {
                                break;
                            }
                            i2++;
                            if (i2 >= ruleModel.n) {
                                z = true;
                                break;
                            }
                            size--;
                        } else if (listLIZ != null) {
                            break;
                        }
                    }
                    size2 = listLIZ.size();
                    if (i2 < size2) {
                        List arrayList2 = new ArrayList();
                        if (i2 > 0) {
                            if (listLIZ == null) {
                                Intrinsics.throwNpe();
                            }
                            arrayList2 = listLIZ.subList((size2 - i2) - 1, size2 - 1);
                        }
                        if (arrayList2.size() <= 0) {
                            ((ConcurrentHashMap) C718902ka.LIZ).remove(strLIZ);
                            InterfaceC724002lP interfaceC724002lP = C718902ka.LIZIZ;
                            if (interfaceC724002lP != null) {
                                interfaceC724002lP.remove(strLIZ);
                            }
                        } else {
                            ((ConcurrentHashMap) C718902ka.LIZ).put(strLIZ, arrayList2);
                            InterfaceC724002lP interfaceC724002lP2 = C718902ka.LIZIZ;
                            if (interfaceC724002lP2 != null) {
                                interfaceC724002lP2.putString(strLIZ, CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                            }
                        }
                    }
                    z3 = true;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        c722402l9.LIZJ = ruleModel;
        return new C718202kT(c722402l9, z, z3, strLIZ);
    }
}
