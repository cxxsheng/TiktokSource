package X;

import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TEC, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TEC {
    public static final void LIZ(PublishData publishData) {
        Intrinsics.checkNotNullParameter(publishData, "<this>");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
        } else {
            callScope.getCallResult();
            throw new KotlinNothingValueException();
        }
    }
}
