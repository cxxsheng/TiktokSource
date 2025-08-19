package X;

import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC788010Uou implements Runnable {
    public CallbackRunnable _d_p;
    public final String a;
    public final Set<C788020Uov> b;
    public final /* synthetic */ AbstractC787990Uos c;

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.b.isEmpty()) {
            AbstractC787990Uos abstractC787990Uos = this.c;
            String requestType = this.a;
            Set<C788020Uov> queryDatas = this.b;
            abstractC787990Uos.getClass();
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(queryDatas, "queryDatas");
            for (C788020Uov c788020Uov : queryDatas) {
                LruCache lruCache = (LruCache) ((LinkedHashMap) AbstractC787990Uos.LIZ).get(requestType);
                if (lruCache != null) {
                    lruCache.put(requestType, c788020Uov);
                }
            }
        }
    }

    public RunnableC788010Uou(AbstractC787990Uos abstractC787990Uos, String requestType) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        this.c = abstractC787990Uos;
        this.a = requestType;
        this.b = new LinkedHashSet();
    }

    public final void LIZ(C788020Uov data, Object byForce) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(byForce, "byForce");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addQueryData msgId ");
        Message message = data.LIZJ;
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append("  requestType ");
        sb.append(data.LIZ);
        sb.append(" contains ");
        sb.append(this.b.contains(data));
        StringBuilderCache.release(sb);
        this.b.add(data);
    }
}
