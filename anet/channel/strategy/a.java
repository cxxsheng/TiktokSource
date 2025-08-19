package anet.channel.strategy;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.InetAddress;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class a {
    /* renamed from: anet_channel_strategy_a_-111676563_java_net_InetAddress_getHostAddress, reason: not valid java name */
    public static String m88x8fc79661(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-111676563);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    private boolean a(ConnProtocol connProtocol) {
        if (!connProtocol.protocol.equalsIgnoreCase("https") && !connProtocol.protocol.equalsIgnoreCase("h2s") && TextUtils.isEmpty(connProtocol.publicKey)) {
            return false;
        }
        return true;
    }

    public List<IConnStrategy> a(String str) {
        int i;
        if (!TextUtils.isEmpty(str) && anet.channel.strategy.a.a.b(str)) {
            if (ALog.isPrintLog(1)) {
                ALog.d("awcn.LocalDnsStrategyTable", "try resolve ip with local dns", null, "host", str);
            }
            LinkedList linkedList = new LinkedList();
            try {
                String strM88x8fc79661 = m88x8fc79661(InetAddress.getByName(str));
                ConnProtocol connProtocol = StrategyTemplate.getInstance().getConnProtocol(str);
                if (connProtocol != null) {
                    if (!a(connProtocol)) {
                        i = 80;
                    } else {
                        i = 443;
                    }
                    linkedList.add(IPConnStrategy.a(strM88x8fc79661, i, connProtocol, 0, 0, 1, 45000));
                }
                linkedList.add(IPConnStrategy.a(strM88x8fc79661, 80, ConnProtocol.HTTP, 0, 0, 0, 0));
                linkedList.add(IPConnStrategy.a(strM88x8fc79661, 443, ConnProtocol.HTTPS, 0, 0, 0, 0));
                if (ALog.isPrintLog(1)) {
                    ALog.d("awcn.LocalDnsStrategyTable", "resolve ip by local dns", null, "host", str, "ip", strM88x8fc79661, "list", linkedList);
                }
            } catch (Exception unused) {
                if (ALog.isPrintLog(1)) {
                    ALog.d("awcn.LocalDnsStrategyTable", "resolve ip by local dns failed", null, "host", str);
                }
            }
            ALog.i("awcn.LocalDnsStrategyTable", "get local strategy", null, "strategyList", linkedList);
            return linkedList;
        }
        return Collections.emptyList();
    }
}
