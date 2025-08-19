package X;

import android.content.Context;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ng6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C604190Ng6 {
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0NLE.LIZ() != 0) {
            InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(context, true)).asyncInflate();
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0edd, 7, "ec_tabkit_tab_layout_item");
            inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0edb, 1, "ec_tabkit_fragment_h5");
            inflateTransactionAsyncInflate.commit();
        }
    }
}
