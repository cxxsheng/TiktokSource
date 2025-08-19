package X;

import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;

/* renamed from: X.0DU1, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DU1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(ShoppingAsyncInflater shoppingAsyncInflater, InflateTransaction inflateTransaction, int i, int i2) {
        int viewCount = shoppingAsyncInflater.getViewCount(i);
        if (viewCount < i2) {
            inflateTransaction.addTarget(i, i2 - viewCount);
            return true;
        }
        return false;
    }
}
