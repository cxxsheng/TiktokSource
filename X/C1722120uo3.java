package X;

import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MultiTypeInputPanelWith2Row;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportExperiment;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uo3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722120uo3 implements ViewPager.OnPageChangeListener {
    public int a;
    public final /* synthetic */ MultiTypeInputPanelWith2Row b;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C1722120uo3(MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row) {
        this.b = multiTypeInputPanelWith2Row;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        if (!ImAbNewReportExperiment.LIZ()) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIL(i + 1, "page_num");
            C1866710yZG.LJFF("chat_more_panel_slide", c1849320y7D.builder());
        }
        MultiTypeInputPanelWith2Row.ViewPagerAdapter viewPagerAdapter = this.b.i;
        MultiTypeInputPanelWith2Row.ViewPagerAdapter viewPagerAdapter2 = null;
        if (viewPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            viewPagerAdapter = null;
        }
        viewPagerAdapter.LJJI(i).LIZIZ(i);
        MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row = this.b;
        final boolean z = true;
        if (multiTypeInputPanelWith2Row.w) {
            SessionInfo sessionInfo = multiTypeInputPanelWith2Row.d.LIZ;
            MultiTypeInputPanelWith2Row.ViewPagerAdapter viewPagerAdapter3 = multiTypeInputPanelWith2Row.i;
            if (viewPagerAdapter3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                viewPagerAdapter2 = viewPagerAdapter3;
            }
            List data = CollectionsKt___CollectionsKt.toList(viewPagerAdapter2.LJJ());
            MultiTypeInputPanelWith2Row multiTypeInputPanelWith2Row2 = this.b;
            int i2 = multiTypeInputPanelWith2Row2.f10466m * multiTypeInputPanelWith2Row2.l;
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            Intrinsics.checkNotNullParameter(data, "data");
            C1849320y7D c1849320y7D2 = (C1849320y7D) C1722110uo2.LIZ(sessionInfo);
            c1849320y7D2.LJJIFFI("action_type", "panel_slide");
            c1849320y7D2.LJI(C1722110uo2.LIZIZ(i2, i, data), "button_name");
            C1866710yZG.LJFF("chat_panel_action", c1849320y7D2.builder());
            if (ImAbNewReportExperiment.LIZ()) {
                final SessionInfo sessionInfo2 = this.b.d.LIZ;
                if (this.a >= i) {
                    z = false;
                }
                new C1718140uhd(z, sessionInfo2) { // from class: X.0uo5
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        String str;
                        Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
                        if (z) {
                            str = "slide_left";
                        } else {
                            str = "slide_right";
                        }
                        super(sessionInfo2, "chat_more_panel_slide", str);
                    }
                }.report();
            }
        } else {
            multiTypeInputPanelWith2Row.w = true;
        }
        this.a = i;
    }
}
