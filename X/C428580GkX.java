package X;

import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* renamed from: X.0GkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428580GkX {
    public static final float LIZIZ(float f) {
        C736350Snm.LIZ.getClass();
        int iLJII = C736350Snm.LJII(null);
        if (iLJII <= 1) {
            iLJII = AVScreenAdaptPresenter.LIZ.LIZ();
        }
        return ((f * iLJII) + Math.abs(r1 - iLJII)) / AVScreenAdaptPresenter.LIZ.LIZ();
    }

    public static final float LIZ(InfiniComposer infiniComposer, Pair pair) {
        List<ClipComposer> clips;
        ClipComposer clipComposer;
        PackComposer packComposer = (PackComposer) CollectionsKt___CollectionsKt.firstOrNull((List) infiniComposer.getPacks());
        if (packComposer == null || (clips = packComposer.getClips()) == null || (clipComposer = (ClipComposer) CollectionsKt___CollectionsKt.firstOrNull((List) clips)) == null || clipComposer.getOriginWidth() == 0 || clipComposer.getOriginHeight() == 0) {
            return 0.835f;
        }
        return ((0.835f * ((((Number) pair.getFirst()).intValue() / clipComposer.getOriginWidth()) * clipComposer.getOriginHeight())) + ((((Number) pair.getSecond()).intValue() - r1) / 2.0f)) / ((Number) pair.getSecond()).floatValue();
    }

    public static final Object LIZJ(C0GU1 c0gu1, String str, Continuation<? super Effect> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        c0gu1.downloadEffect(str, new IFetchEffectListener() { // from class: X.0G9d
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect) {
                if (effect == null) {
                    CancellableContinuation<Effect> cancellableContinuation = cancellableContinuationImpl;
                    Result.m1866constructorimpl(null);
                    cancellableContinuation.resumeWith(null);
                } else {
                    CancellableContinuation<Effect> cancellableContinuation2 = cancellableContinuationImpl;
                    Result.m1866constructorimpl(effect);
                    cancellableContinuation2.resumeWith(effect);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                CancellableContinuation<Effect> cancellableContinuation = cancellableContinuationImpl;
                Result.m1866constructorimpl(null);
                cancellableContinuation.resumeWith(null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
