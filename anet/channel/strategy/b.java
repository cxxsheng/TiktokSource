package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.util.ALog;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public class b implements IStrategyInstance {
    public final a a = new a();

    @Override // anet.channel.strategy.IStrategyInstance
    public void notifyConnEvent(String str, IConnStrategy iConnStrategy, ConnEvent connEvent) {
    }

    @Override // anet.channel.strategy.IStrategyInstance
    public List<IConnStrategy> getConnStrategyListByHost(String str) {
        if (TextUtils.isEmpty(str)) {
            return Collections.emptyList();
        }
        List<IConnStrategy> listA = this.a.a(str);
        if (listA.isEmpty()) {
            ALog.d("awcn.StrategyCenter", "getConnStrategyListByHost", "host", str, "result", listA);
            return listA;
        }
        if (ALog.isPrintLog(1)) {
            ALog.d("awcn.StrategyCenter", "getConnStrategyListByHost", "host", str, "result", listA);
        }
        return listA;
    }
}
