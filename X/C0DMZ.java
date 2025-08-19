package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.shopping.model.FeedCardProduct;
import kotlin.Pair;

/* renamed from: X.0DMZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DMZ extends ViewModel {
    public static final /* synthetic */ int d = 0;
    public C0DMX a;
    public final MutableLiveData<Pair<FeedCardProduct, Integer>> b = new MutableLiveData<>();
    public final MutableLiveData<PromotionProductStruct> c = new MutableLiveData<>();

    public final void Zk1(FeedCardProduct feedCardProduct) {
        PromotionProductStruct product;
        if (feedCardProduct != null && (product = feedCardProduct.getProduct()) != null) {
            this.c.postValue(product);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x01d6 A[PHI: r39
      0x01d6: PHI (r39v10 java.lang.String) = (r39v2 java.lang.String), (r39v11 java.lang.String) binds: [B:86:0x01d4, B:84:0x01d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01dc A[PHI: r39
      0x01dc: PHI (r39v9 java.lang.String) = (r39v2 java.lang.String), (r39v10 java.lang.String) binds: [B:86:0x01d4, B:88:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e0 A[PHI: r39 r40
      0x01e0: PHI (r39v3 java.lang.String) = (r39v9 java.lang.String), (r39v10 java.lang.String) binds: [B:90:0x01de, B:88:0x01da] A[DONT_GENERATE, DONT_INLINE]
      0x01e0: PHI (r40v2 java.lang.String) = (r40v7 java.lang.String), (r40v8 java.lang.String) binds: [B:90:0x01de, B:88:0x01da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e6 A[PHI: r39 r40
      0x01e6: PHI (r39v8 java.lang.String) = (r39v3 java.lang.String), (r39v9 java.lang.String) binds: [B:92:0x01e4, B:90:0x01de] A[DONT_GENERATE, DONT_INLINE]
      0x01e6: PHI (r40v6 java.lang.String) = (r40v2 java.lang.String), (r40v7 java.lang.String) binds: [B:92:0x01e4, B:90:0x01de] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea A[PHI: r39 r40 r41
      0x01ea: PHI (r39v7 java.lang.String) = (r39v3 java.lang.String), (r39v8 java.lang.String) binds: [B:92:0x01e4, B:94:0x01e8] A[DONT_GENERATE, DONT_INLINE]
      0x01ea: PHI (r40v5 java.lang.String) = (r40v2 java.lang.String), (r40v6 java.lang.String) binds: [B:92:0x01e4, B:94:0x01e8] A[DONT_GENERATE, DONT_INLINE]
      0x01ea: PHI (r41v5 java.lang.String) = (r41v2 java.lang.String), (r41v6 java.lang.String) binds: [B:92:0x01e4, B:94:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f0 A[PHI: r39 r40 r41
      0x01f0: PHI (r39v4 java.lang.String) = (r39v7 java.lang.String), (r39v8 java.lang.String) binds: [B:96:0x01ee, B:94:0x01e8] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r40v3 java.lang.String) = (r40v5 java.lang.String), (r40v6 java.lang.String) binds: [B:96:0x01ee, B:94:0x01e8] A[DONT_GENERATE, DONT_INLINE]
      0x01f0: PHI (r41v3 java.lang.String) = (r41v5 java.lang.String), (r41v6 java.lang.String) binds: [B:96:0x01ee, B:94:0x01e8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(com.bytedance.android.shopping.model.FeedCardProduct r58, com.bytedance.android.shopping.model.CommerceInteractiveLogData r59) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DMZ.Yk1(com.bytedance.android.shopping.model.FeedCardProduct, com.bytedance.android.shopping.model.CommerceInteractiveLogData):void");
    }
}
