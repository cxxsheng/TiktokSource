package X;

import android.graphics.Rect;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Shs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732690Shs {
    public static final Pair<Integer, Integer> LIZIZ(InfiniWindowsPreviewApi infiniWindowsPreviewApi) {
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "infiniWindowsPreviewApi");
        Rect rectK20 = infiniWindowsPreviewApi.k20();
        return TuplesKt.to(Integer.valueOf(rectK20.width()), Integer.valueOf(rectK20.height()));
    }

    public static final Pair<Integer, Integer> LIZ(NPApplyTarget nPApplyTarget) {
        Float fValueOf;
        int iIntValue;
        float fLJJJJLI;
        NLEModel draft;
        NLEModel draft2;
        Integer numLIZLLL;
        NLEModel draft3;
        C732700Sht c732700Sht = C732700Sht.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template calCanvasSize canvasRatio:");
        if (nPApplyTarget != null && (draft3 = nPApplyTarget.getDraft()) != null) {
            fValueOf = Float.valueOf(draft3.LJJJJLI());
        } else {
            fValueOf = null;
        }
        sb.append(fValueOf);
        ToolsLogUtil.d(c732700Sht, StringBuilderCache.release(sb));
        if (nPApplyTarget != null && (draft2 = nPApplyTarget.getDraft()) != null && (numLIZLLL = C712030Rpe.LIZLLL(draft2)) != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 0;
        }
        float f = iIntValue;
        if (nPApplyTarget != null && (draft = nPApplyTarget.getDraft()) != null) {
            fLJJJJLI = draft.LJJJJLI();
        } else {
            fLJJJJLI = 1.0f;
        }
        return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf((int) (f / fLJJJJLI)));
    }
}
