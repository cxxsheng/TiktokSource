package X;

import android.content.Context;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QZ8, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QZ8 {
    public static TarotV2 LIZLLL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        HashMap<String, TarotV2> map = TarotV2.LJIIJ;
        if (map.containsKey(creationId) && map.get(creationId) != null) {
            return map.get(creationId);
        }
        return null;
    }

    public final TarotV2 LIZ(String creationId, Context context, C0REM pipelineFactory) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pipelineFactory, "pipelineFactory");
        getClass();
        return LIZIZ(creationId, context, pipelineFactory, null, null, null);
    }

    public static TarotV2 LIZIZ(String creationId, Context context, C0REM pipelineFactory, Integer num, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pipelineFactory, "pipelineFactory");
        HashMap<String, TarotV2> map = TarotV2.LJIIJ;
        if (map.containsKey(creationId) && map.get(creationId) != null) {
            TarotV2 tarotV2 = map.get(creationId);
            Intrinsics.checkNotNull(tarotV2);
            return tarotV2;
        }
        TarotV2 tarotV22 = new TarotV2(creationId, context, pipelineFactory, num, str, bool);
        map.put(creationId, tarotV22);
        return tarotV22;
    }
}
