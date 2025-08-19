package X;

import Y.ARunnableS379S0100000_43;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInteractContainerFragment;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.176d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210168176d implements C177S {
    public final /* synthetic */ AnchorInteractContainerFragment LIZ;

    @Override // X.C177S
    public final void LIZ() {
        this.LIZ.EV(1);
    }

    @Override // X.C177S
    public final void LIZJ() {
        AnchorInteractContainerFragment anchorInteractContainerFragment = this.LIZ;
        anchorInteractContainerFragment.x = true;
        LJFF(true, anchorInteractContainerFragment.y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C177S
    public final void LIZLLL() {
        View view;
        final Context context;
        View view2;
        ViewPager viewPager = (ViewPager) this.LIZ._$_findCachedViewById(R.id.zyd);
        if (viewPager != null) {
            int currentItem = viewPager.getCurrentItem();
            KProperty<Object>[] kPropertyArr = C17AO.LIZ;
            if (currentItem == 2) {
                return;
            }
        }
        Preference preference = AnonymousClass1768.LIZLLL;
        KProperty<?>[] kPropertyArr2 = AnonymousClass1768.LIZ;
        if (((Boolean) preference.getValue(null, kPropertyArr2[2])).booleanValue()) {
            return;
        }
        final AnonymousClass1774 anonymousClass1774 = this.LIZ.G;
        if (anonymousClass1774 != null && (view = anonymousClass1774.LIZ) != null && (context = view.getContext()) != null && (view2 = anonymousClass1774.LIZ) != null) {
            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.179r
                public final /* synthetic */ String c = "巅峰赛已开启";

                @Override // java.lang.Runnable
                public final void run() {
                    TabLayout.Tab tabAt;
                    View view3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    AnonymousClass1774 anonymousClass17742 = anonymousClass1774;
                    Context context2 = context;
                    String str = this.c;
                    View view4 = anonymousClass17742.LIZ;
                    if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._0tf_res_0x7f0aae86)) != null) {
                        KProperty<Object>[] kPropertyArr3 = C17AO.LIZ;
                        tabAt = ((TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getTabAt(2);
                    } else {
                        tabAt = null;
                    }
                    Object objLJ = C624702Pa.LJ(tabAt);
                    if ((objLJ instanceof View) && (view3 = (View) objLJ) != null) {
                        C1438100nPx c1438100nPx = anonymousClass17742.LIZIZ;
                        if (c1438100nPx != null) {
                            Intrinsics.checkNotNull(c1438100nPx);
                            c1438100nPx.LIZLLL();
                            anonymousClass17742.LIZIZ = null;
                        }
                        View viewInflate = LayoutInflater.from(context2).inflate(R.layout.__res_0x7f0d42c8, (ViewGroup) null);
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2hz_res_0x7f0ab94a)).setText(str);
                        C1438100nPx c1438100nPx2 = new C1438100nPx(context2);
                        c1438100nPx2.d = viewInflate;
                        c1438100nPx2.e = 0;
                        c1438100nPx2.f6901m = 5L;
                        c1438100nPx2.l = true;
                        c1438100nPx2.LIZ();
                        anonymousClass17742.LIZIZ = c1438100nPx2;
                        c1438100nPx2.LJIIIIZZ(view3, 1, 0, C1621630sBy.LIZJ(25.0f), C1621630sBy.LIZJ(15.0f));
                        UIUtils.updateLayoutMargin(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.m7h), C1621630sBy.LIZJ(14.0f), -3, -3, -3);
                    }
                }
            });
        }
        preference.setValue(null, kPropertyArr2[2], Boolean.TRUE);
    }

    public C210168176d(AnchorInteractContainerFragment anchorInteractContainerFragment) {
        this.LIZ = anchorInteractContainerFragment;
    }

    @Override // X.C177S
    public final void LJ(boolean z) {
        AnchorInteractContainerFragment anchorInteractContainerFragment = this.LIZ;
        anchorInteractContainerFragment.y = z;
        LJFF(anchorInteractContainerFragment.x, z);
    }

    @Override // X.C177S
    public final void LIZIZ(boolean z) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        CharSequence charSequenceLIZ;
        AnonymousClass1774 anonymousClass1774 = this.LIZ.G;
        if (anonymousClass1774 != null && anonymousClass1774.LIZJ != z) {
            anonymousClass1774.LIZJ = z;
            View view = anonymousClass1774.LIZ;
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0tf_res_0x7f0aae86)) != null) {
                KProperty<Object>[] kPropertyArr = C17AO.LIZ;
                TabLayout.Tab tabAt = ((TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).getTabAt(2);
                if (tabAt != null) {
                    if (z) {
                        charSequenceLIZ = AnonymousClass1774.LIZ();
                    } else {
                        charSequenceLIZ = "";
                    }
                    tabAt.setText(charSequenceLIZ);
                }
            }
            if (z && anonymousClass1774.LIZLLL) {
                anonymousClass1774.LIZLLL = false;
                View view2 = anonymousClass1774.LIZ;
                if (view2 != null) {
                    TimonTransmit.android_view_View_post(view2, new ARunnableS379S0100000_43(anonymousClass1774, 9));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00e5 A[PHI: r5
      0x00e5: PHI (r5v1 boolean) = (r5v0 boolean), (r5v6 boolean) binds: [B:72:0x00e1, B:11:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea A[PHI: r4 r5
      0x00ea: PHI (r4v1 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:75:0x00e6, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r5v2 boolean) = (r5v1 boolean), (r5v5 boolean) binds: [B:75:0x00e6, B:14:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210168176d.LJFF(boolean, boolean):void");
    }
}
