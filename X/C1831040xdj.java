package X;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.lab.api.DouLabApi;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.model.data.IdeaList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831040xdj {
    public static IdeaList LIZ(DouLabType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == DouLabType.OUTER) {
            IdeaList ideaListBody = DouLabApi.LIZIZ.getOuterLabList().execute().body();
            Intrinsics.checkNotNull(ideaListBody);
            return ideaListBody;
        }
        IdeaList ideaListBody2 = DouLabApi.LIZJ.getOuterLabList().execute().body();
        Intrinsics.checkNotNull(ideaListBody2);
        return ideaListBody2;
    }

    public static BaseResponse LIZIZ(DouLabType type, String id, boolean z) throws InterruptedException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(id, "id");
        if (type == DouLabType.OUTER) {
            BaseResponse baseResponseBody = DouLabApi.LIZIZ.labSwitch(id, z ? 1 : 0).execute().body();
            Intrinsics.checkNotNull(baseResponseBody);
            return baseResponseBody;
        }
        Thread.sleep(700L);
        BaseResponse baseResponse = new BaseResponse();
        baseResponse.status_code = 0;
        baseResponse.status_msg = "ok";
        return baseResponse;
    }
}
