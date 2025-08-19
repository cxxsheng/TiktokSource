package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B1V, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B1V<T> implements Observer {
    public static final C1B1V<T> a = new C1B1V<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String id = ((FeedPlayBaseParam) obj).getId();
        C1B1T.LIZ.getClass();
        if (Intrinsics.areEqual(id, C1B1T.LIZIZ())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme play failed: ");
            sb.append(C1B1T.LIZIZ());
            C1B1T.LIZLLL(502, StringBuilderCache.release(sb));
        }
    }
}
