package X;

import android.content.Context;
import com.bytedance.bdp.appbase.titlebar.BdpTitleBar;
import com.ss.android.ugc.aweme.R;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J7T, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J7T {
    public final synchronized C0J7S LIZ(BdpTitleBar bdpTitleBar) {
        C0J7S c0j7s;
        Intrinsics.checkNotNullParameter(bdpTitleBar, "bdpTitleBar");
        int iHashCode = bdpTitleBar.hashCode();
        ConcurrentHashMap<Integer, C0J7S> concurrentHashMap = C0J7S.d;
        c0j7s = concurrentHashMap.get(Integer.valueOf(iHashCode));
        if (c0j7s == null) {
            Context context = bdpTitleBar.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "bdpTitleBar.context");
            c0j7s = new C0J7S(context);
            if (bdpTitleBar.d) {
                c0j7s.a.getLayoutParams().height = (int) bdpTitleBar.getContext().getResources().getDimension(R.dimen.__res_0x7f0707c6);
            }
            concurrentHashMap.put(Integer.valueOf(iHashCode), c0j7s);
        }
        return c0j7s;
    }
}
