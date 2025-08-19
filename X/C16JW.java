package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mob.PoiChainDurationMonitor;
import com.ss.android.ugc.aweme.poi.search.location.PoiLocationSearchLayoutContainerView;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16JW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16JW extends PagerAdapter implements InterfaceC20796216Jh {
    public final List<C16JZ> a;
    public final PoiLocationSearchLayoutContainerView b;
    public int c;
    public boolean d;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object o) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(o, "o");
        return view == o;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (i != 0) {
            if (i != 1) {
                return "";
            }
            return C817760Vvn.LJFF(R.string.__res_0x7f116ab9);
        }
        return C817760Vvn.LJFF(R.string.__res_0x7f1102da);
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJFF(int i) {
        if (i == this.c) {
            synchronized (C1903590zWk.LIZ) {
                C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
                if (c1906470zbO != null) {
                    if (!c1906470zbO.LJ) {
                        PoiChainDurationMonitor poiChainDurationMonitor = c1906470zbO.LIZIZ;
                        C1015760cQl c1015760cQl = new C1015760cQl("poi_request_finish");
                        c1015760cQl.LIZLLL = true;
                        poiChainDurationMonitor.LIZLLL(c1015760cQl.LIZJ());
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJIILL(int i) {
        if (i == this.c) {
            synchronized (C1903590zWk.LIZ) {
                C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
                if (c1906470zbO != null) {
                    if (!c1906470zbO.LJ) {
                        c1906470zbO.LIZLLL++;
                        PoiChainDurationMonitor poiChainDurationMonitor = c1906470zbO.LIZIZ;
                        C1015760cQl c1015760cQl = new C1015760cQl("poi_request_send");
                        c1015760cQl.LIZLLL = true;
                        poiChainDurationMonitor.LIZLLL(c1015760cQl.LIZJ());
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJIJ(int i) {
        if (i == this.c) {
            synchronized (C1903590zWk.LIZ) {
                C1906470zbO c1906470zbO = C1903590zWk.LIZIZ;
                if (c1906470zbO != null) {
                    if (!c1906470zbO.LJ) {
                        c1906470zbO.LIZJ = true;
                        PoiChainDurationMonitor poiChainDurationMonitor = c1906470zbO.LIZIZ;
                        C1015760cQl c1015760cQl = new C1015760cQl("poi_content_fill_start");
                        c1015760cQl.LIZLLL = true;
                        poiChainDurationMonitor.LIZLLL(c1015760cQl.LIZJ());
                    }
                }
            }
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object obj = ((ArrayList) this.a).get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.view.View");
        container.addView((View) obj);
        return ((ArrayList) this.a).get(i);
    }

    public C16JW(Context context, PoiSearchDialogParams poiSearchDialogParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(poiSearchDialogParams, "poiSearchDialogParams");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        PoiLocationSearchLayoutContainerView poiLocationSearchLayoutContainerView = new PoiLocationSearchLayoutContainerView(context, null, 6);
        this.b = poiLocationSearchLayoutContainerView;
        arrayList.add(poiLocationSearchLayoutContainerView);
        poiLocationSearchLayoutContainerView.LJIILJJIL(poiSearchDialogParams);
        poiLocationSearchLayoutContainerView.setFmpEventListener(this);
        boolean z = context instanceof Activity;
        if (z) {
            poiLocationSearchLayoutContainerView.setActivity((Activity) context);
        }
        if (poiSearchDialogParams.isShopSearchShown()) {
            C20795716Jc c20795716Jc = new C20795716Jc(context);
            c20795716Jc.j = poiSearchDialogParams;
            c20795716Jc.c.LIZIZ(new ArrayList(), true);
            c20795716Jc.c.setOnHideImmListener(c20795716Jc);
            c20795716Jc.c.setPoiSearchBarCallback(c20795716Jc);
            c20795716Jc.LJIILJJIL(0);
            c20795716Jc.c.setHint(c20795716Jc.getContext().getString(R.string.__res_0x7f116ab0));
            arrayList.add(c20795716Jc);
            if (z) {
                c20795716Jc.setActivity((Activity) context);
            }
            c20795716Jc.setFmpEventListener(this);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }
}
