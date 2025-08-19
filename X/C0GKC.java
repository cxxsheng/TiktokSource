package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.aigc.mob.AICreationSyncMobHelperKt$monitorAIGCEditPageGeneratedEvent$1;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GKC, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GKC {
    public static final void LIZIZ(boolean z, String str, int i, long j) {
        CreativeMonitorExperiment.LJII("aweme_aigc_edit_page_generate", new AICreationSyncMobHelperKt$monitorAIGCEditPageGeneratedEvent$1(j, -1, str, i, true, z, false));
    }

    public static final void LIZ(boolean z, String str, int i, long j, boolean z2, Integer num) {
        int iIntValue;
        if (z) {
            iIntValue = 0;
        } else if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        CreativeMonitorExperiment.LJII("aweme_aigc_edit_page_generate", new AICreationSyncMobHelperKt$monitorAIGCEditPageGeneratedEvent$1(j, iIntValue, str, i, true, z2, false));
    }

    public static final void LIZJ(final int i, final long j, final String str, final Integer num, final String str2, final boolean z) {
        CreativeMonitorExperiment.LJII("aweme_aigc_download_sticker", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.aigc.mob.AICreationSyncMobHelperKt$monitorAIGCGeneratedStickerDownloadEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                creativeMobEvent.appendParam("status_code", !z ? 1 : 0);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                String str3 = str;
                if (str3 == null) {
                    str3 = "";
                }
                creativeMobEvent.appendParam("sticker_id", str3);
                creativeMobEvent.appendParam("ai_type", i);
                Integer num2 = num;
                if (num2 != null) {
                    creativeMobEvent.appendParam("error_code", num2.intValue());
                }
                String str4 = str2;
                if (str4 != null) {
                    creativeMobEvent.appendParam("error_msg", str4);
                }
                creativeMobEvent.appendParam("is_sync_generated", ProfileManager.VERSION);
                return Unit.INSTANCE;
            }
        });
    }
}
