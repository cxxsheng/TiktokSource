package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.panel.FilterDropdownPanelNoButton;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0gu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187660gu1 extends AbstractC1186690gsS {
    public final SmartImageView f;
    public final TextView g;
    public final TextView h;
    public final SmartImageView i;
    public final TextView j;
    public final TextView k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f3024m;
    public final TextView n;
    public final View o;
    public final List<RenderItem> p;
    public boolean q;
    public final /* synthetic */ FilterDropdownPanelNoButton r;

    public static String LJJIJIL(String str, String str2, boolean z) {
        if (z) {
            if (str != null) {
                return str;
            }
        } else if (str2 != null) {
            return str2;
        }
        return "#161823";
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJII() {
        if (this.q) {
            return;
        }
        FilterDropdownPanelNoButton.EventInnerWordFilterShow eventInnerWordFilterShow = new FilterDropdownPanelNoButton.EventInnerWordFilterShow();
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        RenderItem renderItemLIZ = LIZ();
        this.a.getContext();
        C1187600gtv.LIZ(eventInnerWordFilterShow, itemMobParamLJJJIL, renderItemLIZ, this.b);
        eventInnerWordFilterShow.LJLLLLLL(String.valueOf(LIZJ()));
        eventInnerWordFilterShow.LJLLI("0");
        eventInnerWordFilterShow.LJLLLL(String.valueOf(LIZJ()));
        eventInnerWordFilterShow.post();
        this.q = true;
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, NumberFormatException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIJIIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, C1187660gu1.class.getName());
            LJJIJIIJIL(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0183  */
    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r10) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1187660gu1.LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        LJII();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJIJIIJIL(X.C1187660gu1 r13, android.view.View r14) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 801
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1187660gu1.LJJIJIIJIL(X.0gu1, android.view.View):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187660gu1(FilterDropdownPanelNoButton filterDropdownPanelNoButton, View view, SmartImageView leftBg, TextView price, TextView unit, SmartImageView rightBg, TextView title, TextView subtitle, SmartImageView couponSelectIcon, TextView countdown, TextView countdownTip, View countdownLayout, List<RenderItem> list) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(leftBg, "leftBg");
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(rightBg, "rightBg");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(couponSelectIcon, "couponSelectIcon");
        Intrinsics.checkNotNullParameter(countdown, "countdown");
        Intrinsics.checkNotNullParameter(countdownTip, "countdownTip");
        Intrinsics.checkNotNullParameter(countdownLayout, "countdownLayout");
        this.r = filterDropdownPanelNoButton;
        this.f = leftBg;
        this.g = price;
        this.h = unit;
        this.i = rightBg;
        this.j = title;
        this.k = subtitle;
        this.l = couponSelectIcon;
        this.f3024m = countdown;
        this.n = countdownTip;
        this.o = countdownLayout;
        this.p = list;
    }
}
