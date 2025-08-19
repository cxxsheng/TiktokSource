package X;

import android.content.Context;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.IRecordInspireDetailService;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireDetailParam;
import com.ss.ugc.aweme.creative.CreativeRecommendEffectMobModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gda, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424270Gda {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, InspireCategory category, List dataList, int i, SmartImageView smartImageView, Aweme aweme, UrlModel urlModel, List list, String aiEnterFrom, String aiCreatePage, CreativeRecommendEffectMobModel creativeRecommendEffectMobModel, AiPortraitModelListResponse aiPortraitModelListResponse, String str, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(aiEnterFrom, "aiEnterFrom");
        Intrinsics.checkNotNullParameter(aiCreatePage, "aiCreatePage");
        IRecordInspireDetailService iRecordInspireDetailServiceLJJJJLI = C2268221DjV.LIZ().LJJJJLI();
        iRecordInspireDetailServiceLJJJJLI.preloadDetailCover(urlModel, aweme.getAid());
        RecordInspireDetailParam recordInspireDetailParam = new RecordInspireDetailParam(category, dataList, i, smartImageView, urlModel, aweme, list, aiEnterFrom, aiCreatePage, creativeRecommendEffectMobModel, aiPortraitModelListResponse, str);
        if (function1 != null) {
            recordInspireDetailParam.setExitDetailCallback(new ALambdaS482S0200000_9(function1, (Function1<? super Integer, Unit>) recordInspireDetailParam, (RecordInspireDetailParam) 38));
        }
        iRecordInspireDetailServiceLJJJJLI.openInspireDetail(context, recordInspireDetailParam);
    }
}
