package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEBMFAlgoProcessor;
import com.ss.android.vesdk.VEQualityScoreType;
import java.io.FileNotFoundException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0ehK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102910ehK {
    public final Function0<String> LIZ;
    public final Function2<String, Float, Unit> LIZIZ;
    public final ConcurrentHashMap<String, Float> LIZJ;
    public final CoroutineScope LIZLLL;
    public VEBMFAlgoProcessor LJ;
    public int LJFF;

    public static void LIZ(Throwable th) {
        if (th instanceof IllegalStateException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VqScoreExecutor 模型未找到异常: ");
            sb.append(th.getMessage());
            C756600TfL.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        if (th instanceof FileNotFoundException) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VqScoreExecutor 文件未找到异常: ");
            sb2.append(th.getMessage());
            C756600TfL.LIZJ(StringBuilderCache.release(sb2));
            return;
        }
        if (th instanceof SecurityException) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("VqScoreExecutor 文件访问权限异常: ");
            sb3.append(th.getMessage());
            C756600TfL.LIZJ(StringBuilderCache.release(sb3));
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("VqScoreExecutor 未知异常: ");
        sb4.append(th.getMessage());
        C756600TfL.LIZJ(StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1102910ehK(Function0<String> modelProvider, Function2<? super String, ? super Float, Unit> storeProvider) {
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        Intrinsics.checkNotNullParameter(storeProvider, "storeProvider");
        this.LIZ = modelProvider;
        this.LIZIZ = storeProvider;
        this.LIZJ = new ConcurrentHashMap<>();
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()).plus(new C1102920ehL(CoroutineExceptionHandler.Key, this)));
    }

    public final Object LIZIZ(final String str, Continuation<? super Float> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        if (!C1898770zOy.LIZ(str, true).exists()) {
            this.LIZJ.remove(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("File not found: ");
            sb.append(str);
            Object objCreateFailure = ResultKt.createFailure(new FileNotFoundException(StringBuilderCache.release(sb)));
            Result.m1866constructorimpl(objCreateFailure);
            safeContinuation.resumeWith(objCreateFailure);
        } else if (this.LIZ.invoke() == null) {
            this.LIZJ.remove(str);
            Object objCreateFailure2 = ResultKt.createFailure(new IllegalStateException("Model not found"));
            Result.m1866constructorimpl(objCreateFailure2);
            safeContinuation.resumeWith(objCreateFailure2);
        } else {
            if (this.LJ == null) {
                VEBMFAlgoProcessor vEBMFAlgoProcessor = new VEBMFAlgoProcessor();
                this.LJ = vEBMFAlgoProcessor;
                Boxing.boxInt(vEBMFAlgoProcessor.create(this.LIZ.invoke()));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("VqScoreExecutor runTask process, filePath=");
            sb2.append(str);
            C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
            VEBMFAlgoProcessor vEBMFAlgoProcessor2 = this.LJ;
            if (vEBMFAlgoProcessor2 != null) {
                Boxing.boxInt(vEBMFAlgoProcessor2.process(str, VEQualityScoreType.VQScoreOmni, new InterfaceC1102890ehI() { // from class: X.0ehJ
                    @Override // X.InterfaceC1102890ehI
                    public final void LIZ(float f) {
                        this.LIZ.LIZIZ.invoke(str, Float.valueOf(f));
                        this.LIZ.LIZJ.put(str, Float.valueOf(f));
                        Float fValueOf = Float.valueOf(f);
                        Continuation<Float> continuation2 = safeContinuation;
                        Result.m1866constructorimpl(fValueOf);
                        continuation2.resumeWith(fValueOf);
                    }
                }));
            }
        }
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
