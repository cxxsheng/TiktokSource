package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;

/* renamed from: X.0Nru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611510Nru {
    public static final C611510Nru LIZ = new C611510Nru();

    public static View LIZ(Context context, int i) {
        View view$default = IAsyncInflater.DefaultImpls.getView$default(ShoppingAsyncInflater.Companion.get(context), i, null, false, 6, null);
        LIZ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view$default, new ViewGroup.LayoutParams(-1, -2));
        return view$default;
    }
}
