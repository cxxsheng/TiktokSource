package X;

import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponLog;
import com.bytedance.locallife.aweme.groupon.basic.utils.log.GrouponTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bJ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972560bJ5 {
    public static final void LIZ(String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        GrouponTag moduleTag = GrouponTag.HOMEPAGE_REFRESH;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(" thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        String msg2 = StringBuilderCache.release(sb);
        Lazy lazy = GrouponLog.LIZ;
        Intrinsics.checkNotNullParameter(moduleTag, "moduleTag");
        Intrinsics.checkNotNullParameter(msg2, "msg");
        moduleTag.getTag();
        if (map != null) {
            GrouponLog.LIZIZ(msg2, map);
        }
    }
}
