package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.op.standard.SearchServiceToken;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gnh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183740gnh {
    public static final C1183740gnh LIZ = new C1183740gnh();
    public static final Map<String, SearchServiceToken> LIZIZ = new LinkedHashMap();
    public static volatile boolean LIZJ = true;

    public static void LIZ(String str, String str2) {
        Lazy lazy = SearchTools.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Search Token Check key(");
        sb.append(str);
        sb.append(") with ");
        sb.append(str2);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) SearchTools.LJI.getValue()).booleanValue()) {
            final RuntimeException runtimeException = new RuntimeException(msg);
            SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0gnm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    throw runtimeException;
                }
            });
        }
    }
}
