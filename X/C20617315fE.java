package X;

import com.bytedance.android.shopping.deepfeed.data.DeepFeedQueryParam;
import com.bytedance.android.shopping.deepfeed.data.repo.DeepFeedProductRepository;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15fE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20617315fE {
    public static final HashMap<String, DeepFeedProductRepository> LIZ = new HashMap<>();

    public static DeepFeedProductRepository LIZ(DeepFeedQueryParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        String strValueOf = String.valueOf(param.getUid());
        HashMap<String, DeepFeedProductRepository> map = LIZ;
        DeepFeedProductRepository deepFeedProductRepository = map.get(strValueOf);
        if (deepFeedProductRepository == null) {
            DeepFeedProductRepository deepFeedProductRepository2 = new DeepFeedProductRepository(param);
            map.put(strValueOf, deepFeedProductRepository2);
            return deepFeedProductRepository2;
        }
        return deepFeedProductRepository;
    }
}
