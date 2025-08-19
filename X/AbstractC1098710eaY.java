package X;

import android.content.Context;
import com.bytedance.ies.cutsame.effectfetcher.EffectManagerSingleton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEVideoStopMotionParam;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eaY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1098710eaY implements InterfaceC1098770eae {
    public final VEVideoStopMotionParam LIZ;
    public final VEAlgorithm LIZIZ;
    public final EffectManager LIZJ;
    public String LIZLLL;

    public abstract String LIZIZ();

    public abstract String LIZJ();

    @Override // X.InterfaceC1098770eae
    public final void cancel() {
        C1113830eyw.LIZLLL("StopMotionAlgorithmHand_", "cancel");
        this.LIZIZ.cancel();
    }

    @Override // X.InterfaceC1098770eae
    public final void destroy() {
        C1113830eyw.LIZLLL("StopMotionAlgorithmHand_", "destroy");
        this.LIZIZ.destroy();
    }

    public AbstractC1098710eaY(Context context, VEVideoStopMotionParam algorithmParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(algorithmParam, "algorithmParam");
        this.LIZ = algorithmParam;
        this.LIZIZ = new VEAlgorithm();
        this.LIZJ = EffectManagerSingleton.LIZ.LIZLLL(context, "cn");
        this.LIZLLL = "";
    }

    @Override // X.InterfaceC1098770eae
    public final void LIZ(Function0 onSuccess, Function1 function1, Function2 function2) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (C1098990eb0.LIZ.LIZJ(LIZJ())) {
            onSuccess.invoke();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess, exist cache video ,path = ");
            sb.append(LIZJ());
            C1113830eyw.LIZLLL("StopMotionAlgorithmHand_", StringBuilderCache.release(sb));
            return;
        }
        final ALambdaS103S0400000_25 aLambdaS103S0400000_25 = new ALambdaS103S0400000_25(this, (AbstractC1098710eaY) function1, (Function1<? super Float, Unit>) onSuccess, (Function0<Unit>) function2, (Function2<? super Integer, ? super String, Unit>) 9);
        final ALambdaS949S0100000_12 aLambdaS949S0100000_12 = new ALambdaS949S0100000_12(function2, (Function2<Object, Object, Unit>) 56);
        C1122340fCf.LIZ("", "tt_matting_video", new InterfaceC1098810eai() { // from class: X.0eaZ
            @Override // X.InterfaceC1098810eai
            public final void onFail(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                Function2<Integer, String, Unit> function22 = aLambdaS949S0100000_12;
                if (function22 != null) {
                    function22.invoke(-1, error);
                }
            }

            @Override // X.InterfaceC1098810eai
            public final void onSuccess(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                AbstractC1098710eaY abstractC1098710eaY = this.LIZ;
                final Function1<Effect, Unit> function12 = aLambdaS103S0400000_25;
                final Function2<Integer, String, Unit> function22 = aLambdaS949S0100000_12;
                abstractC1098710eaY.LIZJ.fetchEffect(abstractC1098710eaY.LIZIZ(), new IFetchEffectListener() { // from class: X.0G1H
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect) {
                        if (effect != null) {
                            function12.invoke(effect);
                            return;
                        }
                        Function2<Integer, String, Unit> function23 = function22;
                        if (function23 == null) {
                            return;
                        }
                        function23.invoke(10003, "Sticker is null");
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Function2<Integer, String, Unit> function23 = function22;
                        if (function23 != null) {
                            Integer numValueOf = Integer.valueOf(e.getErrorCode());
                            String msg = e.getMsg();
                            Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
                            function23.invoke(numValueOf, msg);
                        }
                    }
                });
            }
        });
    }
}
