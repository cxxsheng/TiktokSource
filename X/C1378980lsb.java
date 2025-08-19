package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.RenamedArrayMap;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.IMStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lsb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378980lsb extends PagerAdapter {
    public final List<C1379050lsi> a;
    public final InterfaceC1379250lt2 b;
    public final InterfaceC1379660lth c;
    public final InterfaceC1379550ltW d;
    public final InterfaceC1379800ltv e;
    public final C0S5C f;
    public final MutableLiveData<Integer> g;
    public final RenamedArrayMap<Integer, View> h;

    public final MyStickerRecyclerViewContainer LJJ() {
        for (Map.Entry<Integer, View> entry : this.h.entrySet()) {
            if (entry.getValue() instanceof MyStickerRecyclerViewContainer) {
                View value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer");
                return (MyStickerRecyclerViewContainer) value;
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (this.a.isEmpty()) {
            return 0;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!this.d.LJIILLIIL()), Integer.valueOf(this.a.size() + 1));
        Integer numValueOf = Integer.valueOf(this.a.size());
        if (objLIZ == null) {
            objLIZ = numValueOf;
        }
        return ((Number) objLIZ).intValue();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        View c1379210lsy;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.h.get(Integer.valueOf(i));
        if (view != null) {
            ViewParent parent = view.getParent();
            if (!Intrinsics.areEqual(parent, container)) {
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                container.addView(view);
            }
            return view;
        }
        if (!this.d.LJIILLIIL()) {
            if (i == 0) {
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c1379210lsy = new MyStickerRecyclerViewContainer(context, this.b, this.c, this.d, this.e, this.g);
                c1379210lsy.setTag("my_sticker_page");
            } else {
                int i2 = i - 1;
                if (C1379000lsd.LIZ(this.a.get(i2))) {
                    Context context2 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    c1379210lsy = new IMStickerRecyclerViewContainer(context2, this.a.get(i2), this.b, this.c, this.d, this.e, this.g);
                } else {
                    Context context3 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    c1379210lsy = new C1379210lsy(context3, i + 1, this.a.get(i2), this.d, this.c, this.e, this.g, Intrinsics.areEqual(this.a.get(i2).LIZIZ, container.getContext().getResources().getString(R.string.__res_0x7f113e99)));
                }
            }
        } else if (C1379000lsd.LIZ(this.a.get(i))) {
            Context context4 = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            c1379210lsy = new IMStickerRecyclerViewContainer(context4, this.a.get(i), this.b, this.c, this.d, this.e, this.g);
        } else {
            Context context5 = container.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            c1379210lsy = new C1379210lsy(context5, i + 1, this.a.get(i), this.d, this.c, this.e, this.g, Intrinsics.areEqual(this.a.get(i).LIZIZ, container.getContext().getResources().getString(R.string.__res_0x7f113e99)));
        }
        container.addView(c1379210lsy);
        this.h.put(Integer.valueOf(i), c1379210lsy);
        return c1379210lsy;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        if ((object instanceof View) && (view = (View) object) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        }
    }

    public C1378980lsb(List<C1379050lsi> categories, InterfaceC1379250lt2 repository, InterfaceC1379660lth actions, InterfaceC1379550ltW datas, InterfaceC1379800ltv stickerClickListener, C0S5C c0s5c, MutableLiveData<Integer> pageSelectStatus) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(stickerClickListener, "stickerClickListener");
        Intrinsics.checkNotNullParameter(pageSelectStatus, "pageSelectStatus");
        this.a = categories;
        this.b = repository;
        this.c = actions;
        this.d = datas;
        this.e = stickerClickListener;
        this.f = c0s5c;
        this.g = pageSelectStatus;
        this.h = new RenamedArrayMap<>();
    }
}
