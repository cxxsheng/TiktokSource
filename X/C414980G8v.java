package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aigc.mob.AICreationQueueMobHelper;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;

/* renamed from: X.0G8v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414980G8v {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(final String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AICreationEffectDownloader.LIZ.getClass();
        AICreationEffectDownloader.LJFF().LIZJ(CollectionsKt__CollectionsJVMKt.listOf(str), false, null, new IFetchEffectListListener() { // from class: X.0GEK
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                Integer numValueOf;
                String msg;
                String str2 = str;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                if (exceptionResult != null) {
                    numValueOf = Integer.valueOf(exceptionResult.getErrorCode());
                    msg = exceptionResult.getMsg();
                } else {
                    numValueOf = null;
                    msg = null;
                }
                AICreationQueueMobHelper.LJIIIZ(false, str2, null, jCurrentTimeMillis2, numValueOf, msg);
                C0GE0 c0ge0 = C0GE0.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download effect failed ");
                sb.append(str);
                sb.append(": ");
                sb.append(exceptionResult);
                C1G59.LJII(c0ge0, "ai_creation_async", StringBuilderCache.release(sb));
                Continuation<Effect> continuation2 = safeContinuation;
                Result.m1866constructorimpl(null);
                continuation2.resumeWith(null);
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                Effect effect;
                List<Effect> list2 = list;
                Integer numValueOf = null;
                if (list2 != null && (effect = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                    String str2 = str;
                    long j = jCurrentTimeMillis;
                    Continuation<Effect> continuation2 = safeContinuation;
                    String strLJIIJ = C418540GMn.LJIIJ(effect);
                    if (strLJIIJ != null) {
                        numValueOf = Integer.valueOf(EditReportModelKt.aigcType(strLJIIJ));
                    }
                    AICreationQueueMobHelper.LJIIIZ(true, str2, numValueOf, System.currentTimeMillis() - j, null, null);
                    Result.m1866constructorimpl(effect);
                    continuation2.resumeWith(effect);
                    return;
                }
                String str3 = str;
                long j2 = jCurrentTimeMillis;
                Continuation<Effect> continuation3 = safeContinuation;
                AICreationQueueMobHelper.LJIIIZ(false, str3, null, System.currentTimeMillis() - j2, null, null);
                C1G59.LJII(C0GE0.LIZIZ, "ai_creation_async", "download effect null");
                Result.m1866constructorimpl(null);
                continuation3.resumeWith(null);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
