package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.infra.FeatureTypeConfig;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC19939812tF extends C0ISC {
    public static int LJII;
    public static int LJIIIIZZ;
    public static String LJIIJJI;
    public static int LJIILIIL;
    public int LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public ConcurrentHashMap<String, Object> LJ;
    public static final C19939712tE LJFF = new C19939712tE();
    public static final ConcurrentHashMap<String, AbstractC19939812tF> LJI = new ConcurrentHashMap<>(24);
    public static final int LJIIIZ = 64;
    public static final int LJIIJ = 8;
    public static int LJIIL = -1;
    public static final List<Integer> LJIILJJIL = CollectionsKt__CollectionsKt.mutableListOf(24);

    public Aweme LJIIIZ() {
        return null;
    }

    public ConcurrentHashMap<String, Object> LJIIJ() {
        return null;
    }

    public void LJIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public AbstractC19939812tF(String aidKey) {
        Intrinsics.checkNotNullParameter(aidKey, "aidKey");
        this.LIZJ = -1L;
    }

    public final ConcurrentHashMap<String, Object> LJIIJJI(FeatureTypeConfig featureConfig) {
        ConcurrentHashMap<String, Object> concurrentHashMapLJIIJ;
        Intrinsics.checkNotNullParameter(featureConfig, "featureConfig");
        String strLIZ = C19940112tI.LIZ(featureConfig);
        Set<String> cloudFeatureFilterKeySet = featureConfig.getCloudFeatureFilterKeySet();
        if ((strLIZ == null && cloudFeatureFilterKeySet == null) || (concurrentHashMapLJIIJ = LJIIJ()) == null) {
            return null;
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
        for (Map.Entry<String, Object> entry : concurrentHashMapLJIIJ.entrySet()) {
            if (cloudFeatureFilterKeySet != null) {
                if (cloudFeatureFilterKeySet.contains(entry.getKey())) {
                    concurrentHashMap.put(entry.getKey(), entry.getValue());
                }
            } else if (strLIZ != null && C19940112tI.LIZJ(strLIZ, entry)) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }
}
