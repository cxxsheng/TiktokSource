package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.08II, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08II<T> implements Observer {
    public static final C08II<T> a = new C08II<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePlayerClient, update isMute: ");
        sb.append(obj);
        ALogger.i("AdventureMediaManager", StringBuilderCache.release(sb));
    }
}
