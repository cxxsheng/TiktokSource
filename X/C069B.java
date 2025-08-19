package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069B, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069B {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String subTag, String content) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
    }

    public static void LIZ(int i, String subTag, String content, boolean z) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append('#');
            sb.append(i);
            sb.append(", ");
            sb.append(content);
            ALogger.e("LiveBackupSei", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(subTag);
        sb2.append('#');
        sb2.append(i);
        sb2.append(", ");
        sb2.append(content);
        ALogger.i("LiveBackupSei", StringBuilderCache.release(sb2));
    }
}
