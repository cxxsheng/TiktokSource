package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.aweme.search.visualsearch.ab.VisualSearchOffscreenPageLimit;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.VisualSearchPagerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190690gyu extends C1190620gyn implements InterfaceC1190710gyw {
    public ViewPager2 c;
    public C1190490gya d;
    public InterfaceC1190580gyj e;
    public C867820XuL f;

    @Override // X.C1190620gyn, X.InterfaceC1190660gyr
    public final void LJI(C1190630gyo abilityContext) {
        C867820XuL c867820XuL;
        Object next;
        Intrinsics.checkNotNullParameter(abilityContext, "abilityContext");
        this.a = abilityContext;
        this.d = C881260Yav.LIZ(abilityContext.LIZIZ);
        FragmentActivity activity = abilityContext.LIZIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Object obj = null;
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            c867820XuL = null;
        } else {
            c867820XuL = (C867820XuL) ViewModelProviders.of(activity).get(C867820XuL.class);
        }
        this.f = c867820XuL;
        Iterator<T> it = abilityContext.LIZJ.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC1190580gyj)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof InterfaceC1190580gyj) {
            obj = next;
        }
        this.e = (InterfaceC1190580gyj) obj;
    }

    @Override // X.InterfaceC1190710gyw
    public final void LJII(int i, boolean z) {
        List<SearchData> list;
        ViewPager2 viewPager2;
        C1190490gya c1190490gya = this.d;
        if (c1190490gya != null && (list = c1190490gya.a) != null) {
            int size = ((ArrayList) list).size();
            if (i >= 0 && i <= size && (viewPager2 = this.c) != null) {
                viewPager2.setCurrentItem(i, z);
            }
        }
    }

    @Override // X.C1190620gyn, X.InterfaceC1190650gyq
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewPager2 viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfr);
        this.c = viewPager2;
        C1190630gyo c1190630gyo = this.a;
        if (c1190630gyo != null && viewPager2 != null) {
            viewPager2.setOffscreenPageLimit(((Number) VisualSearchOffscreenPageLimit.LIZ.getValue()).intValue());
            FragmentActivity fragmentActivity = c1190630gyo.LIZIZ;
            FragmentManager childFragmentManager = c1190630gyo.LIZ.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            Lifecycle lifecycle = c1190630gyo.LIZ.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            viewPager2.setAdapter(new VisualSearchPagerAdapter(fragmentActivity, childFragmentManager, lifecycle));
            viewPager2.setUserInputEnabled(false);
            viewPager2.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: X.0gyt
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public final void onPageSelected(int i) {
                    List<SearchData> list;
                    super.onPageSelected(i);
                    C1190690gyu c1190690gyu = this.a;
                    C1190490gya c1190490gya = c1190690gyu.d;
                    if (c1190490gya != null && (list = c1190490gya.a) != null) {
                        SearchData searchData = (SearchData) ((ArrayList) list).get(i);
                        searchData.isSelected().setValue(Boolean.TRUE);
                        for (SearchData searchData2 : list) {
                            if (!Intrinsics.areEqual(searchData2, searchData) && Intrinsics.areEqual(searchData2.isSelected().getValue(), Boolean.TRUE)) {
                                searchData2.isSelected().setValue(Boolean.FALSE);
                            }
                        }
                        C867820XuL c867820XuL = c1190690gyu.f;
                        if (c867820XuL != null) {
                            c867820XuL.a = searchData.getPageUuid();
                        }
                        InterfaceC1190580gyj interfaceC1190580gyj = c1190690gyu.e;
                        if (interfaceC1190580gyj != null) {
                            interfaceC1190580gyj.LIZIZ(searchData);
                        }
                    }
                    C1190490gya c1190490gya2 = this.a.d;
                    if (c1190490gya2 != null) {
                        c1190490gya2.c.setValue(c1190490gya2.b.getValue());
                        c1190490gya2.b.setValue(Integer.valueOf(i));
                    }
                }
            });
        }
    }
}
