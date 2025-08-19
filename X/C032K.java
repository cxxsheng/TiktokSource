package X;

import com.ss.android.ugc.aweme.closefriends.moment.presenter.BottomActionBarExtension;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032K, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C032K {
    public static void LIZ(String eventName, Map map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        BottomActionBarExtension.LIZ.put(eventName, map);
    }
}
