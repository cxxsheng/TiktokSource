package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.ss.android.ugc.aweme.discover.model.GsTab;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ghw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180170ghw extends AbsPagerAdapter {
    public final Context a;
    public final boolean b;
    public final int c;
    public List<GsTab> d;
    public int e;
    public DmtTabLayout f;
    public Fragment g;
    public String h;
    public String i;
    public String j;
    public InterfaceC1179700ghB k;
    public InterfaceC1180260gi5 l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1180350giE f3004m;
    public final Map<Integer, WeakReference<View>> n;
    public boolean o;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<GsTab> list = this.d;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LJJ(int i) {
        GsTab gsTab;
        C1180120ghr c1180120ghr;
        View view;
        if (C333301Ay.LIZ()) {
            List<GsTab> list = this.d;
            Object tag = null;
            if (list != null && (gsTab = list.get(i)) != null && gsTab.getWordList() != null) {
                Reference reference = (Reference) ((LinkedHashMap) this.n).get(Integer.valueOf(i));
                if (reference != null && (view = (View) reference.get()) != null) {
                    tag = view.getTag();
                }
                if ((tag instanceof C1180120ghr) && (c1180120ghr = (C1180120ghr) tag) != null) {
                    c1180120ghr.LIZ(this.e, gsTab, this.h, this.i, i, getCount(), this.o);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1180170ghw(Context context, boolean z, int i) {
        super(context, LayoutInflater.from(context));
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = z;
        this.c = i;
        this.e = 1;
        this.i = "";
        this.n = new LinkedHashMap();
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        GsTab gsTab;
        C1180120ghr c1180120ghr;
        View view2 = view;
        Fragment fragment = this.g;
        if (fragment == null) {
            return new View(this.a);
        }
        List<GsTab> list = this.d;
        if (list != null && (gsTab = list.get(i)) != null && gsTab.getWordList() != null) {
            if (view2 == null) {
                c1180120ghr = new C1180120ghr(fragment, viewGroup, this.f, this.j, this.l, this.f3004m, this.k, this.b, i, this.c);
                view2 = c1180120ghr.LIZ;
                if (view2 != null) {
                    view2.setTag(c1180120ghr);
                }
            } else {
                Object tag = view2.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.commodity.holder.guidesearch.viewholder.CommodityGuideSearchV3PagerViewHolder");
                c1180120ghr = (C1180120ghr) tag;
            }
            if (i > 0 && C333301Ay.LIZ()) {
                this.n.put(Integer.valueOf(i), new WeakReference<>(view2));
            } else {
                c1180120ghr.LIZ(this.e, gsTab, this.h, this.i, i, getCount(), this.o);
            }
            if (view2 == null) {
                return new View(this.a);
            }
            return view2;
        }
        return new View(this.a);
    }
}
