package X;

import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.tab.MPFTabChangeComponent;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208921BQp implements InterfaceC1660210tCC {
    public final String a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ MPFTabChangeComponent d;

    @Override // X.InterfaceC1660210tCC
    public final String getListenerId() {
        return "MPFTabChangeComponent#CommonTabChangeListener";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i != 0) {
            if (i == 1) {
                this.d.f.put(this.a, "slide");
                this.d.e = true;
                return;
            }
            return;
        }
        this.d.f.put(this.a, "click");
        this.d.g.put(this.a, Boolean.FALSE);
        this.d.e = false;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        C2207911BMs c2207911BMsLIZ;
        C2207911BMs c2207911BMsLIZIZ;
        String tabId;
        ITopTabAbility topTabAbility;
        if (!Intrinsics.areEqual(this.a, "homepage_home") ? (c2207911BMsLIZ = C2208911BQo.LIZIZ.LIZ(this.d.getActivity(), this.a)) == null || (c2207911BMsLIZIZ = c2207911BMsLIZ.LIZIZ(i)) == null || (tabId = c2207911BMsLIZIZ.LIZ) == null : (topTabAbility = EzHomePage.getTopTabAbility()) == null || (tabId = topTabAbility.getTabId(i, false)) == null) {
            tabId = "";
        }
        if (Intrinsics.areEqual(((LinkedHashMap) this.d.f).get(this.a), "slide")) {
            C1BNC.LIZIZ(tabId, this.d.BC());
        }
        this.d.LLII(i, tabId, this.a, this.c);
        this.d.a.put(this.a, new Pair<>(Integer.valueOf(i), tabId));
        this.c = false;
    }

    public C2208921BQp(MPFTabChangeComponent mPFTabChangeComponent, String parentTabId) {
        Intrinsics.checkNotNullParameter(parentTabId, "parentTabId");
        this.d = mPFTabChangeComponent;
        this.a = parentTabId;
        this.b = true;
        this.c = true;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (this.b && i == 0 && Float.compare(f, 0.0f) == 0 && i2 == 0) {
            onPageSelected(0);
        }
        this.b = false;
    }
}
