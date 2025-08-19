package com.bytedance.android.gamecp.business.gamedetail.util;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class GameDetailNetDispatchForceUtil {
    public static final GameDetailNetDispatchForceUtil LIZ = new GameDetailNetDispatchForceUtil();
    public static final Set<Integer> LIZIZ = new LinkedHashSet();

    public final synchronized void LIZ() {
        Iterator<Integer> it = LIZIZ.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            MessageQueueUtil messageQueueUtil = MessageQueueUtil.LIZ;
            MessageQueueUtil.LIZJ(iIntValue);
        }
        LIZIZ.clear();
    }

    public final synchronized void LIZIZ() {
        MessageQueueUtil messageQueueUtil = MessageQueueUtil.LIZ;
        int iLIZIZ = MessageQueueUtil.LIZIZ();
        if (iLIZIZ != -1) {
            LIZIZ.add(Integer.valueOf(iLIZIZ));
            messageQueueUtil.LIZ((GameDetailNetDispatchForceUtil$startDispatch$2) new Function0<Unit>() { // from class: com.bytedance.android.gamecp.business.gamedetail.util.GameDetailNetDispatchForceUtil$startDispatch$2
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    GameDetailNetDispatchForceUtil.LIZ.LIZ();
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
