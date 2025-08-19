package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.subdatacontext.PkBaseResult;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20916716mQ {
    public final InterfaceC20901816k1 LIZ;

    public C20916716mQ(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final Map<String, PkBaseResult> LIZ(Map<String, ? extends IBattleUserInfo> map) {
        PkBaseResult pkBaseResult;
        C20880916ge c20880916geLLLLZLL;
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        Integer numValueOf;
        C20880916ge c20880916geLLLLZLL2;
        C20880916ge c20880916geLLLLZLL3;
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        PkBaseResult pkBaseResult2 = PkBaseResult.NOT_FINISH;
        String key = null;
        for (Map.Entry<String, ? extends IBattleUserInfo> entry : map.entrySet()) {
            String key2 = entry.getKey();
            InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
            if (interfaceC20901816k1 != null && (c20880916geLLLLZLL3 = interfaceC20901816k1.LLLLZLL()) != null) {
                strLIZJ2 = c20880916geLLLLZLL3.LIZJ();
            } else {
                strLIZJ2 = null;
            }
            if (Intrinsics.areEqual(key2, strLIZJ2)) {
                InterfaceC20901816k1 interfaceC20901816k12 = this.LIZ;
                if (interfaceC20901816k12 != null && (c20880916geLLLLZLL2 = interfaceC20901816k12.LLLLZLL()) != null) {
                    strLIZJ3 = c20880916geLLLLZLL2.LIZJ();
                } else {
                    strLIZJ3 = null;
                }
                IBattleUserInfo iBattleUserInfo = map.get(strLIZJ3);
                if (iBattleUserInfo != null) {
                    numValueOf = Integer.valueOf(iBattleUserInfo.getPkResult());
                } else {
                    numValueOf = null;
                }
                int iOrdinal = IBattleUserInfo.PKResult.PKVictory.ordinal();
                if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
                    pkBaseResult2 = PkBaseResult.WIN;
                } else {
                    int iOrdinal2 = IBattleUserInfo.PKResult.PKFail.ordinal();
                    if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
                        pkBaseResult2 = PkBaseResult.LOSE;
                    } else {
                        int iOrdinal3 = IBattleUserInfo.PKResult.PKTie.ordinal();
                        if (numValueOf != null && numValueOf.intValue() == iOrdinal3) {
                            pkBaseResult2 = PkBaseResult.EVEN;
                        } else {
                            pkBaseResult2 = PkBaseResult.NOT_FINISH;
                        }
                    }
                }
            } else {
                key = entry.getKey();
            }
        }
        int i = C20916616mP.LIZ[pkBaseResult2.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    pkBaseResult = PkBaseResult.NOT_FINISH;
                } else {
                    pkBaseResult = PkBaseResult.EVEN;
                }
            } else {
                pkBaseResult = PkBaseResult.WIN;
            }
        } else {
            pkBaseResult = PkBaseResult.LOSE;
        }
        InterfaceC20901816k1 interfaceC20901816k13 = this.LIZ;
        if (interfaceC20901816k13 != null && (c20880916geLLLLZLL = interfaceC20901816k13.LLLLZLL()) != null && (strLIZJ = c20880916geLLLLZLL.LIZJ()) != null) {
            map2.put(strLIZJ, pkBaseResult2);
        }
        if (key != null) {
            map2.put(key, pkBaseResult);
        }
        return map2;
    }
}
