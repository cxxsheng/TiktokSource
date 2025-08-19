package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c5Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002610c5Y {
    public final String LIZ;

    public C1002610c5Y(String repoNamePrefix) {
        Intrinsics.checkNotNullParameter(repoNamePrefix, "repoNamePrefix");
        this.LIZ = repoNamePrefix;
    }

    public final Keva LIZ(String repoName) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(repoName);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }
}
