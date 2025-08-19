package X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359730lNY {
    public final ViewPager LIZ;
    public final TabLayout LIZIZ;
    public final View LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final List<Pair<C1355640lGx, Function0<View>>> LJI;
    public final C1359740lNZ LJII;
    public final PublishSubject<Pair<C1355640lGx, Integer>> LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lNZ] */
    public C1359730lNY(ViewPager innerViewPager, TabLayout innerTabLayout, View contentView, boolean z) {
        Intrinsics.checkNotNullParameter(innerViewPager, "innerViewPager");
        Intrinsics.checkNotNullParameter(innerTabLayout, "innerTabLayout");
        Intrinsics.checkNotNullParameter(contentView, "contentView");
        this.LIZ = innerViewPager;
        this.LIZIZ = innerTabLayout;
        this.LIZJ = contentView;
        this.LIZLLL = z;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = new ArrayList();
        this.LJII = new PagerAdapter() { // from class: X.0lNZ
            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object obj) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(obj, "obj");
                return view == obj;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return ((ArrayList) this.a.LJI).size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup container, int i) {
                Intrinsics.checkNotNullParameter(container, "container");
                Object objInvoke = ((Function0) ((Pair) ((ArrayList) this.a.LJI).get(i)).getSecond()).invoke();
                container.addView((View) objInvoke);
                return objInvoke;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup container, int i, Object obj) {
                View view;
                InterfaceC1359640lNP interfaceC1359640lNP;
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(obj, "obj");
                if ((obj instanceof View) && (view = (View) obj) != null) {
                    C1359730lNY c1359730lNY = this.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
                    if (!c1359730lNY.LJFF) {
                        Object tag = view.getTag(R.id.lu1);
                        if ((tag instanceof InterfaceC1359640lNP) && (interfaceC1359640lNP = (InterfaceC1359640lNP) tag) != null) {
                            interfaceC1359640lNP.destroy();
                        }
                    }
                }
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void setPrimaryItem(ViewGroup container, int i, Object obj) {
                View view;
                InterfaceC1359340lMv interfaceC1359340lMv;
                Intrinsics.checkNotNullParameter(container, "container");
                Intrinsics.checkNotNullParameter(obj, "obj");
                super.setPrimaryItem(container, i, obj);
                if (this.a.LIZLLL && (obj instanceof View) && (view = (View) obj) != null) {
                    Object tag = view.getTag(R.id.lu1);
                    if ((tag instanceof InterfaceC1359340lMv) && (interfaceC1359340lMv = (InterfaceC1359340lMv) tag) != null) {
                        interfaceC1359340lMv.LIZIZ();
                    }
                }
            }
        };
        PublishSubject<Pair<C1355640lGx, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIIIZZ = publishSubjectCreate;
        innerViewPager.addOnPageChangeListener(new C2235351CUg(this.LIZIZ));
        innerTabLayout.addOnTabSelectedListener(new InterfaceC744600T2p() { // from class: X.0lNX
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z2) throws Resources.NotFoundException {
                Object first;
                InterfaceC1359640lNP interfaceC1359640lNP;
                Intrinsics.checkNotNullParameter(tab, "tab");
                int i = tab.LIZLLL;
                C1359730lNY c1359730lNY = this.LIZ;
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(c1359730lNY.LJI, i);
                if (pair != null && (first = pair.getFirst()) != null) {
                    if (i < c1359730lNY.LJII.getCount()) {
                        c1359730lNY.LIZ.setCurrentItem(i, true);
                    }
                    if (c1359730lNY.LJ) {
                        Object tag = ((View) ((Function0) ((Pair) ((ArrayList) c1359730lNY.LJI).get(i)).getSecond()).invoke()).getTag(R.id.lu1);
                        if ((tag instanceof InterfaceC1359640lNP) && (interfaceC1359640lNP = (InterfaceC1359640lNP) tag) != null) {
                            interfaceC1359640lNP.loadData();
                        }
                    }
                    c1359730lNY.LJIIIIZZ.onNext(TuplesKt.to(first, Integer.valueOf(i)));
                }
            }
        });
    }
}
