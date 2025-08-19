package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.RecognitionStage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374020lkb {
    public static void LIZ(RecognitionStage stage, Throwable error) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Error in stage ");
        sb.append(stage);
        sb.append(": ");
        sb.append(error.getMessage());
        System.out.println((Object) StringBuilderCache.release(sb));
    }

    public static void LIZIZ(RecognitionStage stage, long j) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stage ");
        sb.append(stage);
        sb.append(" took ");
        sb.append(j);
        sb.append("ms");
        System.out.println((Object) StringBuilderCache.release(sb));
    }
}
