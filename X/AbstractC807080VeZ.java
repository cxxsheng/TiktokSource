package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dislike.ab.FeedRightAreaZoomInV2;
import com.ss.android.ugc.aweme.experiment.FeedRightAreaZoomInAB;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.FeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VeZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC807080VeZ implements InterfaceC807110Vec {
    public abstract void LIZIZ(View view);

    public abstract void LIZJ(View view);

    @Override // X.InterfaceC807110Vec
    public final void LIZ(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (FeedRightAreaZoomInAB.LIZJ) {
            LIZIZ(root);
            return;
        }
        if (FeedRightAreaZoomInAB.LIZLLL) {
            LIZJ(root);
            return;
        }
        if (FeedRightAreaZoomInV2.LIZJ) {
            LIZJ(root);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error change type in AbsUISizeManagerV2: ");
        sb.append(FeedRightAreaZoomInAB.LIZ());
        String message = StringBuilderCache.release(sb);
        C814380VqL c814380VqL = FeedRightAreaSizeHelper.LIZ;
        Intrinsics.checkNotNullParameter(message, "message");
        CrashlyticsWrapper.log("FeedRightAreaSizeHelper", message);
    }
}
