package X;

import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardListStyleRepository;
import com.bytedance.android.shopping.inflow.common.data.repo.InFeedCardRepository;
import com.bytedance.android.shopping.inflow.common.data.repo.MixedProductFeedRepository;
import com.bytedance.android.shopping.inflow.common.params.InFeedParams;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQM {
    public static final HashMap<String, InFeedCardRepository> LIZ = new HashMap<>();
    public static final HashMap<String, InFeedCardListStyleRepository> LIZIZ = new HashMap<>();
    public static final HashMap<String, MixedProductFeedRepository> LIZJ = new HashMap<>();

    public static InFeedCardListStyleRepository LIZIZ(InFeedParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strValueOf = String.valueOf(param.getUid());
        HashMap<String, InFeedCardListStyleRepository> map = LIZIZ;
        InFeedCardListStyleRepository inFeedCardListStyleRepository = map.get(strValueOf);
        if (inFeedCardListStyleRepository == null) {
            InFeedCardListStyleRepository inFeedCardListStyleRepository2 = new InFeedCardListStyleRepository(param);
            map.put(strValueOf, inFeedCardListStyleRepository2);
            return inFeedCardListStyleRepository2;
        }
        return inFeedCardListStyleRepository;
    }

    public static MixedProductFeedRepository LIZJ(InFeedParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strValueOf = String.valueOf(param.getUid());
        HashMap<String, MixedProductFeedRepository> map = LIZJ;
        MixedProductFeedRepository mixedProductFeedRepository = map.get(strValueOf);
        if (mixedProductFeedRepository == null) {
            MixedProductFeedRepository mixedProductFeedRepository2 = new MixedProductFeedRepository(param);
            map.put(strValueOf, mixedProductFeedRepository2);
            return mixedProductFeedRepository2;
        }
        return mixedProductFeedRepository;
    }

    public static InFeedCardRepository LIZLLL(InFeedParams param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strValueOf = String.valueOf(param.getUid());
        HashMap<String, InFeedCardRepository> map = LIZ;
        InFeedCardRepository inFeedCardRepository = map.get(strValueOf);
        if (inFeedCardRepository == null) {
            InFeedCardRepository inFeedCardRepository2 = new InFeedCardRepository(param);
            map.put(strValueOf, inFeedCardRepository2);
            return inFeedCardRepository2;
        }
        return inFeedCardRepository;
    }

    public static void LIZ(InFeedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InFeedCardRepository inFeedCardRepositoryRemove = LIZ.remove(String.valueOf(params.getUid()));
        if (inFeedCardRepositoryRemove != null) {
            inFeedCardRepositoryRemove.release();
            inFeedCardRepositoryRemove.a.LIZ();
        }
        InFeedCardListStyleRepository inFeedCardListStyleRepositoryRemove = LIZIZ.remove(String.valueOf(params.getUid()));
        if (inFeedCardListStyleRepositoryRemove != null) {
            inFeedCardListStyleRepositoryRemove.release();
            inFeedCardListStyleRepositoryRemove.a.LIZ();
        }
    }
}
