package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS2S0301100_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420570GUi implements InterfaceC431800Gpj {
    public final String LIZ = "edit";

    @Override // X.InterfaceC431800Gpj
    public final void LIZ(long j, Integer num, Effect effect, int i) {
        CreativeMonitorExperiment.LJII("tool_performance_resource_download_user_view", new ALambdaS2S0301100_9(j, num, effect, i, this, 2));
    }

    @Override // X.InterfaceC431800Gpj
    public final void LIZIZ(final long j, final Integer num, final Effect effect, final ExceptionResult exceptionResult, final int i) {
        CreativeMonitorExperiment.LJII("tool_performance_resource_download_user_view", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadFacadeObserver$onStickerDownloadFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String effectId;
                int errorCode;
                String msg;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("resource_type", "effect");
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("status", 1);
                creativeMobEvent.appendParam("position", num);
                Effect effect2 = effect;
                if (effect2 != null) {
                    effectId = effect2.getEffectId();
                } else {
                    effectId = null;
                }
                creativeMobEvent.appendParam("resource_id", effectId);
                Lazy lazy = EffectPlatformExtension.LIZ;
                creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
                ExceptionResult exceptionResult2 = exceptionResult;
                if (exceptionResult2 != null) {
                    errorCode = exceptionResult2.getErrorCode();
                } else {
                    errorCode = 10080824;
                }
                creativeMobEvent.appendParam("error_code", errorCode);
                ExceptionResult exceptionResult3 = exceptionResult;
                if (exceptionResult3 == null || (msg = exceptionResult3.getMsg()) == null) {
                    msg = "default error msg";
                }
                creativeMobEvent.appendParam("error_msg", msg);
                creativeMobEvent.appendParam("hit_cache", i);
                creativeMobEvent.appendParam("from", this.LIZ);
                return Unit.INSTANCE;
            }
        });
    }
}
