package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.19dc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21626519dc implements InterfaceC1296730jjw {
    public final Context LIZ;
    public final ScrollableViewPager LIZIZ;
    public final C858760Xfj LIZJ;
    public final AbstractC21647719h2 LIZLLL;
    public final C21626919dg LJ;

    @Override // X.InterfaceC1296730jjw
    public final void b() {
    }

    @Override // X.InterfaceC1296730jjw
    public final boolean e() {
        C858760Xfj c858760Xfj = this.LIZJ;
        if (c858760Xfj != null && C02Q0.LIZ(c858760Xfj.f)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1296730jjw
    public final void addOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        ScrollableViewPager scrollableViewPager = this.LIZIZ;
        if (scrollableViewPager != null) {
            scrollableViewPager.LIZJ(onPageChangeListener);
        }
    }

    @Override // X.InterfaceC1296730jjw
    public final void removeOnPageChangeListener(ViewPager.OnPageChangeListener onPageChangeListener) {
        ScrollableViewPager scrollableViewPager = this.LIZIZ;
        if (scrollableViewPager != null) {
            scrollableViewPager.LJJIJLIJ(onPageChangeListener);
        }
    }

    @Override // X.InterfaceC1296730jjw
    public final void f(Aweme aweme, String str) {
        c(aweme, str, true);
    }

    @Override // X.InterfaceC1296730jjw
    public final void d(Boolean bool, TabRouteConfig tabRouteConfig) {
        boolean z;
        if (this.LIZIZ != null) {
            if (this.LIZLLL.isCurrentPager("page_feed")) {
                boolean zIsCurrentPager = this.LIZLLL.isCurrentPager("page_feed");
                boolean z2 = this.LIZLLL.dl1("page_feed") instanceof InterfaceC1339640kr9;
                if (this.LIZJ != null && z2) {
                    z = true;
                } else {
                    z = false;
                }
                if (zIsCurrentPager && z) {
                    return;
                }
                this.LIZLLL.dl1("page_feed");
                return;
            }
            if (bool != null) {
                this.LIZLLL.Hl1(tabRouteConfig, "page_feed", bool.booleanValue());
            } else {
                EventBusWrapper.postSticky(new C0XZB(true));
                this.LIZLLL.Il1("page_feed", tabRouteConfig);
            }
        }
    }

    public C21626519dc(Context context, ScrollableViewPager scrollableViewPager, C858760Xfj c858760Xfj) {
        if (context instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context;
            this.LIZLLL = AbstractC21647719h2.Ql1(fragmentActivity);
            this.LJ = C0M4G.LIZ(fragmentActivity);
        }
        this.LIZ = context;
        this.LIZIZ = scrollableViewPager;
        this.LIZJ = c858760Xfj;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x010f  */
    @Override // X.InterfaceC1296730jjw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(com.ss.android.ugc.aweme.feed.model.Aweme r9, final java.lang.String r10, final boolean r11) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21626519dc.c(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, boolean):void");
    }
}
