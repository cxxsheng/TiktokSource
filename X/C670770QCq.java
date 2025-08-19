package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0QCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670770QCq {
    public static final String LIZ;

    static {
        String str;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null && iMiddleWareHostContext.isBoe()) {
            str = "tosv-boe.byted.org";
        } else {
            ((Boolean) C669250Q6u.LIZIZ.getValue(null, C669250Q6u.LIZ[0])).booleanValue();
            str = "lf-webcast-sourcecdn-tos.bytegecko.com";
        }
        sb.append(str);
        sb.append("/obj/");
        IMiddleWareHostContext iMiddleWareHostContext2 = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext2 != null && iMiddleWareHostContext2.isBoe()) {
            str2 = "gecko-internal/10893";
        } else {
            ((Boolean) C669250Q6u.LIZIZ.getValue(null, C669250Q6u.LIZ[0])).booleanValue();
            str2 = "byte-gurd-source/10181";
        }
        sb.append(str2);
        sb.append("/gecko/resource/webcast_multilink_layout_config_resource");
        LIZ = StringBuilderCache.release(sb);
    }
}
