package X;

import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.def.RelationFetchScene;
import com.ss.android.ugc.aweme.im.sdk.relations.core.fetch.model.RelationFetchResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y7g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849610y7g {
    public static SparseArray<List<Long>> LIZIZ;
    public static final C1849610y7g LIZ = new C1849610y7g();
    public static long LIZJ = C568800MCl.LIZLLL();

    public static List LIZ(int i) {
        if (LIZIZ == null || C568800MCl.LIZLLL() != LIZJ) {
            if (LIZIZ == null) {
                LIZIZ = new SparseArray<>();
            }
            IMKevaConfig.Companion.getClass();
            List<C1849690y7o> listLJIILIIL = GsonUtil.LJIILIIL(C1750190vXK.LIZ().getUserCircleData(), C1849690y7o[].class);
            if (listLJIILIIL != null) {
                SparseArray<List<Long>> sparseArray = LIZIZ;
                if (sparseArray != null) {
                    sparseArray.clear();
                }
                for (C1849690y7o c1849690y7o : listLJIILIIL) {
                    SparseArray<List<Long>> sparseArray2 = LIZIZ;
                    if (sparseArray2 != null) {
                        sparseArray2.put(c1849690y7o.LIZ(), c1849690y7o.LIZIZ());
                    }
                }
                LIZJ = C568800MCl.LIZLLL();
            }
        }
        SparseArray<List<Long>> sparseArray3 = LIZIZ;
        if (sparseArray3 != null) {
            return sparseArray3.get(i);
        }
        return null;
    }

    public static void LIZIZ(RelationFetchScene realFetchScene, RelationFetchResponse relationFetchResponse) {
        Long lValueOf;
        Integer numValueOf;
        long jLIZJ;
        List<C1849690y7o> listLIZ;
        C1849700y7p realNetwork;
        List<C1849690y7o> listLIZ2;
        Intrinsics.checkNotNullParameter(realFetchScene, "realFetchScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserCircleRelationManager realFetchScene:");
        sb.append(realFetchScene);
        sb.append(' ');
        sb.append(true);
        sb.append(" ts=");
        C1849700y7p realNetwork2 = relationFetchResponse.getRealNetwork();
        if (realNetwork2 != null) {
            lValueOf = Long.valueOf(realNetwork2.LIZJ());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" size=");
        C1849700y7p realNetwork3 = relationFetchResponse.getRealNetwork();
        if (realNetwork3 != null && (listLIZ2 = realNetwork3.LIZ()) != null) {
            numValueOf = Integer.valueOf(listLIZ2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        C1849700y7p realNetwork4 = relationFetchResponse.getRealNetwork();
        if (realNetwork4 != null) {
            jLIZJ = realNetwork4.LIZJ();
        } else {
            jLIZJ = 0;
        }
        C1849700y7p realNetwork5 = relationFetchResponse.getRealNetwork();
        if (realNetwork5 != null && (listLIZ = realNetwork5.LIZ()) != null && (realNetwork = relationFetchResponse.getRealNetwork()) != null && realNetwork.LIZIZ()) {
            IMKevaConfig.Companion.getClass();
            C1750190vXK.LIZ().setUserCircleData(GsonUtil.LJIIIZ(listLIZ));
            C1750190vXK.LIZ().setUserCircleLastUpdateTs(jLIZJ);
            LIZIZ = null;
        }
    }
}
