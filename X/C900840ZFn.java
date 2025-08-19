package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900840ZFn {
    public static final C900840ZFn LIZ = new C900840ZFn();
    public static final Map<Integer, InterfaceC1170300gS1> LIZIZ = new ConcurrentHashMap();

    public static InterfaceC1170300gS1 LIZ(int i) {
        return (InterfaceC1170300gS1) ((ConcurrentHashMap) LIZIZ).get(Integer.valueOf(i));
    }

    public final void LIZIZ(InterfaceC1170300gS1 tabFeedProvider) {
        Intrinsics.checkNotNullParameter(tabFeedProvider, "tabFeedProvider");
        Lazy lazy = SearchTools.LIZ;
        if (SearchTools.LJIJ()) {
            if (((ConcurrentHashMap) LIZIZ).containsKey(Integer.valueOf(tabFeedProvider.getFeedType()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("feedType=");
                sb.append(tabFeedProvider.getFeedType());
                sb.append("的Feed容器类型已经注册了");
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        ((ConcurrentHashMap) LIZIZ).put(Integer.valueOf(tabFeedProvider.getFeedType()), tabFeedProvider);
    }
}
