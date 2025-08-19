package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.EcgTraceSpans;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GhI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426570GhI {
    public static C426560GhH LIZ(String draftId, String mainTag, String subTag) {
        Intrinsics.checkNotNullParameter(draftId, "draftId");
        Intrinsics.checkNotNullParameter(mainTag, "mainTag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        C426560GhH c426560GhH = new C426560GhH(draftId, mainTag, subTag);
        if (EcgTraceSpans.LIZ.LIZIZ(draftId, mainTag, subTag, "start ==>") == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append("_start =====>");
            sb.append(draftId);
            C426430Gh4.LIZIZ(mainTag, StringBuilderCache.release(sb));
        }
        return c426560GhH;
    }
}
