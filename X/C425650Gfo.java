package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.ToolAigcTemplateSupportAsyncForSafe;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425650Gfo {
    public static final boolean LIZ(CreationData creationData) {
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!CreationReviewerExtKt.LLLLZLLIL(creationData) && !CreationReviewerExtKt.LLLZ(creationData)) {
            z = false;
        } else {
            z = true;
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("supportRegisterUnifyAIGCEditLoadingUIComponentForTemplate isNote:");
        sb.append(z);
        sb.append(" forSafe:");
        sb.append(ToolAigcTemplateSupportAsyncForSafe.LIZ());
        ToolsLogUtil.i(c530450KkS, StringBuilderCache.release(sb));
        if (!ToolAigcTemplateSupportAsyncForSafe.LIZ() || z) {
            return false;
        }
        return true;
    }
}
