package X;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZU, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TZU {
    public List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LIZ;
    public List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LIZIZ;
    public final Map<String, InfiniPackData> LIZJ;

    public final synchronized int LIZ() {
        return this.LIZIZ.size();
    }

    public final synchronized int LJ() {
        return this.LIZ.size();
    }

    public final synchronized List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LIZIZ(C0TZZ range) {
        Intrinsics.checkNotNullParameter(range, "range");
        return this.LIZIZ.subList(range.LIZ, range.LIZIZ);
    }

    public final synchronized List<C0T85<InfiniPackData, InfiniPackSyntheticData>> LIZJ(C0TZZ range) {
        Intrinsics.checkNotNullParameter(range, "range");
        return this.LIZ.subList(range.LIZ, range.LIZIZ);
    }

    public final synchronized InfiniPackData LIZLLL(String targetUUID) {
        Object obj;
        Intrinsics.checkNotNullParameter(targetUUID, "targetUUID");
        obj = ((HashMap) this.LIZJ).get(targetUUID);
        Intrinsics.checkNotNull(obj);
        return (InfiniPackData) obj;
    }

    public C0TZU(List<InfiniPackData> sourcePacks) {
        Intrinsics.checkNotNullParameter(sourcePacks, "sourcePacks");
        Pair pairLIZIZ = C0T84.LIZIZ(sourcePacks);
        this.LIZ = (List) pairLIZIZ.getFirst();
        this.LIZIZ = (List) pairLIZIZ.getSecond();
        HashMap map = new HashMap();
        for (InfiniPackData infiniPackData : sourcePacks) {
            map.put(infiniPackData.getUuid(), infiniPackData);
        }
        this.LIZJ = map;
    }
}
