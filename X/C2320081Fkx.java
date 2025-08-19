package X;

import com.bytedance.mira.log.MiraLogger;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1Fkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320081Fkx {
    public static C2320081Fkx LIZJ;
    public final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();

    public static C2320081Fkx LIZIZ() {
        if (LIZJ == null) {
            synchronized (C2320081Fkx.class) {
                if (LIZJ == null) {
                    LIZJ = new C2320081Fkx();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZLLL(String str) {
        this.LIZIZ.remove(str);
    }

    public final void LIZ(String str) {
        Integer num;
        int iIntValue = 0;
        if (this.LIZIZ.containsKey(str) && (num = this.LIZIZ.get(str)) != null) {
            iIntValue = num.intValue();
        }
        this.LIZIZ.put(str, Integer.valueOf(iIntValue + 1));
    }

    public final boolean LIZJ(String str) {
        int iIntValue;
        Integer num;
        Integer num2;
        int iIntValue2 = -1;
        if (this.LIZ.containsKey(str) && (num2 = this.LIZ.get(str)) != null) {
            iIntValue2 = num2.intValue();
        }
        if (this.LIZIZ.containsKey(str) && (num = this.LIZIZ.get(str)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        MiraLogger.LIZ("mira/morpheus", String.format("interrupted check : stat = %d , flag = %d", Integer.valueOf(iIntValue2), Integer.valueOf(iIntValue)));
        if (iIntValue2 != 2 && iIntValue2 != 4 && iIntValue <= 1) {
            return false;
        }
        return true;
    }
}
