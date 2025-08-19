package com.bytedance.android.live.openplatform.impl.miniappaudience.shelf;

import X.AbstractC1465370o7w;
import X.C04YG;
import X.C1470590oGM;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ExplainCardSupplementInfo;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ShelfCardAtmosphereSyncData;
import com.bytedance.android.livesdk.wrds.syncdata.openplatform.ShelfCardSupplementSyncData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AudienceShelfSupplementInfoContextService extends AbstractC1465370o7w {
    public final Map<Long, ShelfCardAtmosphereSyncData> a;
    public final Map<Long, ShelfCardSupplementSyncData> b;

    public final void LJIIIIZZ() {
        InterfaceC1702406ep interfaceC1702406ep;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406ep = (InterfaceC1702406ep) roomContextLIZLLL.L9.LIZ(roomContextLIZLLL, RoomContext.S9[59])) != null) {
            interfaceC1702406ep.LIZ(new ALambdaS914S0100000_30(this, 953));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceShelfSupplementInfoContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new LinkedHashMap();
        this.b = new LinkedHashMap();
    }

    public static int LJII(ShelfCardSupplementSyncData shelfCardSupplementSyncData) {
        Object next;
        List<Integer> listLJIIIZ = C1470590oGM.LIZ.getValue().LJIIIZ();
        if (listLJIIIZ != null) {
            Iterator<T> it = listLJIIIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    int iIntValue = ((Number) next).intValue();
                    Map<Integer, ExplainCardSupplementInfo> map = shelfCardSupplementSyncData.c;
                    if (map != null && map.containsKey(Integer.valueOf(iIntValue))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Integer num = (Integer) next;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
        return -1;
    }

    public final ExplainCardSupplementInfo LJI(Long l) {
        int iLJII;
        Map<Integer, ExplainCardSupplementInfo> map;
        ShelfCardSupplementSyncData shelfCardSupplementSyncData = (ShelfCardSupplementSyncData) ((LinkedHashMap) this.b).get(l);
        if (shelfCardSupplementSyncData == null || (iLJII = LJII(shelfCardSupplementSyncData)) == -1 || (map = shelfCardSupplementSyncData.c) == null) {
            return null;
        }
        return map.get(Integer.valueOf(iLJII));
    }
}
