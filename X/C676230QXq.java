package X;

import android.content.Context;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C676230QXq {
    public static Tarot LIZLLL(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        HashMap<String, Tarot> map = Tarot.LJIIIZ;
        if (map.containsKey(creationId) && map.get(creationId) != null) {
            return map.get(creationId);
        }
        return null;
    }

    public final Tarot LIZ(Context context, String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        getClass();
        return LIZIZ(creationId, context, null, null, null);
    }

    public static Tarot LIZIZ(String creationId, Context context, Integer num, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        HashMap<String, Tarot> map = Tarot.LJIIIZ;
        if (map.containsKey(creationId) && map.get(creationId) != null) {
            Tarot tarot = map.get(creationId);
            Intrinsics.checkNotNull(tarot);
            return tarot;
        }
        Tarot tarot2 = new Tarot(creationId, context, num, str, bool);
        map.put(creationId, tarot2);
        return tarot2;
    }
}
