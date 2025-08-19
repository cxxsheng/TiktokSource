package X;

import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.repo.InFeedProductRepository;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15fD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20617215fD {
    public static final HashMap<String, InFeedProductRepository> LIZ = new HashMap<>();

    public static InFeedProductRepository LIZ(InFeedQueryParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strValueOf = String.valueOf(param.getUid());
        HashMap<String, InFeedProductRepository> map = LIZ;
        InFeedProductRepository inFeedProductRepository = map.get(strValueOf);
        if (inFeedProductRepository == null) {
            InFeedProductRepository inFeedProductRepository2 = new InFeedProductRepository(param);
            map.put(strValueOf, inFeedProductRepository2);
            return inFeedProductRepository2;
        }
        return inFeedProductRepository;
    }
}
