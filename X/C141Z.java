package X;

import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.141Z, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C141Z {
    public final List<C141Y> LIZ;
    public final List<C141Y> LIZIZ;
    public final Map<SecType, C202406141p> LIZJ;

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "getSortedRoomList", imports = {}))
    public final List<C141Y> LIZ() {
        if (C202410141t.LIZ) {
            return this.LIZ;
        }
        return this.LIZIZ;
    }

    public /* synthetic */ C141Z() {
        this(new ArrayList(), MapsKt__MapsKt.emptyMap(), new ArrayList());
    }

    public C141Z(List roomList, Map secMap, List sortedRoomList) {
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        Intrinsics.checkNotNullParameter(sortedRoomList, "sortedRoomList");
        Intrinsics.checkNotNullParameter(secMap, "secMap");
        this.LIZ = roomList;
        this.LIZIZ = sortedRoomList;
        this.LIZJ = secMap;
    }
}
