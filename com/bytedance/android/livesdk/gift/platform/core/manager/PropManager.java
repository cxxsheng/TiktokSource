package com.bytedance.android.livesdk.gift.platform.core.manager;

import X.C1486800ogV;
import X.C1649330sue;
import X.C918490Zts;
import X.InterfaceC1486810ogW;
import X.InterfaceC1648080ssd;
import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.model.IProp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes27.dex */
public final class PropManager {
    public static final long LIZLLL = TimeUnit.DAYS.toSeconds(1);
    public static PropManager LJ;
    public final List<IProp> LIZ = new ArrayList();
    public final List<InterfaceC1648080ssd> LIZIZ = new ArrayList();
    public boolean LIZJ = false;

    public enum ExpirePropShowType {
        TOAST,
        RED_DOT
    }

    public static synchronized PropManager LIZIZ() {
        if (LJ == null) {
            LJ = new PropManager();
        }
        return LJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ(ExpirePropShowType expirePropShowType) {
        String secUid = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getSecUid();
        if (TextUtils.isEmpty(secUid)) {
            return false;
        }
        HashMap<String, String> mapLJIJ = C1649330sue.LJIJ();
        HashMap map = (HashMap) C1649330sue.LJJLIIJ.getValue(null, C1649330sue.LIZ[66]);
        if (!C1649330sue.LJIJ().containsKey(secUid)) {
            mapLJIJ.put(secUid, String.valueOf(0L));
            map.put(secUid, String.valueOf(0L));
        }
        if (expirePropShowType == ExpirePropShowType.RED_DOT) {
            long jLJI = C918490Zts.LJI(mapLJIJ.get(secUid), 0L);
            if (jLJI < 0 || (System.currentTimeMillis() / 86400000) - (jLJI / 86400000) < 1) {
                return false;
            }
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                IProp iProp = (IProp) it.next();
                if (iProp.getNextExpire() > 0) {
                    long nextExpire = (iProp.getNextExpire() - (System.currentTimeMillis() / 1000)) - iProp.getNowTimeDiff();
                    if (iProp.getGift().getDiamondCount() > 0 && nextExpire < LIZLLL * 2) {
                        return true;
                    }
                }
            }
        } else {
            long jLJI2 = C918490Zts.LJI((String) map.get(secUid), 0L);
            if (jLJI2 < 0 || (System.currentTimeMillis() / 86400000) - (jLJI2 / 86400000) < 1) {
                return false;
            }
            Iterator it2 = ((ArrayList) this.LIZ).iterator();
            while (it2.hasNext()) {
                IProp iProp2 = (IProp) it2.next();
                if (iProp2.getNextExpire() > 0) {
                    long nextExpire2 = (iProp2.getNextExpire() - (System.currentTimeMillis() / 1000)) - iProp2.getNowTimeDiff();
                    if (iProp2.getGift().getDiamondCount() > 0 && nextExpire2 < LIZLLL * 2) {
                        map.put(secUid, String.valueOf(System.currentTimeMillis()));
                        C1649330sue.LJJLIIJ.setValue(null, C1649330sue.LIZ[66], map);
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
