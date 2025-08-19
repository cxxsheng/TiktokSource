package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542080L7r {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final long j, final String extra, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        CreativeMonitorExperiment.LJII("share_story_pre_publish", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.share_story.new_arch.tools.ShareNetMobs$mobPreShare$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                boolean z3 = z;
                String str2 = ProfileManager.VERSION;
                if (!z3) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("success", str);
                if (!z2) {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("is_degrade", str2);
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam(MiPushMessage.KEY_EXTRA, extra);
                return Unit.INSTANCE;
            }
        });
    }
}
