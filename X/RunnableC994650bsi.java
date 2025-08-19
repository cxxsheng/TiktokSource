package X;

import com.ss.android.ugc.aweme.bizmodule.fullfeed.cache.NearbyFeedCacheManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC994650bsi implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List<Aweme> a;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC994650bsi(List<? extends Aweme> list) {
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int size;
        Lazy lazy = NearbyFeedCacheManager.a;
        if (!((Boolean) NearbyFeedCacheManager.a.getValue()).booleanValue() || C1006140cBF.LJIIIZ() != null || C1006140cBF.LIZ() == null || (size = this.a.size()) <= 3) {
            return;
        }
        int i = size - 1;
        Aweme aweme = this.a.get(i);
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Lazy lazy2 = NearbyFeedCacheManager.c;
        if (((HashSet) lazy2.getValue()).contains(Integer.valueOf(aweme.getAwemeType()))) {
            NearbyFeedCacheManager.LIZ(this.a.get(i));
            return;
        }
        int i2 = size - 2;
        Aweme aweme2 = this.a.get(i2);
        Intrinsics.checkNotNullParameter(aweme2, "aweme");
        if (((HashSet) lazy2.getValue()).contains(Integer.valueOf(aweme2.getAwemeType()))) {
            NearbyFeedCacheManager.LIZ(this.a.get(i2));
        }
    }
}
