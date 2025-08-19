package X;

import android.app.Activity;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.services.external.IScanExtService;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS11S0410000_16;
import kotlin.jvm.internal.ALambdaS44S0210000_16;
import kotlin.jvm.internal.ALambdaS48S1300000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698520RLj {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, IScanExtService.Builder builder) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeToSearchHistory param:");
        sb.append(builder);
        c697550RHq.d("Scan-Route", StringBuilderCache.release(sb));
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(activity);
        asyncServiceFrom.execute(new ALambdaS44S0210000_16(activity, builder, false, 10)).onFailure(AFLambdaS371S0000000_16.get$arr$(245));
    }

    public static void LIZIZ(String imagePath, Integer num, VisualSearchParams visualSearchParams, Activity activity) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(visualSearchParams, "visualSearchParams");
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(activity);
        asyncServiceFrom.execute(new ALambdaS48S1300000_16(imagePath, num, visualSearchParams, activity, 2)).onFailure(AFLambdaS371S0000000_16.get$arr$(246));
    }

    public static void LIZLLL(Bitmap bitmap, VisualSearchParams visualSearchParams, String imagePath, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(visualSearchParams, "visualSearchParams");
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(activity);
        asyncServiceFrom.execute(new ALambdaS48S1300000_16(bitmap, visualSearchParams, imagePath, activity, 3)).onFailure(AFLambdaS371S0000000_16.get$arr$(248));
    }

    public static void LIZJ(Activity activity, IScanExtService.Builder builder, ScanHistory scanHistory, IScanExtService.MobBuilder mobBuilder, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(scanHistory, "scanHistory");
        Intrinsics.checkNotNullParameter(mobBuilder, "mobBuilder");
        C697550RHq c697550RHq = C697550RHq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("routeToSearchResultPage param:");
        sb.append(builder);
        sb.append(", data: ");
        sb.append(scanHistory);
        c697550RHq.d("Scan-Route", StringBuilderCache.release(sb));
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(activity);
        asyncServiceFrom.execute(new ALambdaS11S0410000_16(mobBuilder, activity, builder, scanHistory, z, 1)).onFailure(AFLambdaS371S0000000_16.get$arr$(247));
    }
}
