package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelPublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T51, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T51 {
    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    public static final void LIZ(PublishData publishData, Function1<? super String, Unit> result) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(result, "result");
        C0T4E businessType = publishData.getBusinessType();
        if (businessType instanceof C0T52) {
            publishData.getBusinessType().getClass();
            result.invoke("image_group");
            return;
        }
        if (businessType instanceof C0T4G) {
            publishData.getBusinessType().getClass();
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                result.invoke("single_video");
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        if (businessType instanceof C0T53) {
            publishData.getBusinessType().getClass();
            if (!(publishData instanceof EditModelPublishData)) {
                if (publishData instanceof CreationDataPublishData) {
                    if (CreationReviewerExtKt.H0(((CreationDataPublishData) publishData).getCreationData())) {
                        result.invoke("image_group");
                        return;
                    } else {
                        result.invoke("slides");
                        return;
                    }
                }
                throw new IllegalStateException();
            }
            ((EditModelPublishData) publishData).getEditModel();
            throw new UnsupportedBranchException();
        }
        throw new NoWhenBranchMatchedException();
    }
}
