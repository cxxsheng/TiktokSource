package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14BT, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14BT {
    public static final C19901612n5 LIZ = new LruCache<String, HashSet<String>>() { // from class: X.12n5
        @Override // android.util.LruCache
        public final HashSet<String> create(String str) {
            return new HashSet<>();
        }
    };

    public static void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.identityHashCode(aweme));
        sb.append(':');
        sb.append(aweme.getAid());
        LIZ.get(String.valueOf(ComplianceServiceProvider.antiAddictionService().LJFF())).add(StringBuilderCache.release(sb));
    }
}
