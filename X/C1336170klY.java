package X;

import android.os.Bundle;
import com.bytedance.android.page_params.base.BasePageData;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.ss.android.ugc.aweme.common.param.FollowShotDetailParam;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336170klY {
    public static final FollowShotDetailParam LIZ(BasePageData basePageData) {
        Serializable serializable;
        Bundle originBundle;
        if (basePageData != null && (originBundle = basePageData.getOriginBundle()) != null) {
            serializable = originBundle.getSerializable("follow_shot_detail_param");
        } else {
            serializable = null;
        }
        if (!(serializable instanceof FollowShotDetailParam)) {
            return null;
        }
        return (FollowShotDetailParam) serializable;
    }

    public static final List<ITrackContext> LIZIZ(FollowShotDetailParam followShotDetailParam, String eventName) {
        String trendsPassThroughJson;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (followShotDetailParam == null) {
            return null;
        }
        boolean zContains = C1075420dyz.LIZLLL.contains(eventName);
        boolean zContains2 = C03VT.LIZIZ.contains(eventName);
        if (!zContains && !zContains2) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (zContains) {
            arrayList.add(new C1075420dyz(0));
        }
        if (zContains2 && (trendsPassThroughJson = followShotDetailParam.getTrendsPassThroughJson()) != null && (!DataTransferHelperKt.LIZ(trendsPassThroughJson))) {
            arrayList.add(new C03VT(trendsPassThroughJson));
        }
        return arrayList;
    }
}
