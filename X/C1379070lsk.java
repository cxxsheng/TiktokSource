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
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.IMStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.InfoStickerListView;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379070lsk extends PagerAdapter {
    public final List<C1379050lsi> a;
    public final C1380380lur b;
    public final Function1<String, C1379120lsp> c;
    public final Function1<String, C1379920lu7> d;
    public final boolean e;
    public final MutableLiveData<Integer> f;
    public final RenamedArrayMap<Integer, View> g;

    public final MyStickerListView LJJI() {
        for (Map.Entry<Integer, View> entry : this.g.entrySet()) {
            if (entry.getValue() instanceof MyStickerListView) {
                View value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView");
                return (MyStickerListView) value;
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (this.a.isEmpty()) {
            return 0;
        }
        Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!this.e), Integer.valueOf(this.a.size() + 1));
        Integer numValueOf = Integer.valueOf(this.a.size());
        if (objLIZ == null) {
            objLIZ = numValueOf;
        }
        return ((Number) objLIZ).intValue();
    }

    public final IMStickerListView LJJ(String listId) {
        Intrinsics.checkNotNullParameter(listId, "listId");
        for (Map.Entry<Integer, View> entry : this.g.entrySet()) {
            if (entry.getValue() instanceof IMStickerListView) {
                View value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.IMStickerListView");
                if (Intrinsics.areEqual(((IMStickerListView) value).getListId(), listId)) {
                    View value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.IMStickerListView");
                    return (IMStickerListView) value2;
                }
            }
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return Intrinsics.areEqual(view, object);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        View infoStickerListView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.g.get(Integer.valueOf(i));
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
        if (!this.e) {
            if (i == 0) {
                Context context = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                infoStickerListView = new MyStickerListView(context, this.b, this.f);
                infoStickerListView.setTag("my_sticker_page");
            } else {
                int i2 = i - 1;
                C1379050lsi c1379050lsi = this.a.get(i2);
                String strLIZ = C500380Jd3.LIZ();
                if (C1379000lsd.LIZ(c1379050lsi)) {
                    Context context2 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    infoStickerListView = new IMStickerListView(context2, this.a.get(i2), this.c.invoke(strLIZ), strLIZ, this.f);
                } else {
                    Context context3 = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    infoStickerListView = new InfoStickerListView(context3, i + 1, this.a.get(i2), this.f, this.d.invoke(strLIZ), strLIZ, Intrinsics.areEqual(this.a.get(i2).LIZIZ, container.getContext().getResources().getString(R.string.__res_0x7f113e99)));
                }
            }
        } else {
            C1379050lsi c1379050lsi2 = this.a.get(i);
            String strLIZ2 = C500380Jd3.LIZ();
            if (C1379000lsd.LIZ(c1379050lsi2)) {
                Context context4 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                infoStickerListView = new IMStickerListView(context4, this.a.get(i - 1), this.c.invoke(strLIZ2), strLIZ2, this.f);
            } else {
                Context context5 = container.getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                infoStickerListView = new InfoStickerListView(context5, i + 1, this.a.get(i), this.f, this.d.invoke(strLIZ2), strLIZ2, Intrinsics.areEqual(this.a.get(i).LIZIZ, container.getContext().getResources().getString(R.string.__res_0x7f113e99)));
            }
        }
        container.addView(infoStickerListView);
        this.g.put(Integer.valueOf(i), infoStickerListView);
        return infoStickerListView;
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

    public C1379070lsk(List categories, C1380380lur myStickerListAction, Function1 imStickerListActionGetter, Function1 infoStickerListActionGetter, MutableLiveData pageSelectStatus) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(myStickerListAction, "myStickerListAction");
        Intrinsics.checkNotNullParameter(imStickerListActionGetter, "imStickerListActionGetter");
        Intrinsics.checkNotNullParameter(infoStickerListActionGetter, "infoStickerListActionGetter");
        Intrinsics.checkNotNullParameter(pageSelectStatus, "pageSelectStatus");
        this.a = categories;
        this.b = myStickerListAction;
        this.c = imStickerListActionGetter;
        this.d = infoStickerListActionGetter;
        this.e = false;
        this.f = pageSelectStatus;
        this.g = new RenamedArrayMap<>();
    }
}
