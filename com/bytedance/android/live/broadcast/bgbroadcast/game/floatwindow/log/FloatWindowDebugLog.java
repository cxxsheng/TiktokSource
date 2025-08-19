package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log;

import X.AbstractC1456340ntN;
import X.AbstractC1587520rIx;
import X.C1452940nnt;
import X.C1456530ntg;
import X.C1484260ocP;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.message.MessageSource;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class FloatWindowDebugLog {
    @JvmStatic
    public static final void LIZ(List<? extends AbstractC1587520rIx<?>> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!FloatWindowSetting.LJ().LJII) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((AbstractC1587520rIx) it.next()).LJIIIIZZ().longValue() == 1) {
                C1456530ntg c1456530ntg = new C1456530ntg(MessageSource.PERFORMANCE_TEMP, "设备发热，可能影响开播，建议采取降温措施", 0, AFLambdaS328S0000000_30.get$arr$(97));
                c1456530ntg.LJ(new AbstractC1456340ntN() { // from class: X.0nnl
                    @Override // X.AbstractC1456340ntN
                    public final void LIZJ() {
                        int iIntValue;
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtJl1;
                        InterfaceC1162204Zt<Integer> interfaceC1162204ZtJl12;
                        C1457080nuZ c1457080nuZLIZ = C1452940nnt.LIZ();
                        if (c1457080nuZLIZ != null && (interfaceC1162204ZtJl12 = c1457080nuZLIZ.jl1()) != null) {
                            iIntValue = interfaceC1162204ZtJl12.getValue().intValue();
                        } else {
                            iIntValue = 0;
                        }
                        C1457080nuZ c1457080nuZLIZ2 = C1452940nnt.LIZ();
                        if (c1457080nuZLIZ2 != null && (interfaceC1162204ZtJl1 = c1457080nuZLIZ2.jl1()) != null) {
                            interfaceC1162204ZtJl1.setValue(Integer.valueOf(iIntValue + 1));
                        }
                    }
                });
                C1452940nnt.LIZJ(c1456530ntg);
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        if (FloatWindowSetting.LJ().LJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(tag);
            sb.append(' ');
            sb.append(content);
            C1484260ocP.LIZLLL("FloatWindowDebugLog", StringBuilderCache.release(sb), false);
        }
    }
}
