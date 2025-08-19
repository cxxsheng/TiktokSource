package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183861ASf extends PagerAdapter {
    public final Function2<Integer, MediaItem, C1AT8> a;
    public final List<MediaItem> b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2183861ASf(Function2<? super Integer, ? super MediaItem, ? extends C1AT8> pageViewProvider) {
        Intrinsics.checkNotNullParameter(pageViewProvider, "pageViewProvider");
        this.a = pageViewProvider;
        this.b = new ArrayList();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View p0, Object p1) {
        C1AT8 c1at8;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        if ((p1 instanceof C1AT8) && (c1at8 = (C1AT8) p1) != null && c1at8.LIZIZ() == p0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        C1AT8 c1at8 = (C1AT8) this.a.invoke(Integer.valueOf(i), ((ArrayList) this.b).get(i));
        container.addView(c1at8.LIZIZ());
        return c1at8;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object item) {
        C1AT8 c1at8;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(item, "item");
        if ((item instanceof C1AT8) && (c1at8 = (C1AT8) item) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, c1at8.LIZIZ());
            c1at8.LIZ();
        }
    }
}
