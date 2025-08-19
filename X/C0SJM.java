package X;

import com.ss.android.ugc.aweme.port.in.edit.DataDiff$Stage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SJM, reason: invalid class name */
/* loaded from: classes10.dex */
public abstract class C0SJM<T, R> {
    public final Map<String, Map<DataDiff$Stage, R>> LIZ = new LinkedHashMap();

    public abstract R LIZJ(T t2);

    public abstract T LIZLLL(CreationData creationData, InfiniPackData infiniPackData);

    public void LJ(CreationData creationData, InfiniPackData infiniPack, DataDiff$Stage stage, R r, R r2) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
        Intrinsics.checkNotNullParameter(stage, "stage");
    }

    public abstract int LJFF();

    public boolean LIZ(String key, T t2, DataDiff$Stage stage) {
        Object obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(stage, "stage");
        if (((LinkedHashMap) this.LIZ).get(key) != null) {
            R rLIZJ = LIZJ(t2);
            Map map = (Map) ((LinkedHashMap) this.LIZ).get(key);
            if (map != null) {
                obj = map.get(stage);
            } else {
                obj = null;
            }
            if (!Intrinsics.areEqual(rLIZJ, obj)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ(CreationData creationData, InfiniPackData infiniPack, DataDiff$Stage stage) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(infiniPack, "infiniPack");
        Intrinsics.checkNotNullParameter(stage, "stage");
        T tLIZLLL = LIZLLL(creationData, infiniPack);
        String key = infiniPack.getUuid();
        Intrinsics.checkNotNullParameter(key, "key");
        if (((LinkedHashMap) this.LIZ).get(key) == null) {
            this.LIZ.put(key, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.LIZ).get(key);
        if (map != null) {
            map.put(stage, LIZJ(tLIZLLL));
        }
    }
}
