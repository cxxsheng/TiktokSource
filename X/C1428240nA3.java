package X;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nA3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1428240nA3 extends AbstractC1428230nA2 {
    @Override // X.AbstractC1428230nA2
    public final boolean LIZ(long j, Map<String, ? extends Object> map) {
        if (map != null) {
            Object obj = map.get("selected_group_id");
            if ((obj instanceof Long) && j == ((Number) obj).longValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1428230nA2
    public final boolean LIZIZ(List data, final ViewPager viewPager, final int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (viewPager == null || viewPager.getCurrentItem() == i) {
            return true;
        }
        TimonTransmit.android_view_View_post(viewPager, new Runnable() { // from class: X.0nA4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                viewPager.setCurrentItem(i);
            }
        });
        return true;
    }
}
