package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.android.livesdk.config.LIVE_ROOM_WEAK_NET_CONFIG;
import com.bytedance.android.livesdk.config.WeakNetRoomConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Zvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919750Zvu {
    public static final WeakNetRoomConfig LIZ = LIVE_ROOM_WEAK_NET_CONFIG.INSTANCE.getValue();

    @JvmStatic
    public static final boolean LIZ() {
        Integer numValueOf;
        ITTNetNQEConfigHelper tTNetNQEConfigHelper;
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null && (tTNetNQEConfigHelper = iMiddlewareHostApp.getTTNetNQEConfigHelper()) != null) {
            numValueOf = Integer.valueOf(tTNetNQEConfigHelper.getEffectiveConnectionType());
        } else {
            numValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("effectiveConnectionType = ");
        sb.append(numValueOf);
        ALogger.i("LiveRoomReEnterUtils", StringBuilderCache.release(sb));
        if (numValueOf != null) {
            if (numValueOf.intValue() == -1 || numValueOf.intValue() == 1 || numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                return true;
            }
            return false;
        }
        return false;
    }
}
