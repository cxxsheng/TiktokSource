package X;

import com.ss.android.ugc.aweme.experiment.EnableSlideSingleLivePhotoTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TMU, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMU {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(CreationData creationData) {
        InfiniPackData infiniPackData;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!((Boolean) EnableSlideSingleLivePhotoTemplate.LIZ.getValue()).booleanValue() || !CreationReviewerExtKt.LLZZLLIL(creationData) || (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData())) == null || !InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
            return false;
        }
        return true;
    }
}
