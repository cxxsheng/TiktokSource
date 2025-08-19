package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1151130fx6 extends XCoreBridgeMethod {
    public abstract void LIZ(XReadableMap xReadableMap, C1151110fx4 c1151110fx4, XBridgePlatformType xBridgePlatformType);

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public final void handle(XReadableMap xReadableMap, XBridgeMethod.Callback callback, XBridgePlatformType xBridgePlatformType) {
        String str;
        if (C1151120fx5.LIZ <= 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle ");
            sb.append(getName());
            sb.append(' ');
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                str = "同步，主线程";
            } else {
                str = "异步，非主线程";
            }
            sb.append(str);
            StringBuilderCache.release(sb);
        }
        LIZ(xReadableMap, new C1151110fx4(callback), xBridgePlatformType);
    }
}
