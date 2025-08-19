package X;

import android.content.Context;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.opt.asyncInflate.InflateTransaction;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C624830OVy {
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        InflateTransaction inflateTransactionAsyncInflate = ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(context, true)).asyncInflate();
        inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0da7, 1, "ec_explain_card_uimodule_above");
        inflateTransactionAsyncInflate.addTarget(R.layout.__res_0x7f0d0da5, 1, "ec_explain_card_bottom_layout");
        inflateTransactionAsyncInflate.commit();
    }
}
