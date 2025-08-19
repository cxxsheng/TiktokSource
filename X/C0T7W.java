package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationDataBusinessType;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T7W, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T7W {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ(BaseShortVideoContext baseShortVideoContext) {
        CreationData creationData;
        Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
        if (CreativeLoginDSLKt.LJIIIIZZ() || baseShortVideoContext.isDynamicRecorder() || AccountProxyService.userService().getCurUser().isSecret()) {
            return false;
        }
        CreationDataBusinessType creationDataBusinessTypeLJJIJL = null;
        if ((baseShortVideoContext instanceof CreationData) && (creationData = (CreationData) baseShortVideoContext) != null) {
            creationDataBusinessTypeLJJIJL = CreationReviewerExtKt.LJJIJL(creationData);
        }
        if (creationDataBusinessTypeLJJIJL == CreationDataBusinessType.SLIDES) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return false;
        }
        return true;
    }
}
