package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.net.server.AigcGenerationQueryServerImpl;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.property.AigcRefactorMultiModeEnable;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.AigcTaskDagNet;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS16S1201000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416790GFu implements C0GGF {
    public static final C416790GFu LIZ = new C416790GFu();

    @Override // X.C0GGF
    public final Unit LIZIZ(List list, Function3 function3, Function1 function1) {
        AigcGenerationQueryServerImpl.LIZIZ(list, null, new ALambdaS893S0100000_9(function3, 458), new ALambdaS482S0200000_9(function3, (Function3<? super Map<String, C0GPL>, ? super List<String>, ? super List<String>, Unit>) function1, (Function1<? super String, Unit>) 86), true);
        return Unit.INSTANCE;
    }

    @Override // X.C0GGF
    public final Object LIZJ(final AICreationTaskInfo aICreationTaskInfo, String str, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        LIZ.LIZ(aICreationTaskInfo, 5, str, true, false, null, new C0GF6() { // from class: X.0GEo
            @Override // X.C0GF6
            public final void LIZ() {
            }

            @Override // X.C0GF6
            public final void LIZJ(AigcProcessRequest aigcProcessRequest) {
            }

            @Override // X.C0GF6
            public final void LJ(AigcProcessResponse aigcProcessResponse) {
            }

            @Override // X.C0GF6
            public final void LJFF() {
            }

            @Override // X.C0GF6
            public final void LIZLLL(int i, LocalAigcProcessResponse localAigcProcessResponse, Exception exc) {
                if (i == 0) {
                    Continuation<C0GEN> continuation2 = safeContinuation;
                    AICreationTaskInfo aICreationTaskInfo2 = aICreationTaskInfo;
                    if (localAigcProcessResponse != null) {
                        localAigcProcessResponse.getQueryResponse();
                    }
                    C0GEN c0gen = new C0GEN(true, aICreationTaskInfo2);
                    Result.m1866constructorimpl(c0gen);
                    continuation2.resumeWith(c0gen);
                    return;
                }
                aICreationTaskInfo.setTaskStatus(-1);
                Continuation<C0GEN> continuation3 = safeContinuation;
                if (exc == null) {
                    exc = new Exception("download resource failed");
                }
                Object objCreateFailure = ResultKt.createFailure(exc);
                Result.m1866constructorimpl(objCreateFailure);
                continuation3.resumeWith(objCreateFailure);
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @Override // X.C0GGF
    public final void LIZLLL(AigcProcessTaskInfoResponse response, AICreationTaskInfo taskInfo, boolean z, final C0GF6 listener) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C416820GFx c416820GFx = new C416820GFx(5, "", taskInfo, C416840GFz.LIZ, response, new C416530GEu(z, true, true, 8));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[process results]: wave process: taskId: ");
        sb.append(taskInfo.getTaskId());
        sb.append(" status: ");
        sb.append(taskInfo.getTaskStatus());
        sb.append(" effectId: ");
        sb.append(taskInfo.getEffectId());
        sb.append(" querySource: ");
        sb.append("");
        C417920GKd.LJII(StringBuilderCache.release(sb));
        new AigcTaskDagNet().LIZ(c416820GFx, new C0GGE() { // from class: X.0GFv
            @Override // X.C0GGE
            public final void LIZ(AICreationTaskInfo taskInfo2, LocalAigcProcessResponse result) {
                Intrinsics.checkNotNullParameter(taskInfo2, "taskInfo");
                Intrinsics.checkNotNullParameter(result, "result");
                listener.LIZLLL(0, result, null);
            }

            @Override // X.C0GGE
            public final void LIZIZ(AICreationTaskInfo taskInfo2, LocalAigcProcessResponse result, WaveException error) {
                Intrinsics.checkNotNullParameter(taskInfo2, "taskInfo");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(error, "error");
                listener.LIZLLL(-1, result, error);
            }
        });
    }

    @Override // X.C0GGF
    public final void LJ(String querySource, String taskId, int i, Function2 querySuccess, Function1 queryFail) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(querySuccess, "querySuccess");
        Intrinsics.checkNotNullParameter(queryFail, "queryFail");
        if (taskId.length() == 0) {
            queryFail.invoke("task id is null");
            return;
        }
        if (i == 7) {
            zLIZ = AigcRefactorMultiModeEnable.LIZ();
        } else {
            zLIZ = true;
        }
        AigcGenerationQueryServerImpl.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(new C0GGG(i, taskId, 0, null)), querySource, new ALambdaS16S1201000_9(taskId, (String) querySuccess, (Function2<? super AICreationTaskInfo, ? super AigcProcessTaskInfoResponse, Unit>) i, (int) queryFail, (Function1<? super String, Unit>) 2), new ALambdaS91S1200000_9(taskId, (String) querySuccess, (Function2<? super AICreationTaskInfo, ? super AigcProcessTaskInfoResponse, Unit>) queryFail, (Function1<? super String, Unit>) 19), zLIZ);
    }

    @Override // X.C0GGF
    public final void LIZ(AICreationTaskInfo taskInfo, int i, String querySource, boolean z, boolean z2, final C0GNG c0gng, final C0GF6 listener) {
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        Intrinsics.checkNotNullParameter(querySource, "querySource");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C416820GFx c416820GFx = new C416820GFx(i, querySource, taskInfo, C0GG0.LIZ, null, new C416530GEu(z, true, true, z2));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[process results]: wave process: taskId: ");
        sb.append(taskInfo.getTaskId());
        sb.append(" status: ");
        sb.append(taskInfo.getTaskStatus());
        sb.append(" effectId: ");
        sb.append(taskInfo.getEffectId());
        sb.append(" querySource: ");
        sb.append(querySource);
        C417920GKd.LJII(StringBuilderCache.release(sb));
        new AigcTaskDagNet().LIZ(c416820GFx, new C0GGE() { // from class: X.0GFt
            @Override // X.C0GGE
            public final void LIZ(AICreationTaskInfo taskInfo2, LocalAigcProcessResponse result) {
                Intrinsics.checkNotNullParameter(taskInfo2, "taskInfo");
                Intrinsics.checkNotNullParameter(result, "result");
                C416700GFl.LIZIZ(c0gng, result);
                listener.LIZLLL(0, result, null);
            }

            @Override // X.C0GGE
            public final void LIZIZ(AICreationTaskInfo taskInfo2, LocalAigcProcessResponse result, WaveException error) {
                Intrinsics.checkNotNullParameter(taskInfo2, "taskInfo");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(error, "error");
                C416700GFl.LIZIZ(c0gng, result);
                listener.LIZLLL(-1, result, error);
            }
        });
    }
}
