package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0oU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1479060oU1 {
    public static String LIZ() {
        if (!((IMiddleWareHostContext) ServiceManager.LJIIJ(IHostContext.class)).isBoe()) {
            return "webcast-open.amemv.com";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("webcast-open.amemv.com");
        sb.append(".boe-gateway.byted.org");
        return StringBuilderCache.release(sb);
    }
}
