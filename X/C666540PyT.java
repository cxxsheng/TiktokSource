package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666540PyT {
    public static final boolean LIZ = ((Boolean) C0Q6Y.LJI.getValue(null, C0Q6Y.LIZ[5])).booleanValue();
    public static final List<String> LIZIZ;

    static {
        new SimpleDateFormat("HH:mm:ss.SSS");
        LIZIZ = CollectionsKt__CollectionsKt.mutableListOf("WindowListHelper");
    }

    public static void LIZ(String subTag, String content, boolean z) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!LIZ) {
            return;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("subTag: ");
            sb.append(subTag);
            sb.append(" | content: ");
            sb.append(content);
            ALogger.e("LinkDebugLog", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("subTag: ");
        sb2.append(subTag);
        sb2.append(" | content: ");
        sb2.append(content);
        ALogger.i("LinkDebugLog", StringBuilderCache.release(sb2));
    }
}
