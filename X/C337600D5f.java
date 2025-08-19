package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.opt.asyncInflate.CachedInflateTransaction;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337600D5f {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        CachedInflateTransaction cachedInflateTransactionAsyncInflate = ShoppingAsyncCacheInflater.Companion.get(activity).asyncInflate();
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f1, 1);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f0, 1);
        cachedInflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d05f2, 2);
        cachedInflateTransactionAsyncInflate.commit();
    }
}
