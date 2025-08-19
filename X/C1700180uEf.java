package X;

import android.content.Context;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import com.ss.android.ugc.aweme.api.IRelatedVideoActivityCallBack;
import com.ss.android.ugc.aweme.model.router.RelatedVideoExtraParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700180uEf {
    public static final void LIZ(Context context, RelatedVideoEnterParams relatedVideoEnterParams) {
        Intrinsics.checkNotNullParameter(relatedVideoEnterParams, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ(relatedVideoEnterParams, context, null);
    }

    public static final void LIZIZ(RelatedVideoEnterParams relatedVideoEnterParams, Context context, IRelatedVideoActivityCallBack iRelatedVideoActivityCallBack) {
        RelatedVideoExtraParams relatedVideoExtraParamsLIZLLL;
        Intrinsics.checkNotNullParameter(relatedVideoEnterParams, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (iRelatedVideoActivityCallBack != null && (relatedVideoExtraParamsLIZLLL = relatedVideoEnterParams.LIZLLL()) != null) {
            relatedVideoExtraParamsLIZLLL.c = iRelatedVideoActivityCallBack;
        }
        IRelatedVideoService.Companion.get().LJJIII(context, relatedVideoEnterParams);
    }
}
