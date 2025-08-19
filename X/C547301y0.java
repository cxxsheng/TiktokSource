package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01y0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C547301y0 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Long l, final boolean z) {
        CreativeMonitorExperiment.LJII("music_stream_cache_loading_show", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.musicStream.MusicStreamMobHelper$mobDownloadCacheLoadingShow$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("show", z ? 1 : 0);
                creativeMobEvent.appendParam("duration", l);
                return Unit.INSTANCE;
            }
        });
    }
}
