package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.readedpage.hades.room.DataType;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UVH, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UVH {
    public final DataType LIZ;
    public final List<C1707080uPn> LIZIZ;
    public final Map<String, List<C1707120uPr>> LIZJ;
    public final int LIZLLL;

    public final Map<String, List<C1707120uPr>> LIZ() {
        if (this.LIZ != DataType.MAP) {
            CrashlyticsWrapper.log("type is not MAP when call hadesData.getMap()!");
            return MapsKt__MapsKt.emptyMap();
        }
        Map<String, List<C1707120uPr>> map = this.LIZJ;
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public final boolean LIZIZ() {
        int i = C774950ULi.LIZ[this.LIZ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Map<String, List<C1707120uPr>> map = this.LIZJ;
                if (map != null && !map.isEmpty()) {
                    return false;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            List<C1707080uPn> list = this.LIZIZ;
            if (list != null && !list.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public C0UVH(DataType type, Map map, int i) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = null;
        this.LIZJ = map;
        this.LIZLLL = i;
    }
}
