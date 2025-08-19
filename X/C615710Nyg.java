package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615710Nyg {
    public static C615690Nye LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C615690Nye(companion.get(context).getView(R.layout.__res_0x7f0d0e46, parent, false));
    }
}
