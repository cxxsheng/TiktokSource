package X;

import X.C0C30;
import X.InterfaceC285270Azy;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Azv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285240Azv<ImageInfo extends InterfaceC285270Azy, PageViewHolder extends C0C30> extends PagerAdapter {
    public final LayoutInflater a;
    public final InterfaceC285250Azw<ImageInfo, PageViewHolder> b;
    public final List<ImageInfo> c;
    public final SparseArray<View> d;
    public final Map<ImageInfo, PageViewHolder> e;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.c).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append('/');
        sb.append(((ArrayList) this.c).size());
        return StringBuilderCache.release(sb);
    }

    public final void setData(List<? extends ImageInfo> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.c).clear();
        this.d.clear();
        ((LinkedHashMap) this.e).clear();
        ((ArrayList) this.c).addAll(data);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    public C285240Azv(LayoutInflater inflater, C311520C2x viewHolderProvider) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(viewHolderProvider, "viewHolderProvider");
        this.a = inflater;
        this.b = viewHolderProvider;
        this.c = new ArrayList();
        this.d = new SparseArray<>();
        this.e = new LinkedHashMap();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.d.get(i);
        if (view != null && view.getParent() == null) {
            container.addView(view);
            return view;
        }
        InterfaceC285270Azy interfaceC285270Azy = (InterfaceC285270Azy) ((ArrayList) this.c).get(i);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a, R.layout.__res_0x7f0d1da6, container, false);
        InterfaceC285250Azw<ImageInfo, PageViewHolder> interfaceC285250Azw = this.b;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.e.put(interfaceC285270Azy, interfaceC285250Azw.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC285270Azy));
        this.d.put(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.c, i);
        if (orNull != null) {
            this.e.remove(orNull);
        }
        if (obj instanceof View) {
            view = (View) obj;
        } else {
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
    }
}
