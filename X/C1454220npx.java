package X;

import com.bytedance.android.live.broadcast.api.scope.BroadcastInstanceScope;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0npx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454220npx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BroadcastInstanceScope broadcastInstanceScope, String scopeTag, String source) {
        Intrinsics.checkNotNullParameter(broadcastInstanceScope, "<this>");
        Intrinsics.checkNotNullParameter(scopeTag, "scopeTag");
        Intrinsics.checkNotNullParameter(source, "source");
        if (C21234017wV.LIZIZ(broadcastInstanceScope)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scopeTag);
            sb.append(' ');
            sb.append(broadcastInstanceScope.hashCode());
            sb.append(" is entered when ");
            sb.append(source);
            ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(scopeTag);
        sb2.append(' ');
        sb2.append(broadcastInstanceScope.hashCode());
        sb2.append(" enter in ");
        sb2.append(source);
        ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb2));
        C21234017wV.LIZ(broadcastInstanceScope);
    }

    public static void LIZIZ(BroadcastInstanceScope broadcastInstanceScope, String scopeTag, String source) {
        Intrinsics.checkNotNullParameter(broadcastInstanceScope, "<this>");
        Intrinsics.checkNotNullParameter(scopeTag, "scopeTag");
        Intrinsics.checkNotNullParameter(source, "source");
        if (!C21234017wV.LIZIZ(broadcastInstanceScope)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scopeTag);
            sb.append(' ');
            sb.append(broadcastInstanceScope.hashCode());
            sb.append(" leave Error in ");
            sb.append(source);
            ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(scopeTag);
        sb2.append(' ');
        sb2.append(broadcastInstanceScope.hashCode());
        sb2.append(" leave in ");
        sb2.append(source);
        ALogger.i("BroadcastScopeTag", StringBuilderCache.release(sb2));
        C21234017wV.LIZJ(broadcastInstanceScope);
    }
}
