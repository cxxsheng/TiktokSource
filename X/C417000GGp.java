package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417000GGp {
    public static final void LIZ(final long j, final boolean z, final int i, final Integer num, final Integer num2) {
        final boolean z2 = false;
        CreativeMonitorExperiment.LJII("aweme_aigc_lora_profile_model", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraEnterActionKt$monitorGetProfileMode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                if (z2) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                creativeMobEvent.appendParam("is_cache", str);
                creativeMobEvent.appendParam("task_status", i);
                creativeMobEvent.appendParam("remaining_times", num);
                creativeMobEvent.appendParam("waiting_minutes", num2);
                return Unit.INSTANCE;
            }
        });
    }
}
