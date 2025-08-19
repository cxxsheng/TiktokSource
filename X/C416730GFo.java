package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C416730GFo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final String str) {
        final String str2 = "lora_ai_ugc";
        CreativeMonitorExperiment.LJII("create_aigc_child_effect_success", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.queue.AICreationUgcLoraQueueMobHelper$mobCreateAigcChildEffectSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                Pair[] pairArr = new Pair[2];
                String str3 = str;
                String str4 = "";
                if (str3 == null) {
                    str3 = "";
                }
                pairArr[0] = TuplesKt.to("prop_id", str3);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                pairArr[1] = TuplesKt.to("aigc_type", str4);
                creativeMobEvent.appendParam(MapsKt__MapsKt.mapOf(pairArr));
                return Unit.INSTANCE;
            }
        });
    }
}
