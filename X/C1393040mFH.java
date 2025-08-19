package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dependence.beauty.BeautyLog;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.style.StyleView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mFH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1393040mFH implements InterfaceC1394060mGv {
    public final Context LIZ;
    public final View LIZIZ;
    public final C1393100mFN LIZJ;
    public final C1393080mFL LIZLLL;
    public final StyleTabLayout LJ;
    public final StyleView LJFF;

    @Override // X.InterfaceC1394060mGv
    public final void LIZIZ() {
        this.LJ.requestLayout();
    }

    public void LIZJ(int i) {
        if (i <= 1) {
            this.LJ.setHideIndicatorView(true);
        } else {
            this.LJ.setHideIndicatorView(false);
        }
    }

    public void LIZLLL(int i) {
        if (i == 1) {
            this.LJ.setTabMode(1);
            ViewGroup.LayoutParams layoutParams = this.LJ.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.leftMargin = (int) UIUtils.dip2Px(this.LIZ, 76.0f);
            layoutParams2.setMarginStart((int) UIUtils.dip2Px(this.LIZ, 76.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams2);
            return;
        }
        int iDip2Px = 0;
        this.LJ.setTabMode(0);
        ViewGroup.LayoutParams layoutParams3 = this.LJ.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
        if (this.LIZJ.LIZIZ) {
            iDip2Px = (int) UIUtils.dip2Px(this.LIZ, 56.0f);
        }
        layoutParams4.leftMargin = iDip2Px;
        layoutParams4.setMarginStart(iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJ, layoutParams4);
    }

    @Override // X.InterfaceC1394060mGv
    public final void LIZ(final List<BeautyCategory> categories) {
        BeautyCategory next;
        C1374850llw tabAt;
        InterfaceC1393130mFQ interfaceC1393130mFQ;
        Intrinsics.checkNotNullParameter(categories, "categories");
        final ArrayList arrayList = new ArrayList();
        Iterator<BeautyCategory> it = categories.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getCategoryResponse().getId());
        }
        ArrayList arrayList2 = (ArrayList) categories;
        LIZJ(arrayList2.size());
        LIZLLL(arrayList2.size());
        this.LJ.removeAllTabs();
        for (BeautyCategory beautyCategory : categories) {
            BeautyLog beautyLog = BeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LJT addTab: ");
            sb.append(beautyCategory.getCategoryResponse().getName());
            String strRelease = StringBuilderCache.release(sb);
            beautyLog.getClass();
            BeautyLog.LIZIZ(strRelease);
            Context context = this.LIZ;
            C1369710lde c1369710ldeLIZ = C1369720ldf.LIZ(context);
            if (TextUtils.isEmpty(beautyCategory.getCategoryResponse().getIcon_normal_url())) {
                c1369710ldeLIZ.setText(beautyCategory.getCategoryResponse().getName());
            } else {
                String icon_normal_url = beautyCategory.getCategoryResponse().getIcon_normal_url();
                if (icon_normal_url == null) {
                    icon_normal_url = "";
                }
                c1369710ldeLIZ.setImage(icon_normal_url);
            }
            c1369710ldeLIZ.setSelectColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), this.LIZJ.LJI.LIZJ));
            c1369710ldeLIZ.setUnSelectColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), this.LIZJ.LJI.LIZLLL));
            C1374850llw c1374850llwNewTab = this.LJ.newTab();
            c1374850llwNewTab.LJ = c1369710ldeLIZ;
            c1374850llwNewTab.LIZJ();
            C2235331CUe c2235331CUe = c1374850llwNewTab.LJII;
            if (c2235331CUe != null) {
                c2235331CUe.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c2235331CUe.getContext(), R.color.transparent));
            }
            this.LJ.addTab(c1374850llwNewTab, false);
        }
        this.LJ.setSelectedTabIndicatorColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZ.getResources(), this.LIZJ.LJI.LJ));
        this.LJ.setOnTabClickListener(new InterfaceC1367340lZp() { // from class: X.0mFI
            @Override // X.InterfaceC1367340lZp
            public final void LIZ(C1374850llw c1374850llw) {
                Object next2;
                InterfaceC1393130mFQ interfaceC1393130mFQ2;
                c1374850llw.LIZIZ();
                List<BeautyCategory> list = categories;
                ArrayList<String> arrayList3 = arrayList;
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(arrayList3.get(c1374850llw.LIZLLL), ((BeautyCategory) next2).getCategoryResponse().getId())) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                BeautyCategory beautyCategory2 = (BeautyCategory) next2;
                if (beautyCategory2 != null) {
                    C1393080mFL c1393080mFL = this.LIZLLL;
                    c1393080mFL.getClass();
                    C1394050mGu c1394050mGu = c1393080mFL.LIZIZ;
                    if (c1394050mGu != null && (interfaceC1393130mFQ2 = c1394050mGu.LIZ) != null) {
                        interfaceC1393130mFQ2.LIZ(beautyCategory2);
                    }
                    InterfaceC1393520mG3 interfaceC1393520mG3 = c1393080mFL.LIZJ;
                    if (interfaceC1393520mG3 != null) {
                        interfaceC1393520mG3.LIZIZ(beautyCategory2);
                    }
                }
            }
        });
        StyleTabLayout styleTabLayout = this.LJ;
        InterfaceC744600T2p interfaceC744600T2p = new InterfaceC744600T2p() { // from class: X.0mFJ
            @Override // X.InterfaceC744600T2p
            public final void LIZIZ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZJ(C1374850llw c1374850llw) {
            }

            @Override // X.InterfaceC744600T2p
            public final void LIZ(C1374850llw tab, boolean z) {
                Object next2;
                Intrinsics.checkNotNullParameter(tab, "tab");
                List<BeautyCategory> list = categories;
                ArrayList<String> arrayList3 = arrayList;
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (Intrinsics.areEqual(arrayList3.get(tab.LIZLLL), ((BeautyCategory) next2).getCategoryResponse().getId())) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                BeautyCategory beautyCategory2 = (BeautyCategory) next2;
                if (beautyCategory2 != null) {
                    C1393080mFL c1393080mFL = this.LIZLLL;
                    c1393080mFL.getClass();
                    c1393080mFL.LIZ.LJIJ(beautyCategory2);
                    c1393080mFL.LIZLLL.LIZLLL(beautyCategory2);
                }
            }
        };
        styleTabLayout.getClass();
        styleTabLayout.a = interfaceC744600T2p;
        Iterator<BeautyCategory> it2 = categories.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (next.getSelected()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BeautyCategory beautyCategory2 = next;
        if (beautyCategory2 != null && (tabAt = this.LJ.getTabAt(arrayList2.indexOf(beautyCategory2))) != null) {
            tabAt.LIZIZ();
            C1393080mFL c1393080mFL = this.LIZLLL;
            c1393080mFL.getClass();
            C1394050mGu c1394050mGu = c1393080mFL.LIZIZ;
            if (c1394050mGu != null && (interfaceC1393130mFQ = c1394050mGu.LIZ) != null) {
                interfaceC1393130mFQ.LIZ(beautyCategory2);
            }
            InterfaceC1393520mG3 interfaceC1393520mG3 = c1393080mFL.LIZJ;
            if (interfaceC1393520mG3 != null) {
                interfaceC1393520mG3.LIZIZ(beautyCategory2);
            }
        }
        if (this.LIZJ.LJI.LIZIZ) {
            this.LJ.setVisibility(0);
        } else {
            this.LJ.setVisibility(4);
        }
        if (arrayList2.size() > 4) {
            this.LJFF.setVisibility(0);
        } else {
            this.LJFF.setVisibility(8);
        }
    }

    public C1393040mFH(Context context, View parent, C1393100mFN viewConfig, C1393080mFL beautyListBusiness) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        Intrinsics.checkNotNullParameter(beautyListBusiness, "beautyListBusiness");
        this.LIZ = context;
        this.LIZIZ = parent;
        this.LIZJ = viewConfig;
        this.LIZLLL = beautyListBusiness;
        this.LJ = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._0rj_res_0x7f0aae27);
        this.LJFF = (StyleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id._36h_res_0x7f0ac37b);
    }
}
