package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786530UmW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, "sliding");
        eventMapBuilderNewBuilder.appendParam("refresh_scene", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("groupon_passive_refresh_stopped", mapBuilder);
    }
}
