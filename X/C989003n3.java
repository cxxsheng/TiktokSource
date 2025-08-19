package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03n3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C989003n3<V> {
    public final List<V> LIZ;
    public final C985503mU LIZIZ;
    public final ViewPager LIZJ;

    public C989003n3(FrameLayout parent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        this.LIZ = new ArrayList();
        C985503mU c985503mU = new C985503mU();
        this.LIZIZ = c985503mU;
        ViewPager viewPager = new ViewPager(context);
        this.LIZJ = viewPager;
        parent.addView(viewPager, new ViewGroup.LayoutParams(-1, -1));
        viewPager.setAdapter(c985503mU);
    }

    public static void LIZ(C989003n3 c989003n3, List list) throws Resources.NotFoundException {
        ((ArrayList) c989003n3.LIZ).clear();
        if (list != null) {
            ((ArrayList) c989003n3.LIZ).addAll(list);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setItems, count:");
        sb.append(((ArrayList) c989003n3.LIZ).size());
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        c989003n3.LIZIZ.a = ((ArrayList) c989003n3.LIZ).size();
        c989003n3.LIZIZ.notifyDataSetChanged();
        if (((ArrayList) c989003n3.LIZ).size() > 0) {
            c989003n3.LIZJ.setCurrentItem(0);
        }
    }
}
