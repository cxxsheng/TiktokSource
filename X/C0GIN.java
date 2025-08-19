package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GIN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GIN {
    public static final void LIZ(final long j, final boolean z, final int i, final int i2, final Integer num, final String str, final boolean z2) {
        CreativeMonitorExperiment.LJII("aweme_aigc_lora_upload_images", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.gamora.recorder.aicreation.queue.UploadMonitorKt$monitorLoraUploadImages$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                creativeMobEvent.appendParam("img_count", i);
                creativeMobEvent.appendParam("valid_count", i2);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str3 = str;
                if (str3 != null) {
                    creativeMobEvent.appendParam("error_msg", str3);
                }
                if (z2) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("is_preload", str2);
                return Unit.INSTANCE;
            }
        });
    }
}
