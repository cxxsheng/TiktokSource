package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;

/* renamed from: X.0gO1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167820gO1 extends LayoutInflater {
    public C1167820gO1(Context context) {
        super(context);
    }

    @Override // android.view.LayoutInflater
    public final LayoutInflater cloneInContext(Context context) {
        return LayoutInflater.from(getContext()).cloneInContext(context);
    }

    @Override // android.view.LayoutInflater
    public final View inflate(int i, ViewGroup viewGroup, boolean z) {
        Context context = getContext();
        View viewLIZIZ = SearchPerformanceHelper.LIZIZ(context, i);
        if (viewLIZIZ == null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, z);
        }
        return viewLIZIZ;
    }
}
