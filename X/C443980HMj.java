package X;

import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.net.NetworkInterface;
import java.util.Enumeration;

/* renamed from: X.0HMj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443980HMj {
    public static Enumeration LIZ(NetworkInterface networkInterface) {
        if (HeliosOptimize.shouldSkip(100031, networkInterface)) {
            return networkInterface.getInetAddresses();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(100031, networkInterface, objArr)) {
            return networkInterface.getInetAddresses();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Enumeration;");
        extraInfo.setHashTokenValue(1407400210);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100031, "java/net/NetworkInterface", "getInetAddresses", networkInterface, objArr, "java.util.Enumeration", extraInfo);
        return resultPreInvoke.isIntercept() ? (Enumeration) resultPreInvoke.getReturnValue() : networkInterface.getInetAddresses();
    }
}
