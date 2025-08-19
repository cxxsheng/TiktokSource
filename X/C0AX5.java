package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AX5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AX5 {
    public static final Map<String, Long> LIZ(IRoom iRoom) {
        Intrinsics.checkNotNullParameter(iRoom, "<this>");
        Map<String, Long> linkMap = iRoom.getLinkMap();
        Intrinsics.checkNotNullExpressionValue(linkMap, "getLinkMap(...)");
        return linkMap;
    }
}
